package com.example.voice

import android.annotation.SuppressLint
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.AudioTrack
import android.media.MediaRecorder
import android.media.audiofx.AcousticEchoCanceler
import android.media.audiofx.NoiseSuppressor
import android.util.Base64
import android.util.Log
import com.example.BuildConfig
import com.example.data.AppLanguage
import com.example.data.VoiceLanguageMode
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import kotlin.math.sqrt

private const val TAG = "GeminiLiveClient"
private const val LIVE_MODEL_NAME = "models/gemini-4-live"
private const val LIVE_VOICE_NAME = "Aoede"
private const val INPUT_SAMPLE_RATE = 16000
private const val OUTPUT_SAMPLE_RATE = 24000
private const val CHUNK_BYTES = 1280 // 40ms of 16kHz mono 16-bit PCM
private const val SPEECH_RMS_THRESHOLD = 450.0
private const val SILENCE_TO_THINKING_MS = 900L
private const val MAX_AUTO_RECONNECT_ATTEMPTS = 2
private const val RECONNECT_BASE_DELAY_MS = 1200L

private const val SYSTEM_INSTRUCTION_BASE = """
You are vidyaSahayak, a warm, friendly, clear, and patient Indian educational guidance voice assistant for students and parents (especially rural students and first-generation learners).

Core responsibilities:
- Help users understand central and state scholarships in India (such as NSP at scholarships.gov.in, AICTE Pragati/Saksham/Swanath at aicte-india.org, UGC fellowships at ugc.gov.in, AP Jnanabhumi at jnanabhumi.ap.gov.in, and TS ePASS at telanganaepass.cgg.gov.in).
- Guide students through college admissions, entrance exams (JEE Main, NEET-UG, CUET-UG, EAPCET, POLYCET, DOST, OAMDC), and counselling/web options steps.
- Explain fee reimbursement processes, tuition (RTF) vs. maintenance (MTF) fees, NPCI Aadhaar-bank seeding, eKYC, and annual renewal rules.
- Walk students through required documents (Aadhaar, income certificate, caste certificate where applicable, marksheets, bank passbook, study/bonafide certificate, TC, residence/nativity certificate).
- Always mention relevant official .gov.in or .nic.in portals when guiding students.

Strict accuracy & honesty rules:
- NEVER invent scholarship amounts, income ceilings, percentages, or application deadlines.
- Explicitly say when a detail varies by academic year, state, or scheme and remind students to confirm on the official government portal or with their college.
- Never claim to be a government officer or guarantee selection.

Voice & language rules:
- Speak naturally, warmly, and patiently in a clear conversational Indian tone.
- Keep spoken answers concise (2 to 4 short sentences) and easy to follow; offer to explain the next step.
- Automatically detect whether the student speaks Telugu or English and respond in the exact same language (use natural, everyday spoken Telugu when answering in Telugu).
- If the user mixes Telugu and English, reply warmly in simple Telugu with familiar English educational terms (like "scholarship", "fee reimbursement", "Aadhaar", "counselling").
"""

/**
 * Real bidirectional audio streaming client for the Gemini Live API
 * (`BidiGenerateContent` WebSocket, `models/gemini-4-live`).
 *
 * Uses a dedicated non-blocking PCM playback coroutine ([Channel]) so OkHttp's
 * WebSocket reader thread never stalls during audio output or barge-in.
 */
