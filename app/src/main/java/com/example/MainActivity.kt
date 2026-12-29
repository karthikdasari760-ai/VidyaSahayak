package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppDestination
import com.example.data.AppLanguage
import com.example.data.AppStrings
import com.example.data.BiText
import com.example.data.VidyaDocsFaqsContent
import com.example.ui.components.TalkToAssistantFab
import com.example.ui.components.VidyaTopBar
import com.example.ui.components.VoiceAssistantSheet
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AdmissionsScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.DocumentsScreen
import com.example.ui.screens.FaqsScreen
import com.example.ui.screens.FeeReimbursementScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ScholarshipsScreen
import com.example.ui.theme.BrandGold
import com.example.ui.theme.VidyaSahayakTheme
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VidyaSahayakApp()
        }
    }
}

private data class NavMeta(
    val destination: AppDestination,
    val label: BiText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val allNavDestinations = listOf(
    NavMeta(AppDestination.HOME, AppStrings.navHome, Icons.Filled.Home, Icons.Outlined.Home),
    NavMeta(AppDestination.SCHOLARSHIPS, AppStrings.navScholarships, Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium),
    NavMeta(AppDestination.ADMISSIONS, AppStrings.navAdmissions, Icons.Filled.School, Icons.Outlined.School),
    NavMeta(AppDestination.FEE_REIMBURSEMENT, AppStrings.navFeeReimb, Icons.Filled.AccountBalance, Icons.Outlined.AccountBalance),
    NavMeta(AppDestination.DOCUMENTS, AppStrings.navDocuments, Icons.Filled.Checklist, Icons.Outlined.Checklist),
    NavMeta(AppDestination.FAQS, AppStrings.navFaqs, Icons.Filled.Quiz, Icons.Outlined.Quiz),
    NavMeta(AppDestination.ABOUT, AppStrings.navAbout, Icons.Filled.Groups, Icons.Outlined.Groups),
    NavMeta(AppDestination.CONTACT, AppStrings.navContact, Icons.Filled.MailOutline, Icons.Outlined.MailOutline)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VidyaSahayakApp(
    viewModel: MainViewModel = viewModel()
) {
    val language by viewModel.language.collectAsStateWithLifecycle()
    val checkedDocs by viewModel.checkedDocumentIds.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.searchResults.collectAsStateWithLifecycle()
    val inquiries by viewModel.submittedInquiries.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()

    var currentDestination by remember { mutableStateOf(AppDestination.HOME) }
    var showMoreSheet by remember { mutableStateOf(false) }

    BackHandler(enabled = currentDestination != AppDestination.HOME || showMoreSheet) {
        if (showMoreSheet) {
            showMoreSheet = false
        } else {
            currentDestination = AppDestination.HOME
        }
    }

    val screenTitle = when (currentDestination) {
        AppDestination.HOME -> AppStrings.appName.get(language)
        AppDestination.SCHOLARSHIPS -> AppStrings.navScholarships.get(language)
        AppDestination.ADMISSIONS -> AppStrings.navAdmissions.get(language)
        AppDestination.FEE_REIMBURSEMENT -> AppStrings.navFeeReimbFull.get(language)
        AppDestination.DOCUMENTS -> AppStrings.navDocuments.get(language)
        AppDestination.FAQS -> AppStrings.navFaqs.get(language)
        AppDestination.ABOUT -> AppStrings.navAbout.get(language)
        AppDestination.CONTACT -> AppStrings.navContact.get(language)
    }

    VidyaSahayakTheme(isTelugu = language == AppLanguage.TELUGU) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    VidyaTopBar(
                        title = screenTitle,
                        language = language,
                        showBack = currentDestination != AppDestination.HOME,
                        onBack = { currentDestination = AppDestination.HOME },
                        onToggleLanguage = { viewModel.toggleLanguage() }
                    )
                },
                bottomBar = {
                    if (!useNavRail) {
                        CompactBottomNavigation(
                            currentDestination = currentDestination,
                            language = language,
                            onSelect = { dest -> currentDestination = dest },
                            onOpenMore = { showMoreSheet = true }
                        )
                    }
                },
                floatingActionButton = {
                    TalkToAssistantFab(
                        language = language,
                        onClick = { viewModel.openVoiceAssistant() }
                    )
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useNavRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxHeight()
                                .verticalScroll(rememberScrollState())
                        ) {
                            Spacer(modifier = Modifier.size(8.dp))
                            allNavDestinations.forEach { meta ->
                                val selected = currentDestination == meta.destination
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { currentDestination = meta.destination },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                                            contentDescription = meta.label.get(language)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = meta.label.get(language),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag("rail_${meta.destination.route}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        when (currentDestination) {
                            AppDestination.HOME -> HomeScreen(
                                language = language,
                                searchQuery = searchQuery,
                                searchResults = searchResults,
                                checkedDocsCount = checkedDocs.size,
                                totalDocsCount = VidyaDocsFaqsContent.documents.size,
                                onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                                onNavigate = { dest -> currentDestination = dest },
                                onOpenAssistant = { viewModel.openVoiceAssistant() }
                            )

                            AppDestination.SCHOLARSHIPS -> ScholarshipsScreen(language = language)
                            AppDestination.ADMISSIONS -> AdmissionsScreen(language = language)
                            AppDestination.FEE_REIMBURSEMENT -> FeeReimbursementScreen(language = language)
                            AppDestination.DOCUMENTS -> DocumentsScreen(
                                language = language,
                                checkedIds = checkedDocs,
                                onToggleDocument = { viewModel.toggleDocument(it) },
                                onResetChecklist = { viewModel.resetDocuments() }
                            )
                            AppDestination.FAQS -> FaqsScreen(language = language)
                            AppDestination.ABOUT -> AboutScreen(language = language)
                            AppDestination.CONTACT -> ContactScreen(
                                language = language,
                                submittedInquiries = inquiries,
                                onSubmitInquiry = { viewModel.submitInquiryPreview(it) }
                            )
                        }
                    }
                }
            }

            // "More" Menu Sheet on Mobile for Fee Reimbursement, FAQs, About Us, Contact
            if (showMoreSheet) {
                ModalBottomSheet(
                    onDismissRequest = { showMoreSheet = false },
                    containerColor = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = AppStrings.exploreAllPages.get(language),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        val moreItems = listOf(
                            allNavDestinations[3], // Fee Reimbursement
                            allNavDestinations[5], // FAQs
                            allNavDestinations[6], // About Us
                            allNavDestinations[7]  // Contact
                        )
                        moreItems.forEachIndexed { idx, meta ->
                            val isCurrent = currentDestination == meta.destination
                            Surface(
                                color = if (isCurrent) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.surface
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        currentDestination = meta.destination
                                        showMoreSheet = false
                                    }
                                    .testTag("more_item_${meta.destination.route}")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = meta.selectedIcon,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Text(
                                        text = if (meta.destination == AppDestination.FEE_REIMBURSEMENT) {
                                            AppStrings.navFeeReimbFull.get(language)
                                        } else {
                                            meta.label.get(language)
                                        },
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        tint = BrandGold,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                            if (idx < moreItems.lastIndex) {
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            }
                        }
                        Spacer(modifier = Modifier.size(16.dp))
                    }
                }
            }

            // AI Voice Assistant Modal
            if (voiceState.isSheetOpen) {
                VoiceAssistantSheet(
                    language = language,
                    uiState = voiceState,
                    onDismiss = { viewModel.closeVoiceAssistant() },
                    onSelectLanguageMode = { viewModel.setVoiceLanguageMode(it) },
                    onStartListening = { viewModel.startMicrophoneListening() },
                    onStopListening = { viewModel.stopMicrophoneListening() },
                    onPermissionDenied = { viewModel.onMicrophonePermissionDenied() },
                    onSubmitQuery = { viewModel.submitAssistantQuery(it) },
                    onToggleMute = { viewModel.toggleMute() },
                    onDisconnect = { viewModel.disconnectVoiceSession() },
                    onNavigateToGuide = { dest -> currentDestination = dest }
                )
            }
        }
    }
}

