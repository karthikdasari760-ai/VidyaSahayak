package com.example.data

object LanguageDetector {
    // Telugu Unicode block: U+0C00 to U+0C7F
    fun detect(text: String, mode: VoiceLanguageMode, fallback: AppLanguage): AppLanguage {
        return when (mode) {
            VoiceLanguageMode.ENGLISH -> AppLanguage.ENGLISH
            VoiceLanguageMode.TELUGU -> AppLanguage.TELUGU
            VoiceLanguageMode.AUTO -> {
                val hasTeluguScript = text.any { ch -> ch in '\u0C00'..'\u0C7F' }
                if (hasTeluguScript) {
                    AppLanguage.TELUGU
                } else {
                    val lower = text.lowercase()
                    val transliteratedTeluguKeywords = listOf(
                        "vidyarthi", "scholarship kavali", "ela", "eppudu", "enti",
                        "cheppu", "telugu", "namaskaram", "kavala", "gurinchi"
                    )
                    if (transliteratedTeluguKeywords.any { it in lower } && fallback == AppLanguage.TELUGU) {
                        AppLanguage.TELUGU
                    } else if (text.any { it.isLetter() }) {
                        AppLanguage.ENGLISH
                    } else {
                        fallback
                    }
                }
            }
        }
    }
}
