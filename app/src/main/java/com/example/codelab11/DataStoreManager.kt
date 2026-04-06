package com.example.codelab11

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Extension property that creates a single DataStore instance scoped to the app.
 * "recipe_prefs" is the file name stored in the app's internal storage.
 */
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "recipe_prefs")

/**
 * DataStoreManager wraps all read/write operations for persisting favorite recipe IDs.
 *
 * SAVE FLOW: When the user taps the favorite toggle →
 *   ViewModel calls toggleFavorite(id) → DataStoreManager.saveFavorites(updatedSet) →
 *   DataStore writes the set to disk under FAVORITE_IDS_KEY.
 *
 * LOAD FLOW: On app start →
 *   DataStoreManager.favoriteIdsFlow emits the saved Set<String> from DataStore →
 *   ViewModel collects it and converts to Set<Int> for the UI state.
 */
class DataStoreManager(private val context: Context) {

    companion object {
        // Key used to store the set of favorite recipe IDs as strings
        private val FAVORITE_IDS_KEY = stringSetPreferencesKey("favorite_ids")
    }

    /**
     * A Flow that emits the current set of favorite recipe IDs whenever DataStore changes.
     * The UI reactively updates because the ViewModel collects this Flow.
     */
    val favoriteIdsFlow: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        preferences[FAVORITE_IDS_KEY] ?: emptySet()
    }

    /**
     * Persists the given set of favorite IDs to DataStore.
     * Called from the ViewModel whenever a recipe is toggled.
     */
    suspend fun saveFavorites(ids: Set<String>) {
        context.dataStore.edit { preferences ->
            preferences[FAVORITE_IDS_KEY] = ids
        }
    }
}
