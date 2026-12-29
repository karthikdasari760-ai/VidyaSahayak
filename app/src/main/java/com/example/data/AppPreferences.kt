package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.vidyaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "vidya_sahayak_prefs"
)

class AppPreferences(private val context: Context) {
    private val keyLanguage = stringPreferencesKey("selected_language")
    private val keyCheckedDocs = stringSetPreferencesKey("checked_document_ids")

    val languageFlow: Flow<AppLanguage> = context.vidyaDataStore.data.map { prefs ->
        when (prefs[keyLanguage]) {
            AppLanguage.TELUGU.code -> AppLanguage.TELUGU
            else -> AppLanguage.ENGLISH
        }
    }

    val checkedDocumentIdsFlow: Flow<Set<String>> = context.vidyaDataStore.data.map { prefs ->
        prefs[keyCheckedDocs] ?: emptySet()
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.vidyaDataStore.edit { prefs ->
            prefs[keyLanguage] = language.code
        }
    }

    suspend fun toggleDocumentChecked(documentId: String) {
        context.vidyaDataStore.edit { prefs ->
            val current = prefs[keyCheckedDocs]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(documentId)) {
                current.remove(documentId)
            }
            prefs[keyCheckedDocs] = current
        }
    }

    suspend fun resetDocuments() {
        context.vidyaDataStore.edit { prefs ->
            prefs[keyCheckedDocs] = emptySet()
        }
    }
}
