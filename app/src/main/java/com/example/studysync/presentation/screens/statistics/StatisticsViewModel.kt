package com.example.studysync.presentation.screens.statistics

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class StatisticsViewModel : ViewModel() {
    // Data streak
    private val _streakDays = MutableStateFlow(5)
    val streakDays: StateFlow<Int> = _streakDays.asStateFlow()

    // Data studi
    private val _totalHours = MutableStateFlow(18.5f)
    val totalHours: StateFlow<Float> = _totalHours.asStateFlow()

    private val _sessions = MutableStateFlow(12)
    val sessions: StateFlow<Int> = _sessions.asStateFlow()

    private val _averageMinutes = MutableStateFlow(92)
    val averageMinutes: StateFlow<Int> = _averageMinutes.asStateFlow()

    // Data untuk chart mingguan (jam belajar per hari)
    private val _weeklyData = MutableStateFlow(listOf(1.5f, 3.2f, 4.7f, 2.0f, 3.8f, 2.5f, 0.8f))
    val weeklyData: StateFlow<List<Float>> = _weeklyData.asStateFlow()
}