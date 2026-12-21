package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppScreen
import com.example.data.MockFileData
import com.example.data.MyFilesViewModel
import com.example.ui.screens.CategoryDetailScreen
import com.example.ui.screens.EditHomeBottomSheet
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ManageStorageScreen
import com.example.ui.screens.ReviewFilesBottomSheet
import com.example.ui.screens.SettingsInfoDialog
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.MyFilesTheme
import com.example.ui.theme.MyFilesThemeDefaults
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MyFilesViewModel = viewModel()
            val themeModeFlow = remember(viewModel) {
                viewModel.uiState.map { it.settings.themeMode }.distinctUntilChanged()
            }
            val themeMode by themeModeFlow.collectAsStateWithLifecycle(
                initialValue = viewModel.uiState.value.settings.themeMode,
            )

            MyFilesTheme(themeMode = themeMode) {
                MyFilesApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun MyFilesApp(viewModel: MyFilesViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val tokens = MyFilesThemeDefaults.tokens
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val noDevicesMessage = stringResource(R.string.storage_share_snackbar)

    fun showMessage(text: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(text)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = state.currentScreen,
            transitionSpec = {
                val isForward = targetState != AppScreen.Home && initialState == AppScreen.Home
                if (isForward) {
                    (slideInHorizontally(tween(200)) { it / 4 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(200)) { -it / 8 } + fadeOut(tween(180)))
                } else {
                    (slideInHorizontally(tween(200)) { -it / 8 } + fadeIn(tween(200))) togetherWith
                        (slideOutHorizontally(tween(200)) { it / 4 } + fadeOut(tween(180)))
                }
            },
            label = "app_screen_transition",
        ) { screen ->
            when (screen) {
                AppScreen.Home -> HomeScreen(
                    state = state,
                    onCategoryClick = { category ->
                        viewModel.navigateTo(AppScreen.CategoryDetail(category))
                    },
                    onRecentHeaderClick = {
                        viewModel.showReviewSheet(
                            MockFileData.filesListSheet(
                                title = "Recent files",
                                totalSize = "157.4 MB",
                                items = MockFileData.recentFiles,
                            ),
                        )
                    },
                    onFileThumbClick = { item ->
                        viewModel.showReviewSheet(
                            MockFileData.filesListSheet(
                                title = item.name,
                                totalSize = item.sizeLabel,
                                items = listOf(item),
                            ),
                        )
                    },
                    onInternalStorageClick = {
                        viewModel.navigateTo(AppScreen.ManageStorage)
                    },
                    onSdCardClick = {
                        viewModel.showReviewSheet(
                            MockFileData.filesListSheet(
                                title = "SD card",
                                totalSize = "1.7 GB / 64 GB",
                                items = MockFileData.recentFiles,
                            ),
                        )
                    },
                    onStorageShareClick = {
                        showMessage(noDevicesMessage)
                    },
                    onManageStorageClick = {
                        viewModel.navigateTo(AppScreen.ManageStorage)
                    },
                    onRecycleBinClick = {
                        viewModel.showReviewSheet(MockFileData.recycleBinSheet())
                    },
                    onOverflowToggle = { expanded ->
                        viewModel.setOverflowMenuExpanded(expanded)
                    },
                    onToggleRecentFiles = {
                        viewModel.toggleRecentFilesVisibility()
                    },
                    onOpenSettings = {
                        viewModel.navigateTo(AppScreen.Settings)
                    },
                    onSearchQueryChange = { query ->
                        viewModel.updateSearchQuery(query)
                    },
                    onVoiceSearchClick = {
                        showMessage("Voice search is unavailable without microphone permission")
                    },
                )

                AppScreen.ManageStorage -> ManageStorageScreen(
                    onBack = { viewModel.navigateBack() },
                    onInternalSummaryClick = {
                        val snap = if (tokens.isDark) {
                            MockFileData.darkStorageSnapshot
                        } else {
                            MockFileData.lightStorageSnapshot
                        }
                        viewModel.showInfoSheet(
                            title = "Internal storage",
                            body = "${snap.internalUsedPercent}% used (${snap.internalSummary})\n\nLarge files: ${snap.largeFilesSize}\nDuplicate files: ${snap.duplicateFilesSize}\nRecycle bin: ${snap.recycleBinSize}",
                        )
                    },
                    onLargeFilesClick = {
                        viewModel.showReviewSheet(MockFileData.largeFilesSheet())
                    },
                    onDuplicateFilesClick = {
                        viewModel.showReviewSheet(MockFileData.duplicateFilesSheet())
                    },
                    onRecycleBinClick = {
                        viewModel.showReviewSheet(MockFileData.recycleBinSheet())
                    },
                    onReviewOldMediaClick = {
                        viewModel.showReviewSheet(
                            MockFileData.filesListSheet(
                                title = "Old media files",
                                totalSize = "14.83 GB",
                                items = MockFileData.oldMediaFiles,
                            ),
                        )
                    },
                    onReviewCompressedClick = {
                        viewModel.showReviewSheet(MockFileData.compressedFilesSheet())
                    },
                    onThumbClick = { item ->
                        viewModel.showReviewSheet(
                            MockFileData.filesListSheet(
                                title = item.name,
                                totalSize = item.sizeLabel,
                                items = listOf(item),
                            ),
                        )
                    },
                )

                is AppScreen.CategoryDetail -> {
                    val category = screen.category
                    CategoryDetailScreen(
                        category = category,
                        onBack = { viewModel.navigateBack() },
                        onReviewCategoryClick = {
                            viewModel.showReviewSheet(
                                MockFileData.filesListSheet(
                                    title = category.title,
                                    totalSize = category.totalSize,
                                    items = MockFileData.categoryThumbnails(category),
                                ),
                            )
                        },
                        onReviewPreEditClick = {
                            viewModel.showReviewSheet(MockFileData.preEditBackupsSheet())
                        },
                        onReviewUnusedAppsClick = {
                            viewModel.showReviewSheet(MockFileData.unusedAppsSheet())
                        },
                        onReviewOtherAppDataClick = {
                            viewModel.showReviewSheet(MockFileData.otherAppDataSheet())
                        },
                        onThumbClick = { item ->
                            viewModel.showReviewSheet(
                                MockFileData.filesListSheet(
                                    title = item.name,
                                    totalSize = item.sizeLabel,
                                    items = listOf(item),
                                ),
                            )
                        },
                    )
                }

                AppScreen.Settings -> SettingsScreen(
                    settings = state.settings,
                    onBack = { viewModel.navigateBack() },
                    onPlainRowClick = { title, body ->
                        viewModel.showInfoSheet(title, body)
                    },
                    onEditHomeClick = {
                        viewModel.setEditHomeSheetVisible(true)
                    },
                    onShowHiddenChange = { viewModel.setShowHiddenSystemFiles(it) },
                    onShowCloudChange = { viewModel.setShowCloudFilesInCategories(it) },
                    onInAppViewerChange = { viewModel.setUseInAppViewer(it) },
                    onSelectPdfTextChange = { viewModel.setSelectTextFromPdfImages(it) },
                    onThemeModeChange = { viewModel.setThemeMode(it) },
                )
            }
        }

        // Snackbar positioned cleanly above floating search bar on Home
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = if (state.currentScreen == AppScreen.Home) 80.dp else 16.dp,
                ),
        ) { data ->
            Snackbar(
                snackbarData = data,
                containerColor = tokens.menuSurface,
                contentColor = tokens.menuText,
                shape = RoundedCornerShape(14.dp),
            )
        }
    }

    // Active sheets & dialogs
    state.activeSheet?.let { payload ->
        ReviewFilesBottomSheet(
            payload = payload,
            onDismiss = { viewModel.dismissReviewSheet() },
        )
    }

    if (state.editHomeSheetVisible) {
        EditHomeBottomSheet(
            showRecentFiles = state.settings.showRecentFiles,
            onToggleRecentFiles = { checked ->
                if (checked != state.settings.showRecentFiles) {
                    viewModel.toggleRecentFilesVisibility()
                }
            },
            onDismiss = { viewModel.setEditHomeSheetVisible(false) },
        )
    }

    val infoTitle = state.infoSheetTitle
    val infoBody = state.infoSheetBody
    if (infoTitle != null && infoBody != null) {
        SettingsInfoDialog(
            title = infoTitle,
            body = infoBody,
            onDismiss = { viewModel.dismissInfoSheet() },
        )
    }
}
