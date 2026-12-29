package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.FeeReimbursementStep
import com.example.data.VidyaAdmissionsFeeContent
import com.example.ui.components.OfficialPortalButton
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustReminderBanner
import com.example.ui.theme.BrandGold
import com.example.ui.theme.InfoAmber
import com.example.ui.theme.InfoAmberContainer

@Composable
fun FeeReimbursementScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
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
                title = AppStrings.feeTitle.get(language),
                subtitle = AppStrings.feeSubtitle.get(language),
                lastVerified = VidyaAdmissionsFeeContent.LAST_VERIFIED_DATE,
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }

        // Visual 5-Step Journey Timeline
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
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = AppStrings.feeJourneyTitle.get(language),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    VidyaAdmissionsFeeContent.feeJourneySteps.forEachIndexed { idx, step ->
                        TimelineStepRow(
                            step = step,
                            language = language,
                            showConnector = idx < VidyaAdmissionsFeeContent.feeJourneySteps.lastIndex
                        )
                    }
                }
            }
        }

        // Additional Explanation Cards (Types, Renewal, Mistakes)
        items(VidyaAdmissionsFeeContent.feeSections, key = { it.id }) { section ->
            val isMistakes = section.id == "fee_mistakes"
            val icon = when (section.id) {
                "fee_types" -> Icons.Filled.AccountBalance
                "fee_renewal" -> Icons.Filled.Autorenew
                else -> Icons.Filled.WarningAmber
            }
            val bgColor = if (isMistakes) InfoAmberContainer else MaterialTheme.colorScheme.surface
            val tint = if (isMistakes) InfoAmber else MaterialTheme.colorScheme.primary

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = bgColor),
                border = BorderStroke(
                    1.dp,
                    if (isMistakes) BrandGold else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(
                                    tint.copy(alpha = 0.14f),
                                    RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = tint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = section.title.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = section.subtitle.get(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    section.points.forEach { pt ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 7.dp)
                                    .size(6.dp)
                                    .background(tint, CircleShape)
                            )
                            Text(
                                text = pt.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    if (section.officialUrl != null && section.officialLinkLabel != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        OfficialPortalButton(
                            label = section.officialLinkLabel.get(language),
                            url = section.officialUrl,
                            language = language,
                            testTag = "fee_portal_${section.id}"
                        )
                    }
                }
            }
        }

        // State Portal Shortcuts
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (language == AppLanguage.TELUGU) {
                            "రాష్ట్ర ఫీజు రీయింబర్స్‌మెంట్ పోర్టల్‌లు"
                        } else {
                            "Official State Portals"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    OfficialPortalButton(
                        label = "AP Jnanabhumi (jnanabhumi.ap.gov.in)",
                        url = "https://jnanabhumi.ap.gov.in",
                        language = language,
                        testTag = "fee_btn_ap_jnanabhumi"
                    )
                    OfficialPortalButton(
                        label = "Telangana ePASS (telanganaepass.cgg.gov.in)",
                        url = "https://telanganaepass.cgg.gov.in",
                        language = language,
                        testTag = "fee_btn_ts_epass"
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
private fun TimelineStepRow(
    step: FeeReimbursementStep,
    language: AppLanguage,
    showConnector: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .background(MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${step.stepNumber}",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            if (showConnector) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(54.dp)
                        .background(BrandGold.copy(alpha = 0.65f))
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (showConnector) 16.dp else 4.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = step.title.get(language),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = step.description.get(language),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
