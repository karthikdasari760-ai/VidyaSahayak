package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.DocumentCategory
import com.example.data.DocumentItem
import com.example.data.VidyaDocsFaqsContent
import com.example.ui.components.SectionHeader
import com.example.ui.components.TrustReminderBanner
import com.example.ui.theme.BrandGold
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.TrustGreen
import com.example.ui.theme.TrustGreenContainer

@Composable
fun DocumentsScreen(
    language: AppLanguage,
    checkedIds: Set<String>,
    onToggleDocument: (String) -> Unit,
    onResetChecklist: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by rememberSaveable { mutableStateOf(DocumentCategory.ALL) }
    var expandedId by remember { mutableStateOf<String?>("doc_aadhaar") }
    var showResetDialog by remember { mutableStateOf(false) }

    val allDocs = VidyaDocsFaqsContent.documents
    val filteredDocs = remember(selectedCategory) {
        if (selectedCategory == DocumentCategory.ALL) allDocs
        else allDocs.filter { it.category == selectedCategory }
    }

    val readyCount = allDocs.count { it.id in checkedIds }
    val progress = if (allDocs.isNotEmpty()) readyCount.toFloat() / allDocs.size else 0f

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(AppStrings.docsResetConfirmTitle.get(language)) },
            text = { Text(AppStrings.docsResetConfirmBody.get(language)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetChecklist()
                        showResetDialog = false
                    },
                    modifier = Modifier.testTag("confirm_reset_docs_button")
                ) {
                    Text(AppStrings.docsReset.get(language))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(AppStrings.docsCancel.get(language))
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            SectionHeader(
                title = AppStrings.docsTitle.get(language),
                subtitle = AppStrings.docsSubtitle.get(language),
                lastVerified = VidyaDocsFaqsContent.LAST_VERIFIED_DATE,
                language = language,
                modifier = Modifier.widthIn(max = 900.dp)
            )
        }

        // Progress Card
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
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
                        Column {
                            Text(
                                text = AppStrings.docsProgressLabel.get(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = "$readyCount / ${allDocs.size}",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        if (readyCount > 0) {
                            TextButton(
                                onClick = { showResetDialog = true },
                                modifier = Modifier.testTag("reset_docs_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(4.dp))
                                Text(AppStrings.docsReset.get(language))
                            }
                        }
                    }

                    LinearProgressIndicator(
                        progress = { progress },
                        color = TrustGreen,
                        trackColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50.dp))
                    )
                }
            }
        }

        // Category Filter Chips
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 900.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val chips = listOf(
                    DocumentCategory.ALL to AppStrings.filterAll,
                    DocumentCategory.IDENTITY to AppStrings.docCatIdentity,
                    DocumentCategory.INCOME_CATEGORY to AppStrings.docCatIncome,
                    DocumentCategory.ACADEMIC to AppStrings.docCatAcademic,
                    DocumentCategory.BANK_RESIDENCY to AppStrings.docCatBank
                )
                chips.forEach { (cat, label) ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(label.get(language), style = MaterialTheme.typography.labelMedium) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.testTag("doc_filter_${cat.name.lowercase()}")
                    )
                }
            }
        }

        items(filteredDocs, key = { it.id }) { doc ->
            val checked = doc.id in checkedIds
            val expanded = expandedId == doc.id
            DocumentChecklistCard(
                item = doc,
                language = language,
                checked = checked,
                expanded = expanded,
                onToggleCheck = { onToggleDocument(doc.id) },
                onToggleExpand = {
                    expandedId = if (expanded) null else doc.id
                },
                modifier = Modifier.widthIn(max = 900.dp)
            )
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
private fun DocumentChecklistCard(
    item: DocumentItem,
    language: AppLanguage,
    checked: Boolean,
    expanded: Boolean,
    onToggleCheck: () -> Unit,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (checked) TrustGreen.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outlineVariant
    val badgeBg = if (item.isMandatoryUsually) TrustGreenContainer else GoldContainer
    val badgeFg = if (item.isMandatoryUsually) TrustGreen else OnGoldContainer
    val badgeText = if (item.isMandatoryUsually) {
        AppStrings.docUsuallyRequired.get(language)
    } else {
        AppStrings.docConditional.get(language)
    }

    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (checked) {
                TrustGreenContainer.copy(alpha = 0.35f)
            } else {
                MaterialTheme.colorScheme.surface
            }
        ),
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleCheck)
                    .padding(end = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = checked,
                    onCheckedChange = { onToggleCheck() },
                    colors = CheckboxDefaults.colors(checkedColor = TrustGreen),
                    modifier = Modifier.testTag("doc_check_${item.id}")
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = item.title.get(language),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None
                    )
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = badgeBg
                    ) {
                        Text(
                            text = badgeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = badgeFg,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                IconButton(
                    onClick = onToggleExpand,
                    modifier = Modifier.testTag("doc_expand_${item.id}")
                ) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (expanded) "Collapse details" else "Expand details"
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 12.dp, bottom = 10.dp, top = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    LabeledInfoLine(AppStrings.docWhyNeeded.get(language), item.whyNeeded.get(language))
                    LabeledInfoLine(AppStrings.docWhereToGet.get(language), item.whereToGet.get(language))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = GoldContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Lightbulb,
                                contentDescription = null,
                                tint = BrandGold,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${AppStrings.docTip.get(language)} ${item.tip.get(language)}",
                                style = MaterialTheme.typography.bodySmall,
                                color = OnGoldContainer
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LabeledInfoLine(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