@Composable
private fun CompactBottomNavigation(
    currentDestination: AppDestination,
    language: AppLanguage,
    onSelect: (AppDestination) -> Unit,
    onOpenMore: () -> Unit
) {
    val isMoreSelected = currentDestination in setOf(
        AppDestination.FEE_REIMBURSEMENT,
        AppDestination.FAQS,
        AppDestination.ABOUT,
        AppDestination.CONTACT
    )
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 3.dp
    ) {
        val mainTabs = listOf(
            allNavDestinations[0], // Home
            allNavDestinations[1], // Scholarships
            allNavDestinations[2], // Admissions
            allNavDestinations[4]  // Documents
        )
        mainTabs.forEach { meta ->
            val selected = currentDestination == meta.destination
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(meta.destination) },
                icon = {
                    Icon(
                        imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                        contentDescription = meta.label.get(language)
                    )
                },
                label = {
                    Text(
                        text = meta.label.get(language),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.testTag("nav_${meta.destination.route}")
            )
        }
        NavigationBarItem(
            selected = isMoreSelected,
            onClick = onOpenMore,
            icon = {
                Icon(
                    imageVector = Icons.Filled.Menu,
                    contentDescription = AppStrings.navMore.get(language)
                )
            },
            label = {
                Text(
                    text = AppStrings.navMore.get(language),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelSmall
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_more")
        )
    }
}
