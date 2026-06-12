package com.gdg.pomodorotec.ui.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.gdg.pomodorotec.data.preferences.UserPreferences
import com.gdg.pomodorotec.data.preferences.UserPreferencesRepository
import com.gdg.pomodorotec.data.repository.SessionRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TimerMode(val label: String) {
    Focus("Concentración"),
    Break("Descanso")
}

data class TimerUiState(
    val remainingSeconds: Int = 25 * 60,
    val totalSeconds: Int = 25 * 60,
    val mode: TimerMode = TimerMode.Focus,
    val isRunning: Boolean = false,
    val completedToday: Int = 0,
    val testModeEnabled: Boolean = false
) {
    val formattedTime: String
        get() = "%02d:%02d".format(remainingSeconds / 60, remainingSeconds % 60)

    val progress: Float
        get() = if (totalSeconds == 0) 0f else 1f - (remainingSeconds.toFloat() / totalSeconds)
}

class TimerViewModel(
    private val sessionRepository: SessionRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TimerUiState())
    val uiState: StateFlow<TimerUiState> = _uiState.asStateFlow()

    private var preferences = UserPreferences()
    private var timerJob: Job? = null
    private var sessionStartMillis: Long? = null

    init {
        observePreferences()
        observeCompletedToday()
    }

    fun startTimer() {
        if (_uiState.value.isRunning) return
        if (sessionStartMillis == null && _uiState.value.mode == TimerMode.Focus) {
            sessionStartMillis = System.currentTimeMillis()
        }
        _uiState.update { it.copy(isRunning = true) }
        timerJob = viewModelScope.launch {
            while (_uiState.value.remainingSeconds > 0 && _uiState.value.isRunning) {
                delay(1_000)
                _uiState.update { state ->
                    state.copy(remainingSeconds = (state.remainingSeconds - 1).coerceAtLeast(0))
                }
            }
            if (_uiState.value.remainingSeconds == 0 && _uiState.value.isRunning) {
                completeCurrentMode()
            }
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        _uiState.update { it.copy(isRunning = false) }
    }

    fun resetTimer() {
        timerJob?.cancel()
        sessionStartMillis = null
        val totalSeconds = durationFor(_uiState.value.mode)
        _uiState.update {
            it.copy(
                remainingSeconds = totalSeconds,
                totalSeconds = totalSeconds,
                isRunning = false
            )
        }
    }

    fun skipBreak() {
        if (_uiState.value.mode != TimerMode.Break) return
        timerJob?.cancel()
        sessionStartMillis = null
        val totalSeconds = durationFor(TimerMode.Focus)
        _uiState.update {
            it.copy(
                mode = TimerMode.Focus,
                remainingSeconds = totalSeconds,
                totalSeconds = totalSeconds,
                isRunning = false
            )
        }
    }

    private fun observePreferences() {
        viewModelScope.launch {
            preferencesRepository.preferences.collect { newPreferences ->
                val wasIdleAtStart = !_uiState.value.isRunning &&
                    _uiState.value.remainingSeconds == _uiState.value.totalSeconds
                preferences = newPreferences
                if (wasIdleAtStart) {
                    val totalSeconds = durationFor(_uiState.value.mode)
                    _uiState.update {
                        it.copy(
                            remainingSeconds = totalSeconds,
                            totalSeconds = totalSeconds,
                            testModeEnabled = newPreferences.testModeEnabled
                        )
                    }
                } else {
                    _uiState.update { it.copy(testModeEnabled = newPreferences.testModeEnabled) }
                }
            }
        }
    }

    private fun observeCompletedToday() {
        viewModelScope.launch {
            sessionRepository.completedFocusSessionsToday().collect { count ->
                _uiState.update { it.copy(completedToday = count) }
            }
        }
    }

    private suspend fun completeCurrentMode() {
        timerJob?.cancel()
        val completedMode = _uiState.value.mode
        if (completedMode == TimerMode.Focus) {
            sessionRepository.addFocusSession(
                startTimeMillis = sessionStartMillis ?: System.currentTimeMillis(),
                durationSeconds = durationFor(TimerMode.Focus)
            )
            switchTo(TimerMode.Break)
        } else {
            switchTo(TimerMode.Focus)
        }
    }

    private fun switchTo(mode: TimerMode) {
        sessionStartMillis = null
        val totalSeconds = durationFor(mode)
        _uiState.update {
            it.copy(
                mode = mode,
                remainingSeconds = totalSeconds,
                totalSeconds = totalSeconds,
                isRunning = false
            )
        }
    }

    private fun durationFor(mode: TimerMode): Int {
        if (preferences.testModeEnabled) return 10
        return when (mode) {
            TimerMode.Focus -> preferences.focusMinutes * 60
            TimerMode.Break -> preferences.breakMinutes * 60
        }
    }

    class Factory(
        private val sessionRepository: SessionRepository,
        private val preferencesRepository: UserPreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TimerViewModel(sessionRepository, preferencesRepository) as T
        }
    }
}
