package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Summary : Screen("summary")
    object About : Screen("about")
    object Planner : Screen("planner")
    object Tasks : Screen("tasks")
    object Collection : Screen("collection")
    object CommunityGarden : Screen("community_garden")
    object DailyMotivation : Screen("daily_motivation")
}