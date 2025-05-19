package com.example.studysync.presentation.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(
        route = "home",
        title = "Home",
        icon = Icons.Default.Home
    )

    object Courses : BottomNavItem(
        route = "courses",
        title = "Kuliah",
        icon = Icons.Default.Book
    )

    object Statistics : BottomNavItem(
        route = "statistics",
        title = "Statistik",
        icon = Icons.Default.BarChart
    )

    object Profile : BottomNavItem(
        route = "profile",
        title = "Profil",
        icon = Icons.Default.Person
    )
}