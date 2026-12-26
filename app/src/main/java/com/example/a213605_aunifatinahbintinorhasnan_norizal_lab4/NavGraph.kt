package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.horizontalScroll

@Composable
fun FocusBloomNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current

    val focusViewModel: FocusViewModel = viewModel(
        factory = FocusViewModelFactory(context)
    )
    val backStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry.value?.destination?.route

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp)
                    .padding(top = 8.dp, bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // HOME
                NavigationBox(
                    symbol = "⌂",
                    label = "Home",
                    selected = currentRoute == Screen.Home.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // SUMMARY
                NavigationBox(
                    symbol = "◷",
                    label = "Summary",
                    selected = currentRoute == Screen.Summary.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.Summary.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // PLANNER
                NavigationBox(
                    symbol = "▦",
                    label = "Planner",
                    selected = currentRoute == Screen.Planner.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.Planner.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // TASKS
                NavigationBox(
                    symbol = "✓",
                    label = "Tasks",
                    selected = currentRoute == Screen.Tasks.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.Tasks.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // COLLECTION
                NavigationBox(
                    symbol = "✿",
                    label = "Collection",
                    selected = currentRoute == Screen.Collection.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.Collection.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // COMMUNITY GARDEN
                NavigationBox(
                    symbol = "🌸",
                    label = "Garden",
                    selected = currentRoute == Screen.CommunityGarden.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.CommunityGarden.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // DAILY MOTIVATION
                NavigationBox(
                    symbol = "☀",
                    label = "Motivation",
                    selected = currentRoute == Screen.DailyMotivation.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.DailyMotivation.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                // ABOUT
                NavigationBox(
                    symbol = "ⓘ",
                    label = "About",
                    selected = currentRoute == Screen.About.route,
                    modifier = Modifier.width(76.dp)
                ) {
                    navController.navigate(Screen.About.route) {
                        popUpTo(Screen.Home.route) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {

            // HOME
            composable(route = Screen.Home.route) {
                FocusBloomScreen(
                    modifier = Modifier.fillMaxSize(),
                    focusViewModel = focusViewModel,
                    onNavigateToSummary = {
                        navController.navigate(Screen.Summary.route)
                    },
                    onNavigateToAbout = {
                        navController.navigate(Screen.About.route)
                    }
                )
            }

            // SESSION SUMMARY
            composable(route = Screen.Summary.route) {

                val completedSessions =
                    focusViewModel.completedSessions.value

                val totalSessions =
                    focusViewModel.totalCompletedSessions

                val totalSeconds =
                    focusViewModel.totalStudyTimeSeconds

                val totalHours = totalSeconds / 3600
                val totalMinutes = (totalSeconds % 3600) / 60

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Text(
                        text = "Session Summary",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )


                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        // Completed Sessions Card
                        Card(
                            modifier = Modifier.weight(1f),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = "$totalSessions",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.headlineMedium
                                )

                                Text(
                                    text = "Completed Sessions",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }

                        // Total Focus Time Card
                        Card(
                            modifier = Modifier.weight(1f),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = when {
                                        totalSeconds < 60 ->
                                            "${totalSeconds}s"

                                        totalHours > 0 ->
                                            "${totalHours}h ${totalMinutes}m"

                                        else ->
                                            "${totalMinutes}m"
                                    },
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.headlineMedium
                                )

                                Text(
                                    text = "Total Focus Time",
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }


                    Text(
                        text = "Completed Sessions",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (completedSessions.isEmpty()) {

                        Text(
                            text = "No completed sessions yet. Start focusing to grow your flower!",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                    } else {

                        completedSessions.reversed().forEach { session ->

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {

                                    Text(
                                        text = session.title,
                                        color = MaterialTheme.colorScheme.primary,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text(
                                        text = "Category: ${session.category}",
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Text(
                                        text = "Duration: %02d:%02d".format(
                                            session.durationSeconds / 60,
                                            session.durationSeconds % 60
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Text(
                                        text = "Location: ${session.locationName ?: "Location unavailable"}",
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Text(
                                        text = "Completed",
                                        color = androidx.compose.ui.graphics.Color(0xFF388E3C)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // HELP CENTRE / ABOUT
            composable(route = Screen.About.route) {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Text(
                        text = "About FocusBloom",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Help Centre",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )

                    Text(
                        text = "Need help using FocusBloom? Find answers to frequently asked questions below.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    val questions = listOf(
                        "1. What is FocusBloom?" to
                                "FocusBloom is a productivity application designed to help students stay focused and manage their study sessions.",

                        "2. How do I start a focus session?" to
                                "Go to the Home screen, select your study category, set your preferred duration, and tap the Start button.",

                        "3. Where can I view my completed sessions?" to
                                "Visit the Session Summary screen to view your completed sessions and total focus time.",

                        "4. Will my session be saved if I cancel the timer?" to
                                "No. Only successfully completed focus sessions are saved in your Session Summary.",

                        "5. Can I customise my study duration?" to
                                "Yes. You can set your preferred study duration before starting a focus session."
                    )

                    questions.forEach { question ->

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

                                Text(
                                    text = question.first,
                                    color = MaterialTheme.colorScheme.primary,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    text = question.second,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            // STUDY PLANNER
            composable(route = Screen.Planner.route) {

                StudyPlannerScreen(
                    focusViewModel = focusViewModel,
                    onNavigateToTasks = {
                        navController.navigate(Screen.Tasks.route) {
                            launchSingleTop = true
                        }
                    }
                )
            }

            // MY STUDY TASKS
            composable(route = Screen.Tasks.route) {

                MyStudyTasksScreen(
                    focusViewModel = focusViewModel,
                    onNavigateToPlanner = {
                        navController.navigate(Screen.Planner.route) {
                            launchSingleTop = true
                        }
                    },
                    onNavigateHome = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }

            // FLOWER COLLECTION
            composable(route = Screen.Collection.route) {
                FlowerCollectionScreen(
                    focusViewModel = focusViewModel
                )
            }

            // COMMUNITY GARDEN
            composable(route = Screen.CommunityGarden.route) {
                CommunityGardenScreen(
                    focusViewModel = focusViewModel
                )
            }

            // DAILY MOTIVATION
            composable(route = Screen.DailyMotivation.route) {
                val quoteViewModel: QuoteViewModel = viewModel()

                DailyMotivationScreen(
                    viewModel = quoteViewModel
                )
            }

        }
    }
}


// ==========================================
// BOTTOM NAVIGATION BOX
// Uses Material 3 theme colours.
// ==========================================

@Composable
private fun NavigationBox(
    symbol: String,
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (selected) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.background
            }
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (selected) 4.dp else 1.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 2.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            Text(
                text = symbol,
                style = MaterialTheme.typography.titleLarge,
                color = if (selected) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.secondary
                }
            )

            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}
