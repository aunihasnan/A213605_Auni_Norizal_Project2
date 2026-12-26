package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import kotlinx.coroutines.flow.Flow

class StudyTaskRepository(
    private val studyTaskDao: StudyTaskDao
) {

    val allTasks: Flow<List<StudyTaskEntity>> =
        studyTaskDao.getAllTasks()

    suspend fun insertTask(task: StudyTaskEntity) {
        studyTaskDao.insertTask(task)
    }

    suspend fun updateTask(task: StudyTaskEntity) {
        studyTaskDao.updateTask(task)
    }

    suspend fun deleteTask(task: StudyTaskEntity) {
        studyTaskDao.deleteTask(task)
    }
}