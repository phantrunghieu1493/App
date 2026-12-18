package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.WitnessViewModel
import com.example.ui.components.WitnessBottomBar
import com.example.ui.components.WitnessNavigationRail
import com.example.ui.screens.ArchiveScreen
import com.example.ui.screens.DiscoverScreen
import com.example.ui.screens.LensScreen
import com.example.ui.screens.TimelineScreen
import com.example.ui.screens.WitnessReaderScreen
import com.example.ui.theme.NhanChungLangTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: WitnessViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            NhanChungLangTheme(darkTheme = uiState.darkTheme) {
                WitnessAppRoot(
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
private fun WitnessAppRoot(
    viewModel: WitnessViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var currentTab by rememberSaveable { mutableStateOf(AppTab.DISCOVER) }
    val activeStory = uiState.activeStory

    AnimatedContent(
        targetState = activeStory,
        transitionSpec = {
            if (targetState != null) {
                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith fadeOut()
            } else {
                fadeIn() togetherWith (slideOutHorizontally { it / 4 } + fadeOut())
            }
        },
        label = "root_navigation"
    ) { story ->
        if (story != null) {
            WitnessReaderScreen(
                story = story,
                nextStory = viewModel.getNextStory(story.id),
                isRead = uiState.readIds.contains(story.id),
                isBookmarked = uiState.bookmarkedIds.contains(story.id),
                isQuoteSaved = uiState.savedQuotes.contains(WitnessViewModel.formatQuoteEntry(story)),
                fontScale = uiState.fontScale,
                onBack = viewModel::closeStory,
                onToggleRead = { viewModel.toggleRead(story.id) },
                onToggleBookmark = { viewModel.toggleBookmark(story.id) },
                onToggleSaveQuote = { viewModel.toggleSavedQuote(story) },
                onOpenNext = { nextId -> viewModel.openStory(nextId) }
            )
        } else {
            BackHandler(enabled = currentTab != AppTab.DISCOVER) {
                currentTab = AppTab.DISCOVER
            }
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                if (useRail) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        WitnessNavigationRail(
                            currentTab = currentTab,
                            onSelectTab = { currentTab = it }
                        )
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            TabContent(
                                currentTab = currentTab,
                                viewModel = viewModel,
                                modifier = Modifier.widthIn(max = 760.dp)
                            )
                        }
                    }
                } else {
                    Scaffold(
                        bottomBar = {
                            WitnessBottomBar(
                                currentTab = currentTab,
                                onSelectTab = { currentTab = it }
                            )
                        }
                    ) { innerPadding ->
                        TabContent(
                            currentTab = currentTab,
                            viewModel = viewModel,
                            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabContent(
    currentTab: AppTab,
    viewModel: WitnessViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    AnimatedContent(
        targetState = currentTab,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        modifier = modifier.fillMaxSize(),
        label = "tab_content"
    ) { tab ->
        when (tab) {
            AppTab.DISCOVER -> DiscoverScreen(
                uiState = uiState,
                onSelectEra = viewModel::selectEraFilter,
                onOpenStory = viewModel::openStory,
                onToggleBookmark = viewModel::toggleBookmark
            )
            AppTab.TIMELINE -> TimelineScreen(
                uiState = uiState,
                onOpenStory = viewModel::openStory
            )
            AppTab.LENS -> LensScreen(
                uiState = uiState,
                onSelectStory = viewModel::selectLensStory,
                onBalanceChange = viewModel::updateLensBalance,
                onOpenStory = viewModel::openStory
            )
            AppTab.ARCHIVE -> ArchiveScreen(
                uiState = uiState,
                onOpenStory = viewModel::openStory,
                onToggleBookmark = viewModel::toggleBookmark,
                onRemoveQuote = viewModel::removeSavedQuote,
                onSetDarkTheme = viewModel::setDarkTheme,
                onSetFontScale = viewModel::setFontScale
            )
        }
    }
}
