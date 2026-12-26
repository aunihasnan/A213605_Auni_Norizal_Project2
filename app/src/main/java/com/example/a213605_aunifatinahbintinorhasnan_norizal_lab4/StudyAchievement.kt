package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

data class StudyAchievement(
    val id: String = "",
    val userName: String = "",
    val message: String = "",
    val studyMinutes: Int = 0,
    val timestamp: Long = System.currentTimeMillis()
)