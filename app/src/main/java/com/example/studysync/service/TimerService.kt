package com.example.studysync.service

import android.app.*
import android.content.Intent
import android.os.Binder
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.studysync.MainActivity
import com.example.studysync.R
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TimerService : Service() {
    private val serviceScope = CoroutineScope(Dispatchers.Default)
    private var timerJob: Job? = null

    private val _timeLeftInSeconds = MutableStateFlow(0)
    val timeLeftInSeconds: StateFlow<Int> = _timeLeftInSeconds.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    private val binder = LocalBinder()

    override fun onBind(intent: Intent): IBinder {
        return binder
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            "START" -> {
                val duration = intent.getIntExtra("DURATION", 0)
                startTimer(duration)
            }
            "STOP" -> stopTimer()
        }
        return START_STICKY
    }

    private fun startTimer(durationSeconds: Int) {
        _timeLeftInSeconds.value = durationSeconds
        _isRunning.value = true

        // Create a basic notification
        val notification = createNotification()
        startForeground(1, notification)

        timerJob?.cancel()
        timerJob = serviceScope.launch {
            while (_timeLeftInSeconds.value > 0 && _isRunning.value) {
                delay(1000)
                _timeLeftInSeconds.value -= 1
                // Update notification if needed
            }

            if (_timeLeftInSeconds.value <= 0) {
                // Timer completed
                _isRunning.value = false
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
            }
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        _isRunning.value = false
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    private fun createNotification(): Notification {
        // Create notification channel for Android O+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "timer_channel",
                "Timer Channel",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        // Create a basic notification - USE SYSTEM ICON JANGAN BIKIN SENDIRI DULU
        return NotificationCompat.Builder(this, "timer_channel")
            .setContentTitle("Timer Running")
            .setContentText("Time remaining: ${_timeLeftInSeconds.value} seconds")
            .setSmallIcon(android.R.drawable.ic_dialog_info) // Pake icon system dulu
            .setOngoing(true)
            .build()
    }

    override fun onDestroy() {
        super.onDestroy()
        timerJob?.cancel()
        serviceScope.cancel()
    }

    inner class LocalBinder : Binder() {
        fun getService(): TimerService = this@TimerService
    }
}