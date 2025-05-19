package com.example.studysync.presentation.screens.timer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studysync.domain.model.TimerType
import androidx.compose.foundation.clickable
import androidx.navigation.NavController
@Composable
fun TimerScreen(
    navController: NavController,
    viewModel: TimerViewModel = viewModel()
) {
    val timerState by viewModel.timerState.collectAsStateWithLifecycle()
    val selectedTheme by viewModel.selectedTheme.collectAsStateWithLifecycle()
    // Di TimerScreen, di dalam fungsi utama
    val shouldNavigateToGames by viewModel.shouldNavigateToGames.collectAsStateWithLifecycle()

    LaunchedEffect(shouldNavigateToGames) {
        if (shouldNavigateToGames) {
            navController.navigate("games")
            viewModel.resetNavigationFlag()
        }
    }
    val themeColor = when (selectedTheme) {
        "Forest" -> Color(0xFF81B29A)
        "Beach" -> Color(0xFF4285F4)
        "Cafe" -> Color(0xFFD4A373)
        else -> MaterialTheme.colorScheme.primary
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        Text(
            text = "Focus Time",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Timer circle dengan warna tema
        Box(
            modifier = Modifier
                .size(250.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            // Background circle
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            )

            // Progress circle
            val progress = timerState.currentTimeInSeconds.toFloat() /
                    (if (timerState.timerType == TimerType.FOCUS)
                        timerState.focusTimeInMinutes * 60f
                    else
                        timerState.breakTimeInMinutes * 60f)

            CircularProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(4.dp),
                strokeWidth = 12.dp,
                color = themeColor
            )

            // Timer text
            Text(
                text = formatTime(timerState.currentTimeInSeconds),
                fontSize = 56.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Timer control buttons
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(
                onClick = {
                    if (timerState.isPaused || !timerState.isRunning) {
                        viewModel.startTimer()
                    } else {
                        viewModel.pauseTimer()
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = themeColor
                )
            ) {
                Text(
                    if (timerState.isRunning && !timerState.isPaused) "Pause" else "Start",
                    fontSize = 16.sp
                )
            }

            Button(
                onClick = { viewModel.resetTimer() },
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text("Reset", fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Muncul settings kalau timer lagi tidak berjalan
        if (!timerState.isRunning) {
            // Focus time slider
            Text(
                text = "Focus time: ${timerState.focusTimeInMinutes} minutes",
                modifier = Modifier.align(Alignment.Start),
                fontSize = 16.sp
            )

            Slider(
                value = timerState.focusTimeInMinutes.toFloat(),
                onValueChange = { viewModel.updateFocusTime(it.toInt()) },
                valueRange = 1f..60f,
                steps = 59,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Break time slider
            Text(
                text = "Break time: ${timerState.breakTimeInMinutes} minutes",
                modifier = Modifier.align(Alignment.Start),
                fontSize = 16.sp
            )

            Slider(
                value = timerState.breakTimeInMinutes.toFloat(),
                onValueChange = { viewModel.updateBreakTime(it.toInt()) },
                valueRange = 1f..30f,
                steps = 29,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Ambient Theme
            Text(
                text = "Ambient Theme",
                modifier = Modifier.align(Alignment.Start),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Theme selection
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ThemeOption(
                    "F",
                    "Forest",
                    selectedTheme == "Forest",
                    Color(0xFF81B29A),
                    onClick = { viewModel.updateTheme("Forest") }
                )

                ThemeOption(
                    "B",
                    "Beach",
                    selectedTheme == "Beach",
                    Color(0xFF4285F4),
                    onClick = { viewModel.updateTheme("Beach") }
                )

                ThemeOption(
                    "C",
                    "Cafe",
                    selectedTheme == "Cafe",
                    Color(0xFFD4A373),
                    onClick = { viewModel.updateTheme("Cafe") }
                )
            }
        }
    }
}

@Composable
fun ThemeOption(
    letter: String,
    name: String,
    isSelected: Boolean,
    color: Color,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(8.dp)
    ) {
        // Circle dengan letter di dalamnya
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(if (isSelected) color else Color.LightGray.copy(alpha = 0.3f))
                .padding(4.dp)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = letter,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = name,
            fontSize = 12.sp,
            color = if (isSelected) color else Color.Gray
        )
    }
}

fun formatTime(seconds: Int): String {
    val minutes = seconds / 60
    val remainingSeconds = seconds % 60
    return "%02d:%02d".format(minutes, remainingSeconds)
}

