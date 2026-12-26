package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

data class StudyTask(
    val id: Int,
    val title: String,
    val subject: String,
    val priority: String,
    val deadline: String,
    val isCompleted: Boolean = false
)