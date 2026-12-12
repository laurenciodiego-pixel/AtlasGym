package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "atlas_gym_prefs")

data class UserPreferences(
    val favoriteExerciseIds: Set<String> = emptySet(),
    val timerSoundEnabled: Boolean = true,
    val timerVibrationEnabled: Boolean = true,
    val darkThemeEnabled: Boolean = true
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val FAVORITES = stringSetPreferencesKey("favorite_exercises")
        val SOUND_ENABLED = booleanPreferencesKey("timer_sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("timer_vibration_enabled")
        val DARK_THEME = booleanPreferencesKey("dark_theme_enabled")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            favoriteExerciseIds = prefs[Keys.FAVORITES] ?: emptySet(),
            timerSoundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            timerVibrationEnabled = prefs[Keys.VIBRATION_ENABLED] ?: true,
            darkThemeEnabled = prefs[Keys.DARK_THEME] ?: true
        )
    }

    suspend fun toggleFavorite(exerciseId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITES] ?: emptySet()
            prefs[Keys.FAVORITES] = if (exerciseId in current) {
                current - exerciseId
            } else {
                current + exerciseId
            }
        }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SOUND_ENABLED] = enabled
        }
    }

    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.VIBRATION_ENABLED] = enabled
        }
    }

    suspend fun setDarkThemeEnabled(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.DARK_THEME] = enabled
        }
    }
}
