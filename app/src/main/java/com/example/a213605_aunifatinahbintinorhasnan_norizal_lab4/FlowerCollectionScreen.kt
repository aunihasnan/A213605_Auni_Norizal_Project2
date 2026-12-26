package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private data class FlowerInfo(
    val name: String,
    val symbol: String,
    val requiredHours: Int,
    val description: String
)

@Composable
fun FlowerCollectionScreen(
    focusViewModel: FocusViewModel
) {
    var showSpringCollection by remember {
        mutableStateOf(false)
    }

    val collectedFlowers =
        focusViewModel.collectedFlowers.value

    val todayMinutes =
        focusViewModel.todayStudyMinutes

    val progress =
        focusViewModel.nextFlowerProgress

    val minutesRemaining =
        focusViewModel.minutesUntilNextFlower

    val flowers = listOf(
        FlowerInfo(
            name = "Sunflower",
            symbol = "🌻",
            requiredHours = 1,
            description = "A bright reward for your first hour."
        ),
        FlowerInfo(
            name = "Tulip",
            symbol = "🌷",
            requiredHours = 2,
            description = "Keep growing with another hour."
        ),
        FlowerInfo(
            name = "Cherry Blossom",
            symbol = "🌸",
            requiredHours = 3,
            description = "Three hours of dedication."
        ),
        FlowerInfo(
            name = "Lavender",
            symbol = "🪻",
            requiredHours = 4,
            description = "Four hours of focused learning."
        ),
        FlowerInfo(
            name = "Peony",
            symbol = "🌺",
            requiredHours = 5,
            description = "Your fifth hour of study."
        )
    )

    val collectedCount = flowers.count {
        it.name in collectedFlowers
    }

    // ==========================================
    // MAIN COLLECTION PAGE
    // ==========================================

    if (!showSpringCollection) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Flower Collection",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Collect flowers as you grow through your study journey.",
                color = MaterialTheme.colorScheme.tertiary
            )

            // SPRING COLLECTION
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        showSpringCollection = true
                    },
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "🌷",
                        style = MaterialTheme.typography.displayMedium
                    )

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {

                        Text(
                            text = "Spring Collection",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = "$collectedCount / 5 flowers collected",
                            color = MaterialTheme.colorScheme.tertiary
                        )

                        Text(
                            text = "Fresh blooms and new beginnings",
                            color = MaterialTheme.colorScheme.primary
                        )

                        Text(
                            text = "View Collection →",
                            color = MaterialTheme.colorScheme.tertiary,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            // SUMMER COLLECTION
            CollectionComingSoonCard(
                title = "Summer Collection",
                description = "Warm sunshine and vibrant blooms",
                symbol = "☀"
            )

            // AUTUMN COLLECTION
            CollectionComingSoonCard(
                title = "Autumn Collection",
                description = "Soft colours and cozy flowers",
                symbol = "🍂"
            )

            // WINTER COLLECTION
            CollectionComingSoonCard(
                title = "Winter Collection",
                description = "Beautiful blooms in a peaceful winter",
                symbol = "❄"
            )
        }
    }

    // ==========================================
    // SPRING COLLECTION SUBSECTION
    // ==========================================

    else {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // BACK BUTTON
            Button(
                onClick = {
                    showSpringCollection = false
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("← Back to Collections")
            }

            Text(
                text = "Spring Collection",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Fresh blooms and new beginnings",
                color = MaterialTheme.colorScheme.tertiary
            )

            // TODAY'S PROGRESS
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Text(
                        text = "Today's Study Progress",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "${todayMinutes % 60} / 60 minutes",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )

                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp),
                        color = MaterialTheme.colorScheme.tertiary,
                        trackColor = MaterialTheme.colorScheme.secondaryContainer
                    )

                    Text(
                        text = if (minutesRemaining == 0) {
                            "Your next flower reward is ready!"
                        } else {
                            "$minutesRemaining more minutes until your next flower!"
                        },
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Flowers earned today: ${focusViewModel.flowersEarnedToday}",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // COLLECTION COUNTER
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = "Your Spring Collection",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "$collectedCount / ${flowers.size} flowers collected",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
            }

            Text(
                text = "Spring Flowers",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            // FLOWER CARDS
            flowers.forEach { flower ->

                val isCollected =
                    flower.name in collectedFlowers

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCollected) {
                            MaterialTheme.colorScheme.surface
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        }
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = if (isCollected) {
                                flower.symbol
                            } else {
                                "🔒"
                            },
                            style = MaterialTheme.typography.headlineLarge
                        )

                        Spacer(
                            modifier = Modifier.width(16.dp)
                        )

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {

                            Text(
                                text = flower.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = flower.description,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Reward: ${flower.requiredHours} hour${if (flower.requiredHours > 1) "s" else ""}",
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = if (isCollected) {
                                    "Collected"
                                } else {
                                    "Locked"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isCollected) {
                                    Color(0xFF388E3C)
                                } else {
                                    MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// UPCOMING COLLECTION CARD
// ==========================================

@Composable
private fun CollectionComingSoonCard(
    title: String,
    description: String,
    symbol: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFE0B2)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = symbol,
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(
                modifier = Modifier.width(16.dp)
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Coming Soon",
                    color = MaterialTheme.colorScheme.tertiary,
                    style = MaterialTheme.typography.labelLarge
                )

                Text(
                    text = description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}