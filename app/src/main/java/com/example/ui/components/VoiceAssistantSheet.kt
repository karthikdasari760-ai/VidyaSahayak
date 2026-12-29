package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MicOff
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.AppDestination
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.TranscriptMessage
import com.example.data.VoiceLanguageMode
import com.example.data.VoiceState
import com.example.ui.theme.BrandGold
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.TrustGreen
import com.example.viewmodel.VoiceAssistantUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VoiceAssistantSheet(
    language: AppLanguage,
    uiState: VoiceAssistantUiState,
    onDismiss: () -> Unit,
    onSelectLanguageMode: (VoiceLanguageMode) -> Unit,
    onStartListening: () -> Unit,
    onStopListening: () -> Unit,
    onPermissionDenied: () -> Unit,
    onSubmitQuery: (String) -> Unit,
    onToggleMute: () -> Unit,
    onDisconnect: () -> Unit,
    onNavigateToGuide: (AppDestination) -> Unit
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val listState = rememberLazyListState()
    var typedInput by remember { mutableStateOf("") }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onStartListening()
        } else {
            onPermissionDenied()
        }
    }

    fun requestOrStartListening() {
        val hasPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (hasPermission) {
            onStartListening()
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.lastIndex)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 16.dp)
                .padding(bottom = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = AppStrings.assistantTitle.get(language),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = when {
                            uiState.isLiveVoiceConnected ->
                                if (language == AppLanguage.TELUGU) "Gemini Live కనెక్ట్ అయింది" else "Gemini Live Connected"
                            uiState.state == VoiceState.CONNECTING ->
                                AppStrings.stateConnecting.get(language)
                            !uiState.isApiKeyConfigured ->
                                if (language == AppLanguage.TELUGU) "API కీ అవసరం" else "API Key Required"
                            else ->
                                if (language == AppLanguage.TELUGU) "డిస్కనెక్ట్ అయింది" else "Disconnected • Ready"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = if (uiState.isLiveVoiceConnected) TrustGreen else OnGoldContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("assistant_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = if (language == AppLanguage.TELUGU) "మూసివేయండి" else "Close"
                    )
                }
            }

            // Honest API Key / Connection Banner (never claim connected until setupComplete)
            if (!uiState.isApiKeyConfigured) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = GoldContainer,
                    border = BorderStroke(1.dp, GoldBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Info,
                            contentDescription = null,
                            tint = OnGoldContainer,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = AppStrings.assistantMissingKeyBanner.get(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = OnGoldContainer
                        )
                    }
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(
                                    color = if (uiState.isLiveVoiceConnected) TrustGreen else BrandGold,
                                    shape = CircleShape
                                )
                        )
                        Text(
                            text = AppStrings.assistantPrototypeSecurityNote.get(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }

            // Language Mode Selector (Auto / English / Telugu)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                VoiceLanguageMode.entries.forEach { mode ->
                    FilterChip(
                        selected = uiState.languageMode == mode,
                        onClick = { onSelectLanguageMode(mode) },
                        label = {
                            Text(
                                text = mode.label.get(language),
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("voice_lang_${mode.name.lowercase()}")
                    )
                }
            }

            // Animated State Orb + Microphone Primary Control
            VoiceStatusStage(
                state = uiState.state,
                language = language,
                partialTranscript = uiState.livePartialTranscript,
                errorMessage = uiState.errorMessage,
                onMicTap = {
                    if (uiState.state == VoiceState.LISTENING) {
                        onStopListening()
                    } else {
                        requestOrStartListening()
                    }
                },
                onGrantPermission = { requestOrStartListening() }
            )

            // Quick Prompt Suggestions
            val suggestions = if (language == AppLanguage.TELUGU) {
                listOf("స్కాలర్‌షిప్‌లు", "ఫీజు రీయింబర్స్‌మెంట్", "అవసరమైన పత్రాలు", "కళాశాల ప్రవేశాలు")
            } else {
                listOf("Scholarships", "Fee Reimbursement", "Required documents", "College admissions")
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                suggestions.forEach { prompt ->
                    SuggestionChip(
                        onClick = { onSubmitQuery(prompt) },
                        label = {
                            Text(
                                text = prompt,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    )
                }
            }

            // Conversation Transcript Area
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp, max = 210.dp)
            ) {
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.messages, key = { it.id }) { msg ->
                        TranscriptBubble(
                            message = msg,
                            appLanguage = language
                        )
                    }
                    if (uiState.lastSuggestedDestination != null) {
                        item {
                            TextButton(
                                onClick = {
                                    val dest = uiState.lastSuggestedDestination
                                    onDismiss()
                                    onNavigateToGuide(dest)
                                },
                                modifier = Modifier.testTag("assistant_open_guide_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(AppStrings.openRelatedGuide.get(language))
                            }
                        }
                    }
                }
            }

            // Type-a-question Input Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = typedInput,
                    onValueChange = { typedInput = it },
                    placeholder = {
                        Text(
                            text = AppStrings.typeQuestionHint.get(language),
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(50.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (typedInput.isNotBlank()) {
                                onSubmitQuery(typedInput)
                                typedInput = ""
                            }
                        }
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("assistant_text_input")
                )
                IconButton(
                    onClick = {
                        if (typedInput.isNotBlank()) {
                            onSubmitQuery(typedInput)
                            typedInput = ""
                        }
                    },
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                        .testTag("assistant_send_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Send",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            // Mute & Disconnect Controls (48.dp+ touch targets)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleMute,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("assistant_mute_button")
                ) {
                    Icon(
                        imageVector = if (uiState.isMuted) {
                            Icons.AutoMirrored.Filled.VolumeOff
                        } else {
                            Icons.AutoMirrored.Filled.VolumeUp
                        },
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (uiState.isMuted) AppStrings.btnUnmute.get(language)
                        else AppStrings.btnMute.get(language),
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Button(
                    onClick = onDisconnect,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("assistant_disconnect_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CallEnd,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = AppStrings.btnDisconnect.get(language),
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun VoiceStatusStage(
    state: VoiceState,
    language: AppLanguage,
    partialTranscript: String,
    errorMessage: String?,
    onMicTap: () -> Unit,
    onGrantPermission: () -> Unit
) {
    val active = state == VoiceState.LISTENING ||
        state == VoiceState.THINKING ||
        state == VoiceState.SPEAKING ||
        state == VoiceState.CONNECTING
    val transition = rememberInfiniteTransition(label = "voice_pulse")
    val pulse by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1300, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse"
    )

    val ringColor = when (state) {
        VoiceState.LISTENING -> MaterialTheme.colorScheme.primary
        VoiceState.CONNECTED -> TrustGreen
        VoiceState.CONNECTING, VoiceState.THINKING, VoiceState.MISSING_KEY -> BrandGold
        VoiceState.SPEAKING -> TrustGreen
        VoiceState.ERROR, VoiceState.PERMISSION_REQUIRED -> MaterialTheme.colorScheme.error
        VoiceState.IDLE -> MaterialTheme.colorScheme.outline
    }

    val statusText = when (state) {
        VoiceState.IDLE -> AppStrings.stateIdle.get(language)
        VoiceState.CONNECTING -> AppStrings.stateConnecting.get(language)
        VoiceState.CONNECTED -> AppStrings.stateConnected.get(language)
        VoiceState.LISTENING -> AppStrings.stateListening.get(language)
        VoiceState.THINKING -> AppStrings.stateThinking.get(language)
        VoiceState.SPEAKING -> AppStrings.stateSpeaking.get(language)
        VoiceState.PERMISSION_REQUIRED -> AppStrings.statePermission.get(language)
        VoiceState.MISSING_KEY -> AppStrings.stateMissingKey.get(language)
        VoiceState.ERROR -> errorMessage ?: "Live voice error"
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(92.dp)
        ) {
            Canvas(modifier = Modifier.size(92.dp)) {
                val center = this.center
                val baseRadius = size.minDimension * 0.34f
                if (active) {
                    val outerR = baseRadius + (size.minDimension * 0.16f * pulse)
                    drawCircle(
                        color = ringColor.copy(alpha = (1f - pulse) * 0.45f),
                        radius = outerR,
                        center = center
                    )
                    val innerR = baseRadius + (size.minDimension * 0.08f * ((pulse + 0.5f) % 1f))
                    drawCircle(
                        color = ringColor.copy(alpha = 0.25f),
                        radius = innerR,
                        center = center
                    )
                } else {
                    drawCircle(
                        color = ringColor.copy(alpha = 0.16f),
                        radius = baseRadius + 10.dp.toPx(),
                        center = center
                    )
                }
            }

            Surface(
                onClick = onMicTap,
                shape = CircleShape,
                color = if (state == VoiceState.LISTENING) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.primary,
                shadowElevation = 4.dp,
                modifier = Modifier
                    .size(62.dp)
                    .testTag("assistant_mic_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    val icon = when (state) {
                        VoiceState.LISTENING -> Icons.Filled.Stop
                        VoiceState.PERMISSION_REQUIRED -> Icons.Filled.MicOff
                        else -> Icons.Filled.Mic
                    }
                    Icon(
                        imageVector = icon,
                        contentDescription = statusText,
                        tint = if (state == VoiceState.LISTENING) Color.White else BrandGold,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }

        Text(
            text = statusText,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = if (state == VoiceState.ERROR || state == VoiceState.PERMISSION_REQUIRED) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.primary
            }
        )

        if (partialTranscript.isNotBlank()) {
            Text(
                text = "\"$partialTranscript\"",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (state == VoiceState.PERMISSION_REQUIRED) {
            TextButton(
                onClick = onGrantPermission,
                modifier = Modifier.testTag("assistant_grant_permission_button")
            ) {
                Text(AppStrings.btnGrantPermission.get(language))
            }
        }
    }
}

@Composable
private fun TranscriptBubble(
    message: TranscriptMessage,
    appLanguage: AppLanguage
) {
    val alignment = if (message.isUser) Alignment.End else Alignment.Start
    val bubbleColor = if (message.isUser) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }
    val textColor = if (message.isUser) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 14.dp,
                topEnd = 14.dp,
                bottomStart = if (message.isUser) 14.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 14.dp
            ),
            color = bubbleColor,
            border = if (!message.isUser) {
                BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            } else null,
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (message.isUser) {
                            if (appLanguage == AppLanguage.TELUGU) "మీరు" else "You"
                        } else {
                            "vidyaSahayak"
                        } + " • ${message.detectedLanguage.label}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (message.isUser) Color.White.copy(alpha = 0.85f)
                        else MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = message.timestampLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (message.isUser) Color.White.copy(alpha = 0.72f)
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodySmall,
                    color = textColor
                )

                if (!message.isUser && message.isSampleResponse) {
                    Text(
                        text = AppStrings.sampleReplyTag.get(appLanguage),
                        style = MaterialTheme.typography.labelSmall,
                        color = OnGoldContainer,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier
                            .background(GoldContainer, RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
