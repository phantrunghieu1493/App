package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.FontScalePreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.witnessDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "nhan_chung_lang_prefs"
)

data class PersistedPreferences(
    val readIds: Set<String> = emptySet(),
    val bookmarkedIds: Set<String> = emptySet(),
    val savedQuotes: Set<String> = emptySet(),
    val darkTheme: Boolean = true,
    val fontScale: FontScalePreset = FontScalePreset.MEDIUM
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val READ_IDS = stringSetPreferencesKey("read_story_ids")
        val BOOKMARKED_IDS = stringSetPreferencesKey("bookmarked_story_ids")
        val SAVED_QUOTES = stringSetPreferencesKey("saved_quotes")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val FONT_SCALE = stringPreferencesKey("font_scale")
    }

    val preferencesFlow: Flow<PersistedPreferences> = context.witnessDataStore.data.map { prefs ->
        val scaleName = prefs[Keys.FONT_SCALE]
        val scale = FontScalePreset.entries.firstOrNull { it.name == scaleName }
            ?: FontScalePreset.MEDIUM
        PersistedPreferences(
            readIds = prefs[Keys.READ_IDS] ?: emptySet(),
            bookmarkedIds = prefs[Keys.BOOKMARKED_IDS] ?: emptySet(),
            savedQuotes = prefs[Keys.SAVED_QUOTES] ?: emptySet(),
            darkTheme = prefs[Keys.DARK_THEME] ?: true,
            fontScale = scale
        )
    }

    suspend fun toggleRead(storyId: String) {
        context.witnessDataStore.edit { prefs ->
            val current = prefs[Keys.READ_IDS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(storyId)) current.remove(storyId)
            prefs[Keys.READ_IDS] = current
        }
    }

    suspend fun markRead(storyId: String) {
        context.witnessDataStore.edit { prefs ->
            val current = prefs[Keys.READ_IDS]?.toMutableSet() ?: mutableSetOf()
            current.add(storyId)
            prefs[Keys.READ_IDS] = current
        }
    }

    suspend fun toggleBookmark(storyId: String) {
        context.witnessDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_IDS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(storyId)) current.remove(storyId)
            prefs[Keys.BOOKMARKED_IDS] = current
        }
    }

    suspend fun toggleSavedQuote(quoteEntry: String) {
        context.witnessDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_QUOTES]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(quoteEntry)) current.remove(quoteEntry)
            prefs[Keys.SAVED_QUOTES] = current
        }
    }

    suspend fun setDarkTheme(isDark: Boolean) {
        context.witnessDataStore.edit { prefs ->
            prefs[Keys.DARK_THEME] = isDark
        }
    }

    suspend fun setFontScale(preset: FontScalePreset) {
        context.witnessDataStore.edit { prefs ->
            prefs[Keys.FONT_SCALE] = preset.name
        }
    }
}
