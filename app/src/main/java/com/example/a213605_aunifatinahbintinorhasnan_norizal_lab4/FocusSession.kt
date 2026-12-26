package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

data class FocusSession(
    val title: String = "",
    val category: String = "Study",
    val durationSeconds: Int = 25 * 60,

    // GPS location details
    val latitude: Double? = null,
    val longitude: Double? = null,
    val locationName: String? = null
)