
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CompletedSessionDao {

    @Insert
    suspend fun insertSession(session: CompletedSessionEntity)

    @Query("SELECT * FROM completed_sessions ORDER BY completedAt DESC")
    fun getAllCompletedSessions(): Flow<List<CompletedSessionEntity>>

    @Query("SELECT COUNT(*) FROM completed_sessions")
    fun getTotalSessions(): Flow<Int>

    @Query("SELECT SUM(durationSeconds) FROM completed_sessions")
    fun getTotalStudyTime(): Flow<Int?>
}
