
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        StudyTaskEntity::class,
        CompletedSessionEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class FocusBloomDatabase : RoomDatabase() {

    abstract fun studyTaskDao(): StudyTaskDao

    abstract fun completedSessionDao(): CompletedSessionDao
}
