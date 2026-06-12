package com.gdg.pomodorotec.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gdg.pomodorotec.data.preferences.UserPreferences
import com.gdg.pomodorotec.data.preferences.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {
    val preferences: StateFlow<UserPreferences> = preferencesRepository.preferences.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserPreferences()
    )

    fun setFocusMinutes(value: Int) {
        viewModelScope.launch { preferencesRepository.setFocusMinutes(value) }
    }

    fun setBreakMinutes(value: Int) {
        viewModelScope.launch { preferencesRepository.setBreakMinutes(value) }
    }

    fun setTestModeEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setTestModeEnabled(enabled) }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setSoundEnabled(enabled) }
    }

    fun setVibrationEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setVibrationEnabled(enabled) }
    }

    fun setDarkModeEnabled(enabled: Boolean) {
        viewModelScope.launch { preferencesRepository.setDarkModeEnabled(enabled) }
    }

    class Factory(
        private val preferencesRepository: UserPreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SettingsViewModel(preferencesRepository) as T
        }
    }
}
