package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.UserPreferencesRepository
import com.example.data.WitnessRepository
import com.example.model.Era
import com.example.model.FontScalePreset
import com.example.model.MainUiState
import com.example.model.WitnessStory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WitnessViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(
        MainUiState(stories = WitnessRepository.allStories)
    )
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.preferencesFlow.collect { prefs ->
                _uiState.update { state ->
                    state.copy(
                        readIds = prefs.readIds,
                        bookmarkedIds = prefs.bookmarkedIds,
                        savedQuotes = prefs.savedQuotes,
                        darkTheme = prefs.darkTheme,
                        fontScale = prefs.fontScale
                    )
                }
            }
        }
    }

    fun selectEraFilter(era: Era?) {
        _uiState.update { it.copy(selectedEraFilter = era) }
    }

    fun openStory(storyId: String) {
        _uiState.update { it.copy(activeStoryId = storyId) }
        viewModelScope.launch {
            prefsRepo.markRead(storyId)
        }
    }

    fun closeStory() {
        _uiState.update { it.copy(activeStoryId = null) }
    }

    fun selectLensStory(storyId: String) {
        _uiState.update { it.copy(selectedLensStoryId = storyId) }
    }

    fun updateLensBalance(balance: Float) {
        _uiState.update { it.copy(lensBalance = balance.coerceIn(0f, 1f)) }
    }

    fun toggleRead(storyId: String) {
        viewModelScope.launch { prefsRepo.toggleRead(storyId) }
    }

    fun toggleBookmark(storyId: String) {
        viewModelScope.launch { prefsRepo.toggleBookmark(storyId) }
    }

    fun toggleSavedQuote(story: WitnessStory) {
        val entry = formatQuoteEntry(story)
        viewModelScope.launch { prefsRepo.toggleSavedQuote(entry) }
    }

    fun removeSavedQuote(entry: String) {
        viewModelScope.launch { prefsRepo.toggleSavedQuote(entry) }
    }

    fun setDarkTheme(isDark: Boolean) {
        viewModelScope.launch { prefsRepo.setDarkTheme(isDark) }
    }

    fun setFontScale(preset: FontScalePreset) {
        viewModelScope.launch { prefsRepo.setFontScale(preset) }
    }

    fun getNextStory(currentId: String): WitnessStory? {
        val list = _uiState.value.stories
        val idx = list.indexOfFirst { it.id == currentId }
        if (idx == -1 || list.isEmpty()) return null
        return list[(idx + 1) % list.size]
    }

    fun isQuoteSaved(story: WitnessStory): Boolean {
        return _uiState.value.savedQuotes.contains(formatQuoteEntry(story))
    }

    companion object {
        const val QUOTE_DELIMITER = "||"

        fun formatQuoteEntry(story: WitnessStory): String {
            return "${story.id}$QUOTE_DELIMITER${story.animalName}$QUOTE_DELIMITER${story.hauntingQuote}"
        }
    }
}
