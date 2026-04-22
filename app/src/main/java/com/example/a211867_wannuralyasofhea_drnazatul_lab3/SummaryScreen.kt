package com.example.a211867_wannuralyasofhea_drnazatul_lab3.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a211867_wannuralyasofhea_drnazatul_lab3.viewmodel.UserViewModel

@Composable
fun SummaryScreen(
    viewModel: UserViewModel,
    onNavigateHome: () -> Unit
) {
    val profile = viewModel.userProfile

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text("✅", fontSize = 48.sp)

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "All Saved!",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Here's your daily snapshot",
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Profile Summary Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(20.dp)
        ) {
            Column {
                Text(
                    "👤 Profile",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                SummaryRow("Name", profile.name.ifEmpty { "—" },
                    MaterialTheme.colorScheme.onPrimaryContainer)
                SummaryRow("Age", if (profile.age > 0) "${profile.age}" else "—",
                    MaterialTheme.colorScheme.onPrimaryContainer)
                SummaryRow("Daily Goal", profile.dailyGoal.ifEmpty { "—" },
                    MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Mood Summary Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .padding(20.dp)
        ) {
            Column {
                Text(
                    "💭 Today's Check-in",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                SummaryRow("Mood", profile.moodToday.ifEmpty { "—" },
                    MaterialTheme.colorScheme.onSecondaryContainer)
                SummaryRow("Grateful for", profile.gratitudeNote.ifEmpty { "—" },
                    MaterialTheme.colorScheme.onSecondaryContainer)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onNavigateHome,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("← Back to Home")
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun SummaryRow(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("$label:", color = color, fontWeight = FontWeight.Medium)
        Text(value, color = color)
    }
}