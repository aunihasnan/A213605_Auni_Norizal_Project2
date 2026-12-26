package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MyStudyTasksScreen(
    focusViewModel: FocusViewModel,
    onNavigateToPlanner: () -> Unit,
    onNavigateHome: () -> Unit
){
    val studyTasks = focusViewModel.studyTasks.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // PAGE TITLE
        Text(
            text = "My Study Tasks",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Keep track of your study goals!",
            color = MaterialTheme.colorScheme.tertiary
        )

        // EMPTY STATE
        if (studyTasks.isEmpty()) {

            Text(
                text = "No study tasks yet. Add your first task! 🌱",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        } else {

            // TASK LIST
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(studyTasks) { task ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                // TASK CHECKBOX
                                Checkbox(
                                    checked = task.isCompleted,
                                    onCheckedChange = {
                                        focusViewModel.toggleTaskCompletion(task.id)
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = MaterialTheme.colorScheme.tertiary,
                                        uncheckedColor = MaterialTheme.colorScheme.primary,
                                        checkmarkColor = MaterialTheme.colorScheme.onPrimary
                                    )
                                )

                                // TASK DETAILS
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Text(
                                        text = "Subject: ${task.subject}",
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    Text(
                                        text = "Priority: ${task.priority}",
                                        color = MaterialTheme.colorScheme.onSurface
                                    )

                                    Text(
                                        text = "Deadline: ${task.deadline}",
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }

                            // TASK STATUS
                            Text(
                                text = if (task.isCompleted) {
                                    "✓ Completed"
                                } else {
                                    "○ In Progress"
                                },
                                color = if (task.isCompleted) {
                                    androidx.compose.ui.graphics.Color(0xFF388E3C)
                                } else {
                                    MaterialTheme.colorScheme.primary
                                }
                            )

                            // DELETE TASK
                            TextButton(
                                onClick = {
                                    focusViewModel.deleteStudyTask(task.id)
                                }
                            ) {
                                Text(
                                    text = "Delete Task",
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }
                }
            }
        }

        // ADD NEW TASK BUTTON
        Button(
            onClick = onNavigateToPlanner,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("＋ Add New Task")
        }

        // RETURN HOME BUTTON
        Button(
            onClick = onNavigateHome,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Return Home")
        }
    }
}