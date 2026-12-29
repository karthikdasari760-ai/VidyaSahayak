package com.example.data

enum class AppLanguage(val code: String, val label: String) {
    ENGLISH("en", "EN"),
    TELUGU("te", "తెలుగు")
}

data class BiText(
    val en: String,
    val te: String
) {
    fun get(lang: AppLanguage): String = if (lang == AppLanguage.TELUGU) te else en
}

enum class AppDestination(val route: String) {
    HOME("home"),
    SCHOLARSHIPS("scholarships"),
    ADMISSIONS("admissions"),
    FEE_REIMBURSEMENT("fee_reimbursement"),
    DOCUMENTS("documents"),
    FAQS("faqs"),
    ABOUT("about"),
    CONTACT("contact")
}

enum class VerificationStatus {
    OFFICIAL_PORTAL,
    SAMPLE_GUIDE
}

enum class ScholarshipCategory {
    ALL,
    CENTRAL,
    STATE,
    GIRLS_SPECIAL,
    SAMPLE
}

data class ScholarshipItem(
    val id: String,
    val title: BiText,
    val provider: BiText,
    val category: ScholarshipCategory,
    val status: VerificationStatus,
    val lastVerified: String,
    val summary: BiText,
    val eligibility: List<BiText>,
    val benefits: BiText,
    val documents: List<BiText>,
    val howToApply: List<BiText>,
    val deadlineNote: BiText,
    val officialUrl: String,
    val officialLinkLabel: BiText
)

data class AdmissionPathway(
    val id: String,
    val title: BiText,
    val streamTag: BiText,
    val status: VerificationStatus,
    val lastVerified: String,
    val overview: BiText,
    val exams: BiText,
    val eligibility: List<BiText>,
    val counsellingSteps: List<BiText>,
    val officialUrl: String,
    val officialLinkLabel: BiText
)

data class FeeReimbursementStep(
    val stepNumber: Int,
    val title: BiText,
    val description: BiText
)

data class FeeReimbursementSection(
    val id: String,
    val title: BiText,
    val subtitle: BiText,
    val points: List<BiText>,
    val officialUrl: String? = null,
    val officialLinkLabel: BiText? = null
)

enum class DocumentCategory {
    ALL,
    IDENTITY,
    ACADEMIC,
    INCOME_CATEGORY,
    BANK_RESIDENCY
}

data class DocumentItem(
    val id: String,
    val title: BiText,
    val category: DocumentCategory,
    val isMandatoryUsually: Boolean,
    val whyNeeded: BiText,
    val whereToGet: BiText,
    val tip: BiText
)

enum class FaqCategory {
    ALL,
    SCHOLARSHIPS,
    ADMISSIONS,
    FEE_REIMBURSEMENT,
    DOCUMENTS,
    ASSISTANT
}

data class FaqItem(
    val id: String,
    val category: FaqCategory,
    val question: BiText,
    val answer: BiText,
    val status: VerificationStatus = VerificationStatus.OFFICIAL_PORTAL,
    val lastVerified: String = "Dec 2026"
)

data class SearchResult(
    val id: String,
    val title: BiText,
    val snippet: BiText,
    val categoryLabel: BiText,
    val destination: AppDestination,
    val isSample: Boolean = false
)

enum class VoiceState {
    IDLE,
    CONNECTING,
    CONNECTED,
    LISTENING,
    THINKING,
    SPEAKING,
    PERMISSION_REQUIRED,
    MISSING_KEY,
    ERROR
}

enum class VoiceLanguageMode(val label: BiText) {
    AUTO(BiText("Auto", "ఆటో")),
    ENGLISH(BiText("English", "English")),
    TELUGU(BiText("తెలుగు", "తెలుగు"))
}

data class TranscriptMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val detectedLanguage: AppLanguage,
    val isSampleResponse: Boolean = false,
    val timestampLabel: String = ""
)

data class ContactInquiry(
    val name: String,
    val contact: String,
    val category: String,
    val message: String
)
