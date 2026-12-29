package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDestination
import com.example.data.AppLanguage
import com.example.data.AppPreferences
import com.example.data.BiText
import com.example.data.ContactInquiry
import com.example.data.LanguageDetector
import com.example.data.SearchResult
import com.example.data.TranscriptMessage
import com.example.data.VidyaDocsFaqsContent
import com.example.data.VoiceLanguageMode
import com.example.data.VoiceState
import com.example.voice.GeminiLiveClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class VoiceAssistantUiState(
    val isSheetOpen: Boolean = false,
    val state: VoiceState = VoiceState.IDLE,
    val languageMode: VoiceLanguageMode = VoiceLanguageMode.AUTO,
    val isMuted: Boolean = false,
    val livePartialTranscript: String = "",
    val errorMessage: String? = null,
    val isLiveVoiceConnected: Boolean = false,
    val isApiKeyConfigured: Boolean = false,
    val lastSuggestedDestination: AppDestination? = null,
    val messages: List<TranscriptMessage> = emptyList()
)

class MainViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val prefs = AppPreferences(application.applicationContext)

    val language: StateFlow<AppLanguage> = prefs.languageFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppLanguage.ENGLISH)

    val checkedDocumentIds: StateFlow<Set<String>> = prefs.checkedDocumentIdsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<SearchResult>>(emptyList())
    val searchResults: StateFlow<List<SearchResult>> = _searchResults.asStateFlow()

    private val _submittedInquiries = MutableStateFlow<List<ContactInquiry>>(emptyList())
    val submittedInquiries: StateFlow<List<ContactInquiry>> = _submittedInquiries.asStateFlow()

    private var activeUserTranscriptId: String? = null
    private var activeModelTranscriptId: String? = null
    private val activeUserBuffer = StringBuilder()
    private val activeModelBuffer = StringBuilder()

    private val liveClient: GeminiLiveClient = GeminiLiveClient(
        onConnecting = {
            _voiceState.update {
                it.copy(
                    state = VoiceState.CONNECTING,
                    isLiveVoiceConnected = false,
                    errorMessage = null
                )
            }
        },
        onConnected = {
            _voiceState.update {
                it.copy(
                    state = VoiceState.CONNECTED,
                    isLiveVoiceConnected = true,
                    errorMessage = null
                )
            }
        },
        onMissingKey = {
            _voiceState.update {
                it.copy(
                    state = VoiceState.MISSING_KEY,
                    isLiveVoiceConnected = false,
                    isApiKeyConfigured = false,
                    errorMessage = missingKeyMessage(language.value)
                )
            }
        },
        onListeningChanged = { listening ->
            _voiceState.update { current ->
                val nextState = when {
                    listening -> VoiceState.LISTENING
                    current.state == VoiceState.LISTENING && current.isLiveVoiceConnected -> VoiceState.CONNECTED
                    current.state == VoiceState.LISTENING -> VoiceState.IDLE
                    else -> current.state
                }
                current.copy(
                    state = nextState,
                    livePartialTranscript = if (listening) current.livePartialTranscript else ""
                )
            }
        },
        onThinking = {
            _voiceState.update { current ->
                if (current.isLiveVoiceConnected && current.state != VoiceState.SPEAKING) {
                    current.copy(state = VoiceState.THINKING)
                } else {
                    current
                }
            }
        },
        onUserTranscriptDelta = { delta ->
            handleLiveUserTranscript(delta)
        },
        onModelTranscriptDelta = { delta ->
            handleLiveModelTranscript(delta)
        },
        onTurnComplete = {
            finalizeActiveTranscriptTurns()
        },
        onSpeakingChanged = { speaking ->
            _voiceState.update { current ->
                val nextState = when {
                    speaking -> VoiceState.SPEAKING
                    current.state == VoiceState.SPEAKING && current.isLiveVoiceConnected -> {
                        if (current.isMuted) VoiceState.CONNECTED else VoiceState.LISTENING
                    }
                    current.state == VoiceState.SPEAKING -> VoiceState.IDLE
                    else -> current.state
                }
                current.copy(state = nextState)
            }
        },
        onError = { message ->
            finalizeActiveTranscriptTurns()
            _voiceState.update {
                it.copy(
                    state = VoiceState.ERROR,
                    isLiveVoiceConnected = false,
                    errorMessage = message,
                    livePartialTranscript = ""
                )
            }
        },
        onDisconnected = { reason ->
            finalizeActiveTranscriptTurns()
            _voiceState.update { current ->
                current.copy(
                    state = if (reason != null) VoiceState.ERROR else VoiceState.IDLE,
                    isLiveVoiceConnected = false,
                    errorMessage = reason,
                    livePartialTranscript = ""
                )
            }
        }
    )

    private val _voiceState = MutableStateFlow(
        VoiceAssistantUiState(
            isLiveVoiceConnected = false,
            isApiKeyConfigured = liveClient.isApiKeyConfigured(),
            state = if (liveClient.isApiKeyConfigured()) VoiceState.IDLE else VoiceState.MISSING_KEY,
            messages = listOf(initialWelcomeMessage(AppLanguage.ENGLISH, liveClient.isApiKeyConfigured()))
        )
    )
    val voiceState: StateFlow<VoiceAssistantUiState> = _voiceState.asStateFlow()

    fun toggleLanguage() {
        val next = if (language.value == AppLanguage.ENGLISH) {
            AppLanguage.TELUGU
        } else {
            AppLanguage.ENGLISH
        }
        setLanguage(next)
    }

    fun setLanguage(lang: AppLanguage) {
        viewModelScope.launch {
            prefs.setLanguage(lang)
            _voiceState.update { current ->
                if (current.messages.size <= 1) {
                    current.copy(
                        messages = listOf(initialWelcomeMessage(lang, liveClient.isApiKeyConfigured()))
                    )
                } else {
                    current
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        _searchResults.value = VidyaDocsFaqsContent.searchAll(query)
    }

    fun toggleDocument(docId: String) {
        viewModelScope.launch {
            prefs.toggleDocumentChecked(docId)
        }
    }

    fun resetDocuments() {
        viewModelScope.launch {
            prefs.resetDocuments()
        }
    }

    fun submitInquiryPreview(inquiry: ContactInquiry) {
        _submittedInquiries.value = listOf(inquiry) + _submittedInquiries.value
    }

    // Voice Assistant controls
    fun openVoiceAssistant() {
        val keyReady = liveClient.isApiKeyConfigured()
        _voiceState.update { current ->
            current.copy(
                isSheetOpen = true,
                isApiKeyConfigured = keyReady,
                state = when {
                    !keyReady -> VoiceState.MISSING_KEY
                    current.isLiveVoiceConnected -> current.state
                    else -> VoiceState.IDLE
                },
                errorMessage = if (!keyReady) missingKeyMessage(language.value) else null
            )
        }
    }

    fun closeVoiceAssistant() {
        disconnectVoiceSession()
        _voiceState.update { it.copy(isSheetOpen = false) }
    }

    fun setVoiceLanguageMode(mode: VoiceLanguageMode) {
        val wasConnected = _voiceState.value.isLiveVoiceConnected
        _voiceState.update { it.copy(languageMode = mode) }
        if (wasConnected) {
            liveClient.connect(
                mode = mode,
                appLanguage = language.value,
                startMicAfterConnect = true,
                forceReconnect = true
            )
        }
    }

    fun toggleMute() {
        val newMuted = !_voiceState.value.isMuted
        liveClient.setMuted(newMuted)
        _voiceState.update { current ->
            current.copy(
                isMuted = newMuted,
                state = if (newMuted && current.state == VoiceState.SPEAKING) {
                    if (current.isLiveVoiceConnected) VoiceState.CONNECTED else VoiceState.IDLE
                } else {
                    current.state
                }
            )
        }
    }

    fun startMicrophoneListening() {
        if (!liveClient.isApiKeyConfigured()) {
            _voiceState.update {
                it.copy(
                    state = VoiceState.MISSING_KEY,
                    isApiKeyConfigured = false,
                    errorMessage = missingKeyMessage(language.value)
                )
            }
            return
        }
        _voiceState.update {
            it.copy(
                errorMessage = null,
                livePartialTranscript = ""
            )
        }
        if (liveClient.isConnected()) {
            liveClient.startMicrophoneStreaming()
        } else {
            liveClient.connect(
                mode = _voiceState.value.languageMode,
                appLanguage = language.value,
                startMicAfterConnect = true
            )
        }
    }

    fun stopMicrophoneListening() {
        liveClient.stopMicrophoneStreaming()
    }

    fun onMicrophonePermissionDenied() {
        val message = if (language.value == AppLanguage.TELUGU) {
            "లైవ్ వాయిస్ కోసం మైక్రోఫోన్ అనుమతి అవసరం. అనుమతి ఇవ్వండి లేదా క్రింద టైప్ చేయండి."
        } else {
            "Microphone permission is required for live voice input. Allow access or type your question below."
        }
        _voiceState.update {
            it.copy(
                state = VoiceState.PERMISSION_REQUIRED,
                errorMessage = message
            )
        }
    }

    fun disconnectVoiceSession() {
        finalizeActiveTranscriptTurns()
        liveClient.disconnect(notify = false)
        val keyReady = liveClient.isApiKeyConfigured()
        _voiceState.update {
            it.copy(
                state = if (keyReady) VoiceState.IDLE else VoiceState.MISSING_KEY,
                isLiveVoiceConnected = false,
                isApiKeyConfigured = keyReady,
                livePartialTranscript = "",
                errorMessage = if (!keyReady) missingKeyMessage(language.value) else null
            )
        }
    }

    fun submitAssistantQuery(rawQuery: String) {
        val query = rawQuery.trim()
        if (query.isEmpty()) return

        if (!liveClient.isApiKeyConfigured()) {
            _voiceState.update {
                it.copy(
                    state = VoiceState.MISSING_KEY,
                    isApiKeyConfigured = false,
                    errorMessage = missingKeyMessage(language.value)
                )
            }
            return
        }

        finalizeActiveTranscriptTurns()
        val timeStr = formatTimeNow()
        val detectedUserLang = LanguageDetector.detect(
            text = query,
            mode = _voiceState.value.languageMode,
            fallback = language.value
        )

        val userMessage = TranscriptMessage(
            id = UUID.randomUUID().toString(),
            isUser = true,
            text = query,
            detectedLanguage = detectedUserLang,
            isSampleResponse = false,
            timestampLabel = timeStr
        )

        _voiceState.update {
            it.copy(
                state = if (it.isLiveVoiceConnected) VoiceState.THINKING else VoiceState.CONNECTING,
                errorMessage = null,
                livePartialTranscript = "",
                lastSuggestedDestination = suggestDestination(query),
                messages = it.messages + userMessage
            )
        }

        liveClient.sendTextMessage(query)
    }

    private fun handleLiveUserTranscript(delta: String) {
        activeModelTranscriptId = null
        activeModelBuffer.clear()

        if (activeUserTranscriptId == null) {
            activeUserTranscriptId = UUID.randomUUID().toString()
            activeUserBuffer.clear()
        }
        activeUserBuffer.append(delta)
        val fullText = activeUserBuffer.toString().trim()
        val id = activeUserTranscriptId ?: return
        val lang = LanguageDetector.detect(
            text = fullText,
            mode = _voiceState.value.languageMode,
            fallback = language.value
        )

        _voiceState.update { current ->
            val updatedMessages = upsertTranscriptMessage(
                list = current.messages,
                id = id,
                isUser = true,
                text = fullText,
                lang = lang
            )
            current.copy(
                livePartialTranscript = fullText,
                lastSuggestedDestination = suggestDestination(fullText) ?: current.lastSuggestedDestination,
                messages = updatedMessages
            )
        }
    }

    private fun handleLiveModelTranscript(delta: String) {
        activeUserTranscriptId = null
        activeUserBuffer.clear()

        if (activeModelTranscriptId == null) {
            activeModelTranscriptId = UUID.randomUUID().toString()
            activeModelBuffer.clear()
        }
        activeModelBuffer.append(delta)
        val fullText = activeModelBuffer.toString().trim()
        val id = activeModelTranscriptId ?: return
        val lang = LanguageDetector.detect(
            text = fullText,
            mode = _voiceState.value.languageMode,
            fallback = language.value
        )

        _voiceState.update { current ->
            val updatedMessages = upsertTranscriptMessage(
                list = current.messages,
                id = id,
                isUser = false,
                text = fullText,
                lang = lang
            )
            current.copy(
                livePartialTranscript = "",
                messages = updatedMessages
            )
        }
    }

    private fun finalizeActiveTranscriptTurns() {
        activeUserTranscriptId = null
        activeModelTranscriptId = null
        activeUserBuffer.clear()
        activeModelBuffer.clear()
    }

    private fun upsertTranscriptMessage(
        list: List<TranscriptMessage>,
        id: String,
        isUser: Boolean,
        text: String,
        lang: AppLanguage
    ): List<TranscriptMessage> {
        val idx = list.indexOfFirst { it.id == id }
        val updated = TranscriptMessage(
            id = id,
            isUser = isUser,
            text = text,
            detectedLanguage = lang,
            isSampleResponse = false,
            timestampLabel = formatTimeNow()
        )
        return if (idx >= 0) {
            list.toMutableList().apply { set(idx, updated) }
        } else {
            list + updated
        }
    }

    private fun suggestDestination(text: String): AppDestination? {
        val q = text.lowercase()
        return when {
            listOf("scholarship", "nsp", "pragati", "saksham", "స్కాలర్", "ఉపకార").any { it in q } ->
                AppDestination.SCHOLARSHIPS
            listOf("fee", "reimbursement", "jnanabhumi", "epass", "ఫీజు", "రీయింబర్స్").any { it in q } ->
                AppDestination.FEE_REIMBURSEMENT
            listOf("admission", "college", "eapcet", "jee", "neet", "counselling", "ప్రవేశ", "కళాశాల").any { it in q } ->
                AppDestination.ADMISSIONS
            listOf("document", "aadhaar", "income", "caste", "marksheet", "పత్ర", "ఆధార్", "ఆదాయ").any { it in q } ->
                AppDestination.DOCUMENTS
            else -> null
        }
    }

    private fun missingKeyMessage(lang: AppLanguage): String = BiText(
        en = "Add GEMINI_API_KEY in the AI Studio Secrets panel and rebuild to connect real Gemini Live voice.",
        te = "నిజమైన Gemini Live వాయిస్ కనెక్ట్ చేయడానికి AI Studio Secrets ప్యానెల్‌లో GEMINI_API_KEY చేర్చి రీబిల్డ్ చేయండి."
    ).get(lang)

    private fun initialWelcomeMessage(lang: AppLanguage, keyConfigured: Boolean): TranscriptMessage {
        val text = if (keyConfigured) {
            BiText(
                en = "Namaskaram! Tap the microphone to connect directly to Gemini Live API (models/gemini-4-live) and speak in Telugu or English.",
                te = "నమస్కారం! Gemini Live API (models/gemini-4-live)తో నేరుగా కనెక్ట్ అయి తెలుగు లేదా ఇంగ్లీషులో మాట్లాడటానికి మైక్రోఫోన్ నొక్కండి."
            ).get(lang)
        } else {
            BiText(
                en = "Real Gemini Live voice is wired and ready, but GEMINI_API_KEY is not configured yet. Add your key in the AI Studio Secrets panel and rebuild to connect.",
                te = "నిజమైన Gemini Live వాయిస్ సిద్ధంగా ఉంది, కానీ GEMINI_API_KEY ఇంకా సెట్ చేయబడలేదు. AI Studio Secrets ప్యానెల్‌లో మీ కీ చేర్చి రీబిల్డ్ చేయండి."
            ).get(lang)
        }
        return TranscriptMessage(
            id = "welcome_msg",
            isUser = false,
            text = text,
            detectedLanguage = lang,
            isSampleResponse = false,
            timestampLabel = formatTimeNow()
        )
    }

    private fun formatTimeNow(): String =
        SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())

    override fun onCleared() {
        super.onCleared()
        liveClient.destroy()
    }
}
