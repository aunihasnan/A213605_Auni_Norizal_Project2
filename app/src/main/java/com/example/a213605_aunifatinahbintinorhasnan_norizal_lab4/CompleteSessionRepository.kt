
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import kotlinx.coroutines.flow.Flow

class CompletedSessionRepository(
    private val completedSessionDao: CompletedSessionDao
) {

    val allCompletedSessions: Flow<List<CompletedSessionEntity>> =
        completedSessionDao.getAllCompletedSessions()

    val totalSessions: Flow<Int> =
        completedSessionDao.getTotalSessions()

    val totalStudyTime: Flow<Int?> =
        completedSessionDao.getTotalStudyTime()

    suspend fun insertSession(session: CompletedSessionEntity) {
        completedSessionDao.insertSession(session)
    }
}
