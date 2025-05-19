package com.example.studysync.presentation.screens.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studysync.domain.model.TimerState
import com.example.studysync.domain.model.TimerType
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TimerViewModel : ViewModel() {
    private val _timerState = MutableStateFlow(TimerState())
    val timerState: StateFlow<TimerState> = _timerState.asStateFlow()

    private val _selectedTheme = MutableStateFlow("Forest")
    val selectedTheme: StateFlow<String> = _selectedTheme.asStateFlow()

    private val _shouldNavigateToGames = MutableStateFlow(false)
    val shouldNavigateToGames: StateFlow<Boolean> = _shouldNavigateToGames.asStateFlow()

    // Flag baru buat navigate balik ke Home/Focus screen
    private val _shouldNavigateToHome = MutableStateFlow(false)
    val shouldNavigateToHome: StateFlow<Boolean> = _shouldNavigateToHome.asStateFlow()

    private var timerJob: Job? = null

    fun startTimer() {
        if (_timerState.value.isRunning) return

        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            _timerState.value = _timerState.value.copy(
                isRunning = true,
                isPaused = false
            )

            while (_timerState.value.currentTimeInSeconds > 0 && _timerState.value.isRunning) {
                delay(1000)
                _timerState.value = _timerState.value.copy(
                    currentTimeInSeconds = _timerState.value.currentTimeInSeconds - 1
                )
            }

            if (_timerState.value.currentTimeInSeconds <= 0) {
                when (_timerState.value.timerType) {
                    TimerType.FOCUS -> {
                        // Focus timer habis, navigate ke games
                        _shouldNavigateToGames.value = true

                        // Ganti ke break timer
                        _timerState.value = _timerState.value.copy(
                            timerType = TimerType.BREAK,
                            isRunning = false,
                            isPaused = false,
                            currentTimeInSeconds = _timerState.value.breakTimeInMinutes * 60
                        )

                        // PENTING: Auto-start break timer!
                        delay(500) // Delay kecil buat pastiin UI udah update
                        startBreakTimer()
                    }
                    TimerType.BREAK -> {
                        // Break timer habis, ganti ke focus timer
                        _timerState.value = _timerState.value.copy(
                            timerType = TimerType.FOCUS,
                            isRunning = false,
                            isPaused = false,
                            currentTimeInSeconds = _timerState.value.focusTimeInMinutes * 60
                        )

                        // Set flag buat balik ke Home/Focus screen
                        _shouldNavigateToHome.value = true
                    }
                }
            }
        }
    }

    // Function baru khusus untuk start break timer
    private fun startBreakTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            _timerState.value = _timerState.value.copy(
                isRunning = true,
                isPaused = false
            )

            while (_timerState.value.currentTimeInSeconds > 0 && _timerState.value.isRunning) {
                delay(1000)
                _timerState.value = _timerState.value.copy(
                    currentTimeInSeconds = _timerState.value.currentTimeInSeconds - 1
                )
            }

            if (_timerState.value.currentTimeInSeconds <= 0) {
                // Break timer habis, ganti ke focus timer
                _timerState.value = _timerState.value.copy(
                    timerType = TimerType.FOCUS,
                    isRunning = false,
                    isPaused = false,
                    currentTimeInSeconds = _timerState.value.focusTimeInMinutes * 60
                )

                // Set flag buat balik ke Home/Focus screen
                _shouldNavigateToHome.value = true
            }
        }
    }

    fun pauseTimer() {
        timerJob?.cancel()
        _timerState.value = _timerState.value.copy(
            isRunning = false,
            isPaused = true
        )
    }

    fun resetTimer() {
        timerJob?.cancel()
        _timerState.value = _timerState.value.copy(
            isRunning = false,
            isPaused = false,
            currentTimeInSeconds = when (_timerState.value.timerType) {
                TimerType.FOCUS -> _timerState.value.focusTimeInMinutes * 60
                TimerType.BREAK -> _timerState.value.breakTimeInMinutes * 60
            }
        )
    }

    fun updateFocusTime(minutes: Int) {
        if (_timerState.value.isRunning) return

        _timerState.value = _timerState.value.copy(
            focusTimeInMinutes = minutes,
            currentTimeInSeconds = if (_timerState.value.timerType == TimerType.FOCUS)
                minutes * 60 else _timerState.value.currentTimeInSeconds
        )
    }

    fun updateBreakTime(minutes: Int) {
        if (_timerState.value.isRunning) return

        _timerState.value = _timerState.value.copy(
            breakTimeInMinutes = minutes,
            currentTimeInSeconds = if (_timerState.value.timerType == TimerType.BREAK)
                minutes * 60 else _timerState.value.currentTimeInSeconds
        )
    }

    fun updateTheme(theme: String) {
        _selectedTheme.value = theme
    }

    fun resetNavigationFlag() {
        _shouldNavigateToGames.value = false
    }

    // Reset flag untuk navigasi ke home screen
    fun resetHomeNavigationFlag() {
        _shouldNavigateToHome.value = false
    }
}