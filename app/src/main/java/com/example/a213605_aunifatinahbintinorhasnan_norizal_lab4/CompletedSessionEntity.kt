
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "completed_sessions")
data class CompletedSessionEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String = "",
    val category: String = "Study",
    val durationSeconds: Int = 25 * 60,

    val completedAt: Long = System.currentTimeMillis(),

    // GPS location details
    val latitude: Double? = null,
    val longitude: Double? = null,
    val locationName: String? = null
)
