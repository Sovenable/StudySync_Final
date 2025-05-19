package com.example.studysync

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studysync.presentation.components.BottomNavBar
import com.example.studysync.presentation.screens.courses.CoursesScreen
import com.example.studysync.presentation.screens.games.GamesScreen
import com.example.studysync.presentation.screens.games.MemoryCardScreen
import com.example.studysync.presentation.screens.games.TypeRaceScreen
import com.example.studysync.presentation.screens.games.WordShuffleScreen
import com.example.studysync.presentation.screens.profile.ProfileScreen
import com.example.studysync.presentation.screens.statistics.StatisticsScreen
import com.example.studysync.presentation.screens.timer.TimerScreen
import com.example.studysync.presentation.screens.timer.TimerViewModel
import com.example.studysync.ui.theme.StudySyncTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudySyncTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val timerViewModel: TimerViewModel = viewModel()
    Scaffold(
        bottomBar = { BottomNavBar(navController = navController) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("courses") { CoursesScreen() }
                composable(route = "statistics") { StatisticsScreen(navController) }
                composable("profile") { ProfileScreen() }
                composable("word_shuffle") { WordShuffleScreen() }
                composable("memory_card") { MemoryCardScreen() }
                composable("type_race") { TypeRaceScreen() }
                composable("home") { TimerScreen(navController, timerViewModel) }
                composable("games") { GamesScreen(navController, timerViewModel) }

            }
        }
    }

}