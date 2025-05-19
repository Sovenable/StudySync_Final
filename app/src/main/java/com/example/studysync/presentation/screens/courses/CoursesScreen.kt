package com.example.studysync.presentation.screens.courses

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoursesScreen() {
    // Dummy data for now
    // Dummy data untuk courses
    val courses = remember {
        listOf(
            CourseItem(
                name = "Pemrograman Mobile",
                progressPercentage = 75,
                totalSessions = 16,
                completedSessions = 5,
                completedTasks = 8,
                totalHours = 8.5f,
                color = Color(0xFF4285F4)
            ),
            CourseItem(
                name = "Basis Data",
                progressPercentage = 45,
                totalSessions = 14,
                completedSessions = 3,
                completedTasks = 6,
                totalHours = 6.2f,
                color = Color(0xFF9C27B0)
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Text(
            text = "Mata Kuliah",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = "Kelola semua mata kuliahmu disini",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Add Course Button
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Tambah Mata Kuliah")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Course List
        LazyColumn {
            items(courses) { course ->
                CourseCard(course)
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
fun CourseCard(course: CourseItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Course name with color indicator
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(course.color)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = course.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Progress indicator
            LinearProgressIndicator(
                progress = course.progressPercentage / 100f,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .height(8.dp),
                color = course.color,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            Text(
                text = "${course.progressPercentage}% selesai (${course.completedSessions}/${course.totalSessions} pertemuan)",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CourseStatItem("${course.totalSessions}", "Pertemuan")
                CourseStatItem("${course.completedTasks}", "Tugas")
                CourseStatItem("${course.totalHours}h", "Total Waktu")
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = { /* TODO */ }) {
                    Text("Edit")
                }

                TextButton(onClick = { /* TODO */ }) {
                    Text("Lihat Detail")
                }
            }
        }
    }
}

@Composable
fun CourseStatItem(value: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// Definisi data class yang sesuai
data class CourseItem(
    val name: String,
    val progressPercentage: Int,
    val totalSessions: Int,
    val completedSessions: Int,
    val completedTasks: Int,
    val totalHours: Float,
    val color: Color
)