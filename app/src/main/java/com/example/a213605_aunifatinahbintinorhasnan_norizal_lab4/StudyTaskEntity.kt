package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_tasks")
data class StudyTaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val subject: String,
    val priority: String,
    val deadline: String,
    val isCompleted: Boolean = false
)
