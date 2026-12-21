package com.example.data

import androidx.lifecycle.ViewModel
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

sealed interface AppScreen {
    data object Home : AppScreen
    data object ManageStorage : AppScreen
    data class CategoryDetail(val category: FileCategoryId) : AppScreen
    data object Settings : AppScreen
}

data class MyFilesSettingsState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val showRecentFiles: Boolean = true,
    val showHiddenSystemFiles: Boolean = false,
    val showCloudFilesInCategories: Boolean = true,
    val useInAppViewer: Boolean = true,
    val selectTextFromPdfImages: Boolean = false,
    val customizationServiceOn: Boolean = true,
)

data class MyFilesUiState(
    val backStack: List<AppScreen> = listOf(AppScreen.Home),
    val settings: MyFilesSettingsState = MyFilesSettingsState(),
    val searchQuery: String = "",
    val overflowMenuExpanded: Boolean = false,
    val activeSheet: ReviewSheetPayload? = null,
    val infoSheetTitle: String? = null,
    val infoSheetBody: String? = null,
    val editHomeSheetVisible: Boolean = false,
) {
    val currentScreen: AppScreen
        get() = backStack.lastOrNull() ?: AppScreen.Home

    val filteredSearchResults: List<FileItem>
        get() {
            val q = searchQuery.trim()
            if (q.isEmpty()) return emptyList()
            return MockFileData.allSearchableFiles.filter {
                it.name.contains(q, ignoreCase = true) ||
                    it.folderPath.contains(q, ignoreCase = true) ||
                    it.category.title.contains(q, ignoreCase = true)
            }
        }
}

class MyFilesViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MyFilesUiState())
    val uiState: StateFlow<MyFilesUiState> = _uiState.asStateFlow()

    fun navigateTo(screen: AppScreen) {
        _uiState.update { state ->
            if (state.currentScreen == screen) state
            else state.copy(
                backStack = state.backStack + screen,
                overflowMenuExpanded = false,
            )
        }
    }

    fun navigateBack(): Boolean {
        val current = _uiState.value
        if (current.backStack.size <= 1) return false
        _uiState.update { state ->
            state.copy(
                backStack = state.backStack.dropLast(1),
                overflowMenuExpanded = false,
            )
        }
        return true
    }

    fun setOverflowMenuExpanded(expanded: Boolean) {
        _uiState.update { it.copy(overflowMenuExpanded = expanded) }
    }

    fun toggleRecentFilesVisibility() {
        _uiState.update { state ->
            state.copy(
                settings = state.settings.copy(showRecentFiles = !state.settings.showRecentFiles),
                overflowMenuExpanded = false,
            )
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        _uiState.update { state ->
            state.copy(settings = state.settings.copy(themeMode = mode))
        }
    }

    fun setShowHiddenSystemFiles(enabled: Boolean) {
        _uiState.update { state ->
            state.copy(settings = state.settings.copy(showHiddenSystemFiles = enabled))
        }
    }

    fun setShowCloudFilesInCategories(enabled: Boolean) {
        _uiState.update { state ->
            state.copy(settings = state.settings.copy(showCloudFilesInCategories = enabled))
        }
    }

    fun setUseInAppViewer(enabled: Boolean) {
        _uiState.update { state ->
            state.copy(settings = state.settings.copy(useInAppViewer = enabled))
        }
    }

    fun setSelectTextFromPdfImages(enabled: Boolean) {
        _uiState.update { state ->
            state.copy(settings = state.settings.copy(selectTextFromPdfImages = enabled))
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun showReviewSheet(payload: ReviewSheetPayload) {
        _uiState.update { it.copy(activeSheet = payload) }
    }

    fun dismissReviewSheet() {
        _uiState.update { it.copy(activeSheet = null) }
    }

    fun showInfoSheet(title: String, body: String) {
        _uiState.update { it.copy(infoSheetTitle = title, infoSheetBody = body) }
    }

    fun dismissInfoSheet() {
        _uiState.update { it.copy(infoSheetTitle = null, infoSheetBody = null) }
    }

    fun setEditHomeSheetVisible(visible: Boolean) {
        _uiState.update { it.copy(editHomeSheetVisible = visible) }
    }
}
