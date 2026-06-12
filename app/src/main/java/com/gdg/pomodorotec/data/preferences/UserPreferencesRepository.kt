package com.gdg.pomodorotec.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_preferences")

data class UserPreferences(
    val focusMinutes: Int = 25,
    val breakMinutes: Int = 5,
    val testModeEnabled: Boolean = false,
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false
)

class UserPreferencesRepository(
    context: Context
) {
    private val dataStore = context.applicationContext.dataStore

    val preferences: Flow<UserPreferences> = dataStore.data.map { prefs ->
        UserPreferences(
            focusMinutes = prefs[FOCUS_MINUTES] ?: 25,
            breakMinutes = prefs[BREAK_MINUTES] ?: 5,
            testModeEnabled = prefs[TEST_MODE_ENABLED] ?: false,
            soundEnabled = prefs[SOUND_ENABLED] ?: true,
            vibrationEnabled = prefs[VIBRATION_ENABLED] ?: true,
            darkModeEnabled = prefs[DARK_MODE_ENABLED] ?: false
        )
    }

    suspend fun setFocusMinutes(value: Int) {
        dataStore.edit { it[FOCUS_MINUTES] = value.coerceIn(1, 120) }
    }

    suspend fun setBreakMinutes(value: Int) {
        dataStore.edit { it[BREAK_MINUTES] = value.coerceIn(1, 60) }
    }

    suspend fun setTestModeEnabled(enabled: Boolean) {
        dataStore.edit { it[TEST_MODE_ENABLED] = enabled }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        dataStore.edit { it[SOUND_ENABLED] = enabled }
    }

    suspend fun setVibrationEnabled(enabled: Boolean) {
        dataStore.edit { it[VIBRATION_ENABLED] = enabled }
    }

    suspend fun setDarkModeEnabled(enabled: Boolean) {
        dataStore.edit { it[DARK_MODE_ENABLED] = enabled }
    }

    private companion object {
        val FOCUS_MINUTES = intPreferencesKey("focus_minutes")
        val BREAK_MINUTES = intPreferencesKey("break_minutes")
        val TEST_MODE_ENABLED = booleanPreferencesKey("test_mode_enabled")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val DARK_MODE_ENABLED = booleanPreferencesKey("dark_mode_enabled")
    }
}
