package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.maqadiDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "maqadi_preferences"
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val SHARE_GROUPED_BY_CATEGORY = booleanPreferencesKey("share_grouped_by_category")
    }

    val shareGroupedByCategory: Flow<Boolean> = context.maqadiDataStore.data.map { prefs ->
        prefs[Keys.SHARE_GROUPED_BY_CATEGORY] ?: true
    }

    suspend fun setShareGroupedByCategory(grouped: Boolean) {
        context.maqadiDataStore.edit { prefs ->
            prefs[Keys.SHARE_GROUPED_BY_CATEGORY] = grouped
        }
    }
}
