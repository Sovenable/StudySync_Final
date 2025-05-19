package com.example.studysync.domain.model

data class TimerState(
    val isRunning: Boolean = false,
    val isPaused: Boolean = false,
    val focusTimeInMinutes: Int = 25,
    val breakTimeInMinutes: Int = 5,
    val currentTimeInSeconds: Int = 25 * 60,
    val timerType: TimerType = TimerType.FOCUS
)

enum class TimerType {
    FOCUS,
    BREAK
}
data class ThemeOption(
    val name: String,
    val iconRes: Int? = null
)