
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CommunityGardenScreen(
    focusViewModel: FocusViewModel
) {

    var userName by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    var achievements by remember {
        mutableStateOf<List<StudyAchievement>>(emptyList())
    }

    var statusMessage by remember {
        mutableStateOf("")
    }

    // Automatically retrieve completed Pomodoro study time
    val completedMinutes =
        focusViewModel.totalStudyTimeSeconds / 60

    // Load community achievements from Firebase
    LaunchedEffect(Unit) {
        AchievementRepository().getAchievements { result ->
            achievements = result
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "🌸 Community Garden",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Grow together, one study session at a time!",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Automatically calculated study time
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "🌷 Your Completed Study Time",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "$completedMinutes minutes",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Based on your completed Pomodoro sessions",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        OutlinedTextField(
            value = userName,
            onValueChange = { userName = it },
            label = { Text("Your Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            label = { Text("Share your achievement") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {

                if (userName.isNotBlank() &&
                    message.isNotBlank() &&
                    completedMinutes > 0
                ) {

                    val achievement = StudyAchievement(
                        userName = userName,
                        message = message,
                        studyMinutes = completedMinutes
                    )

                    AchievementRepository().addAchievement(achievement) {
                            success ->

                        if (success) {

                            userName = ""
                            message = ""

                            statusMessage =
                                "Achievement shared successfully! 🌷"

                            AchievementRepository().getAchievements { result ->
                                achievements = result
                            }

                        } else {
                            statusMessage =
                                "Failed to share achievement. Please try again."
                        }
                    }

                } else {
                    statusMessage =
                        "Complete a study session and fill in your details first!"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🌷 Share Achievement")
        }

        if (statusMessage.isNotBlank()) {
            Text(
                text = statusMessage,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Text(
            text = "🌼 Community Achievements",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary
        )

        if (achievements.isEmpty()) {

            Text("No achievements shared yet. Be the first!")

        } else {

            achievements.forEach { achievement ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = achievement.userName,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(text = achievement.message)

                        Text(
                            text = "🌷 ${achievement.studyMinutes} study minutes",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