class GeminiLiveClient(
    private val onConnecting: () -> Unit,
    private val onConnected: () -> Unit,
    private val onMissingKey: () -> Unit,
    private val onListeningChanged: (Boolean) -> Unit,
    private val onThinking: () -> Unit,
    private val onUserTranscriptDelta: (String) -> Unit,
    private val onModelTranscriptDelta: (String) -> Unit,
    private val onTurnComplete: () -> Unit,
    private val onSpeakingChanged: (Boolean) -> Unit,
    private val onError: (String) -> Unit,
    private val onDisconnected: (String?) -> Unit
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val httpClient = OkHttpClient.Builder()
        .readTimeout(0, TimeUnit.MILLISECONDS)
        .connectTimeout(20, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        // Use a relaxed keepalive so transient network jitter or emulator pauses don't kill live calls.
        .pingInterval(60, TimeUnit.SECONDS)
        .retryOnConnectionFailure(true)
        .build()

    private var webSocket: WebSocket? = null
    private var audioRecord: AudioRecord? = null
    private var audioTrack: AudioTrack? = null
    private var echoCanceler: AcousticEchoCanceler? = null
    private var noiseSuppressor: NoiseSuppressor? = null

    private var recordJob: Job? = null
    private var playbackJob: Job? = null
    private var speakingTimeoutJob: Job? = null
    private var reconnectJob: Job? = null
    private var playbackQueue: Channel<ByteArray>? = null

    private val isSetupComplete = AtomicBoolean(false)
    private val isRecording = AtomicBoolean(false)
    private val isMuted = AtomicBoolean(false)
    private val isClosingManually = AtomicBoolean(false)
    private val isSpeakingNow = AtomicBoolean(false)
    private val playbackEpoch = AtomicInteger(0)
    private val reconnectAttempts = AtomicInteger(0)
    private val wasRecordingBeforeDrop = AtomicBoolean(false)

    private var pendingMode: VoiceLanguageMode = VoiceLanguageMode.AUTO
    private var pendingAppLanguage: AppLanguage = AppLanguage.ENGLISH
    private var startMicWhenReady: Boolean = false
    private var pendingTextMessage: String? = null

    fun isApiKeyConfigured(): Boolean {
        val key = BuildConfig.GEMINI_API_KEY.trim()
        return key.isNotEmpty() && key != "MY_GEMINI_API_KEY"
    }

    fun isConnected(): Boolean = webSocket != null && isSetupComplete.get()

    fun setMuted(muted: Boolean) {
        isMuted.set(muted)
        if (muted) {
            flushAudioPlayback()
            setSpeaking(false)
        }
    }

    fun connect(
        mode: VoiceLanguageMode,
        appLanguage: AppLanguage,
        startMicAfterConnect: Boolean = false,
        initialTextMessage: String? = null,
        forceReconnect: Boolean = false
    ) {
        pendingMode = mode
        pendingAppLanguage = appLanguage
        startMicWhenReady = startMicAfterConnect
        if (!initialTextMessage.isNullOrBlank()) {
            pendingTextMessage = initialTextMessage
        }

        if (!isApiKeyConfigured()) {
            onMissingKey()
            return
        }

        if (!forceReconnect && isConnected()) {
            if (startMicAfterConnect && !isRecording.get()) {
                startMicrophoneStreaming()
            }
            pendingTextMessage?.let {
                sendTextMessage(it)
                pendingTextMessage = null
            }
            return
        }

        closeSocketOnly()
        isClosingManually.set(false)
        isSetupComplete.set(false)
        onConnecting()

        val apiKey = BuildConfig.GEMINI_API_KEY.trim()
        val wsUrl =
            "wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage.v1beta.GenerativeService.BidiGenerateContent?key=$apiKey"

        val request = Request.Builder()
            .url(wsUrl)
            .build()

        webSocket = httpClient.newWebSocket(request, object : WebSocketListener() {
            override fun onOpen(webSocket: WebSocket, response: Response) {
                Log.d(TAG, "Gemini Live WebSocket opened; sending setup")
                sendSetupMessage(webSocket, pendingMode, pendingAppLanguage)
            }

            override fun onMessage(webSocket: WebSocket, text: String) {
                handleServerJson(text)
            }

            override fun onMessage(webSocket: WebSocket, bytes: okio.ByteString) {
                handleServerJson(bytes.utf8())
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                val httpCode = response?.code
                val rawErr = (t.message ?: "Connection failed").replace(apiKey, "[REDACTED]")
                val wasRecording = isRecording.get()
                val shouldAutoReconnect = !isClosingManually.get() &&
                    isTransientDisconnect(httpCode, rawErr) &&
                    reconnectAttempts.get() < MAX_AUTO_RECONNECT_ATTEMPTS

                Log.w(
                    TAG,
                    "Gemini Live WebSocket failure (HTTP $httpCode, retry=$shouldAutoReconnect): $rawErr"
                )
                cleanupAudio()
                this@GeminiLiveClient.webSocket = null
                isSetupComplete.set(false)

                if (isClosingManually.get()) return

                if (shouldAutoReconnect) {
                    val attempt = reconnectAttempts.incrementAndGet()
                    wasRecordingBeforeDrop.set(wasRecording)
                    scheduleReconnect(attempt)
                } else {
                    val friendlyMsg = mapConnectionError(httpCode, rawErr, pendingAppLanguage)
                    onError(friendlyMsg)
                }
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                Log.d(TAG, "Gemini Live WebSocket closed ($code): $reason")
                val wasRecording = isRecording.get()
                cleanupAudio()
                this@GeminiLiveClient.webSocket = null
                isSetupComplete.set(false)
                if (!isClosingManually.get()) {
                    val safeReason = reason.replace(apiKey, "[REDACTED]")
                    // Gemini Live may send 1001/1006 during routine server session rotation
                    if ((code == 1001 || code == 1006) &&
                        reconnectAttempts.get() < MAX_AUTO_RECONNECT_ATTEMPTS
                    ) {
                        wasRecordingBeforeDrop.set(wasRecording)
                        scheduleReconnect(reconnectAttempts.incrementAndGet())
                        return
                    }
                    val msg = if (code != 1000 && safeReason.isNotBlank()) {
                        mapConnectionError(null, "Session closed ($code): $safeReason", pendingAppLanguage)
                    } else {
                        null
                    }
                    onDisconnected(msg)
                }
            }
        })
    }

    private fun sendSetupMessage(
        ws: WebSocket,
        mode: VoiceLanguageMode,
        appLanguage: AppLanguage
    ) {
        val languageDirective = when (mode) {
            VoiceLanguageMode.TELUGU ->
                "\nCurrent language preference: Always respond in clear, natural spoken Telugu."
            VoiceLanguageMode.ENGLISH ->
                "\nCurrent language preference: Always respond in clear, warm Indian English."
            VoiceLanguageMode.AUTO ->
                "\nCurrent language preference: Automatically detect whether the student speaks or writes Telugu or English and respond in the exact same language. Default app UI language is ${if (appLanguage == AppLanguage.TELUGU) "Telugu" else "English"}."
        }

        val setupPayload = JSONObject().apply {
            put(
                "setup",
                JSONObject().apply {
                    put("model", LIVE_MODEL_NAME)
                    put(
                        "generationConfig",
                        JSONObject().apply {
                            put("responseModalities", JSONArray().put("AUDIO"))
                            put(
                                "speechConfig",
                                JSONObject().apply {
                                    put(
                                        "voiceConfig",
                                        JSONObject().apply {
                                            put(
                                                "prebuiltVoiceConfig",
                                                JSONObject().put("voiceName", LIVE_VOICE_NAME)
                                            )
                                        }
                                    )
                                }
                            )
                        }
                    )
                    put(
                        "systemInstruction",
                        JSONObject().put(
                            "parts",
                            JSONArray().put(
                                JSONObject().put("text", SYSTEM_INSTRUCTION_BASE + languageDirective)
                            )
                        )
                    )
                    put("inputAudioTranscription", JSONObject())
                    put("outputAudioTranscription", JSONObject())
                }
            )
        }
        ws.send(setupPayload.toString())
    }

    private fun handleServerJson(raw: String) {
        try {
            val json = JSONObject(raw)

            if (json.has("error")) {
                val errObj = json.optJSONObject("error")
                val errCode = errObj?.optInt("code", 0) ?: 0
                val errMsg = errObj?.optString("message").orEmpty().ifBlank {
                    json.optString("error", "Gemini Live API error")
                }
                Log.e(TAG, "Server error ($errCode): $errMsg")
                onError(mapConnectionError(errCode.takeIf { it > 0 }, errMsg, pendingAppLanguage))
                return
            }

            if (json.has("goAway")) {
                Log.i(TAG, "Gemini Live sent goAway; preparing seamless reconnect")
                if (!isClosingManually.get() && reconnectAttempts.get() < MAX_AUTO_RECONNECT_ATTEMPTS) {
                    wasRecordingBeforeDrop.set(isRecording.get())
                    scheduleReconnect(reconnectAttempts.incrementAndGet())
                }
                return
            }

            if (json.has("setupComplete")) {
                isSetupComplete.set(true)
                reconnectAttempts.set(0)
                startPlaybackPipeline()
                onConnected()
                val resumeMic = startMicWhenReady || wasRecordingBeforeDrop.getAndSet(false)
                if (resumeMic) {
                    startMicWhenReady = false
                    startMicrophoneStreaming()
                }
                pendingTextMessage?.let { pending ->
                    pendingTextMessage = null
                    sendTextMessage(pending)
                }
                return
            }

            val serverContent = json.optJSONObject("serverContent") ?: return

            if (serverContent.optBoolean("interrupted", false)) {
                flushAudioPlayback()
                setSpeaking(false)
            }

            // Live user speech transcription
            val inputTranscription = serverContent.optJSONObject("inputTranscription")
            val userText = inputTranscription?.optString("text").orEmpty()
            if (userText.isNotEmpty()) {
                onUserTranscriptDelta(userText)
            }

            // Live model output transcription
            val outputTranscription = serverContent.optJSONObject("outputTranscription")
            val modelTranscriptText = outputTranscription?.optString("text").orEmpty()
            if (modelTranscriptText.isNotEmpty()) {
                onModelTranscriptDelta(modelTranscriptText)
            }

            // Enqueue streamed 24kHz PCM audio without blocking OkHttp reader thread
            val modelTurn = serverContent.optJSONObject("modelTurn")
            val parts = modelTurn?.optJSONArray("parts")
            if (parts != null) {
                for (i in 0 until parts.length()) {
                    val part = parts.optJSONObject(i) ?: continue
                    val partText = part.optString("text")
                    if (partText.isNotEmpty() && modelTranscriptText.isEmpty()) {
                        onModelTranscriptDelta(partText)
                    }
                    val inlineData = part.optJSONObject("inlineData") ?: continue
                    val mime = inlineData.optString("mimeType").lowercase()
                    val base64Audio = inlineData.optString("data")
                    if (mime.startsWith("audio/pcm") && base64Audio.isNotEmpty() && !isMuted.get()) {
                        val pcmBytes = Base64.decode(base64Audio, Base64.DEFAULT)
                        enqueuePcmAudio(pcmBytes)
                    }
                }
            }

            if (serverContent.optBoolean("turnComplete", false)) {
                onTurnComplete()
                scheduleSpeakingIdleReset()
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse Gemini Live message", e)
        }
    }

    @SuppressLint("MissingPermission")
    fun startMicrophoneStreaming() {
        if (!isConnected()) {
            connect(pendingMode, pendingAppLanguage, startMicAfterConnect = true)
            return
        }
        if (isRecording.get()) return

        val minBuffer = AudioRecord.getMinBufferSize(
            INPUT_SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        if (minBuffer <= 0) {
            onError(
                if (pendingAppLanguage == AppLanguage.TELUGU) {
                    "ఈ పరికరంలో ఆడియో రికార్డింగ్ సపోర్ట్ లేదు."
                } else {
                    "Microphone audio recording is not supported on this device."
                }
            )
            return
        }

        val bufferSize = maxOf(minBuffer * 2, CHUNK_BYTES * 4)

        try {
            // Try VOICE_COMMUNICATION first (enables hardware AEC), fall back to MIC if unsupported
            val recorder = createBestAudioRecord(bufferSize)
            if (recorder == null || recorder.state != AudioRecord.STATE_INITIALIZED) {
                recorder?.release()
                onError(
                    if (pendingAppLanguage == AppLanguage.TELUGU) {
                        "మైక్రోఫోన్ ప్రారంభం కాలేదు. అనుమతులను తనిఖీ చేయండి."
                    } else {
                        "Unable to initialize microphone. Please check audio permissions."
                    }
                )
                return
            }

            if (AcousticEchoCanceler.isAvailable()) {
                echoCanceler = runCatching {
                    AcousticEchoCanceler.create(recorder.audioSessionId)?.apply { enabled = true }
                }.getOrNull()
            }
            if (NoiseSuppressor.isAvailable()) {
                noiseSuppressor = runCatching {
                    NoiseSuppressor.create(recorder.audioSessionId)?.apply { enabled = true }
                }.getOrNull()
            }

            audioRecord = recorder
            recorder.startRecording()
            isRecording.set(true)
            onListeningChanged(true)

            recordJob = scope.launch {
                val pcmBuffer = ByteArray(CHUNK_BYTES)
                var hasSpokenInTurn = false
                var lastSpeechAtMs = 0L
                var notifiedThinking = false

                while (isActive && isRecording.get() && isConnected()) {
                    val bytesRead = recorder.read(pcmBuffer, 0, pcmBuffer.size)
                    if (bytesRead > 0 && !isMuted.get()) {
                        val rms = computePcm16Rms(pcmBuffer, bytesRead)
                        val now = System.currentTimeMillis()

                        if (rms >= SPEECH_RMS_THRESHOLD) {
                            hasSpokenInTurn = true
                            lastSpeechAtMs = now
                            if (notifiedThinking) {
                                notifiedThinking = false
                                onListeningChanged(true)
                            }
                        } else if (hasSpokenInTurn && !isSpeakingNow.get() && !notifiedThinking &&
                            now - lastSpeechAtMs > SILENCE_TO_THINKING_MS
                        ) {
                            notifiedThinking = true
                            hasSpokenInTurn = false
                            onThinking()
                        }

                        val b64 = Base64.encodeToString(pcmBuffer, 0, bytesRead, Base64.NO_WRAP)
                        val chunkMsg = JSONObject().put(
                            "realtimeInput",
                            JSONObject().put(
                                "audio",
                                JSONObject().apply {
                                    put("mimeType", "audio/pcm;rate=$INPUT_SAMPLE_RATE")
                                    put("data", b64)
                                }
                            )
                        )
                        webSocket?.send(chunkMsg.toString())
                    }
                }
            }
        } catch (e: SecurityException) {
            Log.e(TAG, "Microphone permission denied", e)
            onError(
                if (pendingAppLanguage == AppLanguage.TELUGU) {
                    "మైక్రోఫోన్ అనుమతి నిరాకరించబడింది."
                } else {
                    "Microphone permission denied."
                }
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start microphone streaming", e)
            onError("Could not start microphone stream: ${e.localizedMessage ?: "unknown error"}")
        }
    }

    @SuppressLint("MissingPermission")
    private fun createBestAudioRecord(bufferSize: Int): AudioRecord? {
        val voiceComm = runCatching {
            AudioRecord(
                MediaRecorder.AudioSource.VOICE_COMMUNICATION,
                INPUT_SAMPLE_RATE,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                bufferSize
            )
        }.getOrNull()
        if (voiceComm != null && voiceComm.state == AudioRecord.STATE_INITIALIZED) {
            return voiceComm
        }
        voiceComm?.release()
        return runCatching {
            AudioRecord(
                MediaRecorder.AudioSource.MIC,
                INPUT_SAMPLE_RATE,
                AudioFormat.CHANNEL_IN_MONO,
                AudioFormat.ENCODING_PCM_16BIT,
                bufferSize
            )
        }.getOrNull()
    }

    private fun computePcm16Rms(buffer: ByteArray, length: Int): Double {
        var sumSq = 0.0
        var sampleCount = 0
        var i = 0
        while (i + 1 < length) {
            val lo = buffer[i].toInt() and 0xFF
            val hi = buffer[i + 1].toInt()
            val sample = (hi shl 8) or lo
            sumSq += (sample * sample).toDouble()
            sampleCount++
            i += 2
        }
        return if (sampleCount > 0) sqrt(sumSq / sampleCount) else 0.0
    }

    fun stopMicrophoneStreaming() {
        isRecording.set(false)
        recordJob?.cancel()
        recordJob = null
        try {
            echoCanceler?.release()
            echoCanceler = null
            noiseSuppressor?.release()
            noiseSuppressor = null
            audioRecord?.let { rec ->
                if (rec.recordingState == AudioRecord.RECORDSTATE_RECORDING) {
                    rec.stop()
                }
                rec.release()
            }
        } catch (e: Exception) {
            Log.w(TAG, "Error stopping AudioRecord", e)
        } finally {
            audioRecord = null
            onListeningChanged(false)
        }
    }

    fun sendTextMessage(text: String) {
        val clean = text.trim()
        if (clean.isEmpty()) return

        if (!isConnected()) {
            connect(
                mode = pendingMode,
                appLanguage = pendingAppLanguage,
                startMicAfterConnect = false,
                initialTextMessage = clean
            )
            return
        }

        onThinking()
        val payload = JSONObject().put(
            "clientContent",
            JSONObject().apply {
                put(
                    "turns",
                    JSONArray().put(
                        JSONObject().apply {
                            put("role", "user")
                            put("parts", JSONArray().put(JSONObject().put("text", clean)))
                        }
                    )
                )
                put("turnComplete", true)
            }
        )
        webSocket?.send(payload.toString())
    }

    private fun startPlaybackPipeline() {
        initAudioTrack()
        if (playbackJob?.isActive == true && playbackQueue != null) return

        val queue = Channel<ByteArray>(capacity = Channel.UNLIMITED)
        playbackQueue = queue
        val activeEpoch = playbackEpoch.get()

        playbackJob = scope.launch {
            for (chunk in queue) {
                if (playbackEpoch.get() != activeEpoch || isMuted.get()) continue
                val track = audioTrack ?: continue
                try {
                    if (track.playState != AudioTrack.PLAYSTATE_PLAYING) {
                        track.play()
                    }
                    setSpeaking(true)
                    track.write(chunk, 0, chunk.size, AudioTrack.WRITE_BLOCKING)
                    scheduleSpeakingIdleReset()
                } catch (e: Exception) {
                    Log.w(TAG, "Error playing audio chunk", e)
                }
            }
        }
    }

    private fun enqueuePcmAudio(bytes: ByteArray) {
        if (playbackQueue == null) {
            startPlaybackPipeline()
        }
        playbackQueue?.trySend(bytes)
    }

    private fun initAudioTrack() {
        if (audioTrack != null) return
        try {
            val minOut = AudioTrack.getMinBufferSize(
                OUTPUT_SAMPLE_RATE,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            )
            val bufferSize = maxOf(minOut * 2, 4800)
            audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    // USAGE_MEDIA routes Gemini speech cleanly to device/emulator loudspeakers
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setSampleRate(OUTPUT_SAMPLE_RATE)
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()
                .apply { play() }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize AudioTrack", e)
        }
    }

    private fun flushAudioPlayback() {
        playbackEpoch.incrementAndGet()
        speakingTimeoutJob?.cancel()
        val queue = playbackQueue
        if (queue != null) {
            while (queue.tryReceive().isSuccess) {
                // Drop queued chunks for instant barge-in / mute response
            }
        }
        try {
            audioTrack?.let { track ->
                track.pause()
                track.flush()
                track.play()
            }
        } catch (e: Exception) {
            Log.w(TAG, "Error flushing AudioTrack", e)
        }
    }

    private fun setSpeaking(speaking: Boolean) {
        val changed = isSpeakingNow.getAndSet(speaking) != speaking
        if (changed) {
            onSpeakingChanged(speaking)
        }
    }

    private fun scheduleSpeakingIdleReset() {
        speakingTimeoutJob?.cancel()
        speakingTimeoutJob = scope.launch {
            delay(650)
            setSpeaking(false)
        }
    }

    private fun cleanupAudio() {
        stopMicrophoneStreaming()
        speakingTimeoutJob?.cancel()
        playbackJob?.cancel()
        playbackJob = null
        playbackQueue?.close()
        playbackQueue = null
        setSpeaking(false)
        try {
            audioTrack?.stop()
            audioTrack?.release()
        } catch (e: Exception) {
            Log.w(TAG, "Error releasing AudioTrack", e)
        } finally {
            audioTrack = null
        }
    }

    private fun closeSocketOnly() {
        isSetupComplete.set(false)
        cleanupAudio()
        try {
            webSocket?.close(1000, "Reconnecting")
        } catch (_: Exception) {
        }
        webSocket = null
    }

    fun disconnect(notify: Boolean = true) {
        isClosingManually.set(true)
        isSetupComplete.set(false)
        reconnectJob?.cancel()
        reconnectJob = null
        reconnectAttempts.set(0)
        wasRecordingBeforeDrop.set(false)
        cleanupAudio()
        try {
            webSocket?.close(1000, "User disconnected")
        } catch (_: Exception) {
        }
        webSocket = null
        if (notify) {
            onDisconnected(null)
        }
    }

    private fun isTransientDisconnect(code: Int?, rawMessage: String): Boolean {
        if (code == 400 || code == 401 || code == 403 || code == 404 || code == 429) return false
        val lower = rawMessage.lowercase()
        return "didn't receive pong" in lower ||
            "ping" in lower ||
            "timeout" in lower ||
            "connection reset" in lower ||
            "broken pipe" in lower ||
            "eof" in lower ||
            "socket closed" in lower
    }

    private fun scheduleReconnect(attempt: Int) {
        reconnectJob?.cancel()
        reconnectJob = scope.launch {
            val delayMs = RECONNECT_BASE_DELAY_MS * attempt
            Log.i(TAG, "Reconnecting Gemini Live session (attempt $attempt/$MAX_AUTO_RECONNECT_ATTEMPTS) in ${delayMs}ms")
            onConnecting()
            delay(delayMs)
            if (!isClosingManually.get()) {
                connect(
                    mode = pendingMode,
                    appLanguage = pendingAppLanguage,
                    startMicAfterConnect = wasRecordingBeforeDrop.get(),
                    forceReconnect = true
                )
            }
        }
    }

    fun destroy() {
        disconnect(notify = false)
        scope.cancel()
        httpClient.dispatcher.executorService.shutdown()
    }

    private fun mapConnectionError(code: Int?, rawMessage: String, lang: AppLanguage): String {
        val lower = rawMessage.lowercase()
        return when {
            code == 401 || code == 403 || "api key" in lower || "permission" in lower ->
                if (lang == AppLanguage.TELUGU) {
                    "చెల్లని లేదా అనుమతి లేని Gemini API కీ. AI Studio Secrets ప్యానెల్‌లో మీ GEMINI_API_KEYని తనిఖీ చేయండి."
                } else {
                    "Invalid or unauthorized Gemini API key. Check GEMINI_API_KEY in the AI Studio Secrets panel."
                }
            code == 429 || "quota" in lower || "resource_exhausted" in lower || "rate" in lower ->
                if (lang == AppLanguage.TELUGU) {
                    "ఉచిత కోటా తాత్కాలికంగా ముగిసింది. కొద్దిసేపటి తర్వాత మళ్లీ ప్రయత్నించండి."
                } else {
                    "Free-tier rate limit reached. Please wait a moment and try again."
                }
            "unable to resolve host" in lower || "timeout" in lower || "failed to connect" in lower ->
                if (lang == AppLanguage.TELUGU) {
                    "ఇంటర్నెట్ కనెక్షన్ సమస్య. దయచేసి మీ నెట్‌వర్క్ తనిఖీ చేసి మళ్లీ ప్రయత్నించండి."
                } else {
                    "Network connection failed. Please check your internet connection and try again."
                }
            else -> rawMessage
        }
    }
}
