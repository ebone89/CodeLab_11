package com.example.codelab11

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * RecipeViewModel manages the UI state for the entire app.
 * It reads from DataStoreManager on init and writes back when favorites change.
 *
 * Architecture flow:
 *   UI (Composable) → ViewModel.toggleFavorite(id) → DataStoreManager.saveFavorites()
 *   DataStoreManager.favoriteIdsFlow → ViewModel._favoriteIds → UI recomposes
 */
class RecipeViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStoreManager = DataStoreManager(application)

    // Internal mutable state for the set of favorite recipe IDs
    private val _favoriteIds = MutableStateFlow<Set<Int>>(emptySet())

    /** Public read-only state observed by Compose screens */
    val favoriteIds: StateFlow<Set<Int>> = _favoriteIds.asStateFlow()

    // Whether the home screen is showing only favorites
    private val _showFavoritesOnly = MutableStateFlow(false)
    val showFavoritesOnly: StateFlow<Boolean> = _showFavoritesOnly.asStateFlow()

    init {
        // LOAD FLOW: Collect the persisted favorites from DataStore on app start
        viewModelScope.launch {
            dataStoreManager.favoriteIdsFlow.collect { stringSet ->
                _favoriteIds.value = stringSet.mapNotNull { it.toIntOrNull() }.toSet()
            }
        }
    }

    /**
     * Toggles a recipe's favorite status and persists the change.
     * If the recipe is already a favorite it is removed; otherwise it is added.
     */
    fun toggleFavorite(recipeId: Int) {
        val current = _favoriteIds.value.toMutableSet()
        if (current.contains(recipeId)) {
            current.remove(recipeId)
        } else {
            current.add(recipeId)
        }
        _favoriteIds.value = current

        // SAVE FLOW: Persist the updated set to DataStore
        viewModelScope.launch {
            dataStoreManager.saveFavorites(current.map { it.toString() }.toSet())
        }
    }

    /** Toggles the home screen filter between all recipes and favorites only */
    fun toggleShowFavoritesOnly() {
        _showFavoritesOnly.value = !_showFavoritesOnly.value
    }
}
