package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.BiText
import com.example.data.ContactInquiry
import com.example.data.VerificationStatus
import com.example.ui.components.OfficialPortalButton
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustBadge
import com.example.ui.components.TrustReminderBanner
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.TrustGreen

@Composable
fun ContactScreen(
    language: AppLanguage,
    submittedInquiries: List<ContactInquiry>,
    onSubmitInquiry: (ContactInquiry) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var contact by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    var selectedTopicIdx by rememberSaveable { mutableStateOf(0) }
    var validationError by remember { mutableStateOf<String?>(null) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val topics = listOf(
        BiText("Scholarships", "స్కాలర్‌షిప్‌లు"),
        BiText("Admissions", "ప్రవేశాలు"),
        BiText("Fee Reimbursement", "ఫీజు రీయింబర్స్‌మెంట్"),
        BiText("Documents", "పత్రాలు"),
        BiText("Feedback", "సూచన")
    )

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = TrustGreen
                )
            },
            title = { Text(AppStrings.contactSuccessTitle.get(language)) },
            text = {
                Text(
                    text = if (language == AppLanguage.TELUGU) {
                        "మీ సందేశం ఈ ఫోన్‌లోనే ప్రివ్యూగా సేవ్ చేయబడింది. లైవ్ బ్యాక్‌ఎండ్ కనెక్ట్ అయ్యే వరకు ఇది బయటకు పంపబడదు. అధికారిక పథకాల సహాయానికి ప్రభుత్వ పోర్టల్‌ను సంప్రదించండి."
                    } else {
                        "Your inquiry has been validated and saved as an offline preview on this device. No external message was sent. For official scheme support, please contact the relevant government portal."
                    }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = { showSuccessDialog = false },
                    modifier = Modifier.testTag("contact_success_ok_button")
                ) {
                    Text(if (language == AppLanguage.TELUGU) "సరే" else "OK")
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                title = AppStrings.contactTitle.get(language),
                subtitle = AppStrings.contactSubtitle.get(language),
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }

        // Offline preview notice
        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = GoldContainer,
                border = BorderStroke(1.dp, GoldBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = OnGoldContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = AppStrings.contactOfflineNotice.get(language),
                        style = MaterialTheme.typography.bodySmall,
                        color = OnGoldContainer
                    )
                }
            }
        }

        // Inquiry Form Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = AppStrings.contactFormTitle.get(language),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    OutlinedTextField(
                        value = name,
                        onValueChange = {
                            name = it
                            validationError = null
                        },
                        label = { Text(AppStrings.fieldName.get(language)) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_name_input")
                    )

                    OutlinedTextField(
                        value = contact,
                        onValueChange = {
                            contact = it
                            validationError = null
                        },
                        label = { Text(AppStrings.fieldContact.get(language)) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_phone_email_input")
                    )

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = AppStrings.fieldCategory.get(language),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            topics.forEachIndexed { idx, topic ->
                                FilterChip(
                                    selected = selectedTopicIdx == idx,
                                    onClick = { selectedTopicIdx = idx },
                                    label = { Text(topic.get(language)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    )
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = message,
                        onValueChange = {
                            message = it
                            validationError = null
                        },
                        label = { Text(AppStrings.fieldMessage.get(language)) },
                        minLines = 3,
                        maxLines = 6,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("contact_message_input")
                    )

                    if (validationError != null) {
                        Text(
                            text = validationError.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    Button(
                        onClick = {
                            if (name.isBlank() || contact.isBlank() || message.isBlank()) {
                                validationError = AppStrings.contactErrorRequired.get(language)
                            } else {
                                onSubmitInquiry(
                                    ContactInquiry(
                                        name = name.trim(),
                                        contact = contact.trim(),
                                        category = topics[selectedTopicIdx].get(language),
                                        message = message.trim()
                                    )
                                )
                                name = ""
                                contact = ""
                                message = ""
                                showSuccessDialog = true
                            }
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("contact_submit_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(AppStrings.btnSubmit.get(language))
                    }
                }
            }
        }

        // Local Submitted Previews (if any)
        if (submittedInquiries.isNotEmpty()) {
            items(submittedInquiries) { inquiry ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, TrustGreen.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 900.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = TrustGreen,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${inquiry.category} • ${inquiry.name}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = TrustGreen
                            )
                        }
                        Text(
                            text = inquiry.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        // Support Information (Clearly Labeled Placeholder)
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = AppStrings.contactSupportTitle.get(language),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    TrustBadge(status = VerificationStatus.SAMPLE_GUIDE, language = language)

                    SupportRow(Icons.Filled.Email, "support@vidyasahayak.example (Sample Placeholder)")
                    SupportRow(Icons.Filled.Phone, "Official helpline numbers: check each .gov.in portal directly")
                    SupportRow(
                        Icons.Filled.Schedule,
                        if (language == AppLanguage.TELUGU) {
                            "కమ్యూనిటీ మార్గదర్శనం — సోమ నుండి శని, 9:00 AM – 6:00 PM (నమూనా)"
                        } else {
                            "Sample community desk hours — Mon to Sat, 9:00 AM – 6:00 PM"
                        }
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                    OfficialPortalButton(
                        label = "National Scholarship Portal Helpdesk",
                        url = "https://scholarships.gov.in",
                        language = language,
                        testTag = "contact_nsp_portal_button"
                    )
                }
            }
        }

        item {
            TrustReminderBanner(
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }
    }
}

@Composable
private fun SupportRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
