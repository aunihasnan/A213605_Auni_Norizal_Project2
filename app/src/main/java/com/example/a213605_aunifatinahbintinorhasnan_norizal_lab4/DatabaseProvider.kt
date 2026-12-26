
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseProvider {

    @Volatile
    private var INSTANCE: FocusBloomDatabase? = null

    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE IF NOT EXISTS completed_sessions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    title TEXT NOT NULL,
                    category TEXT NOT NULL,
                    durationSeconds INTEGER NOT NULL,
                    completedAt INTEGER NOT NULL
                )
                """.trimIndent()
            )
        }
    }

    private val MIGRATION_2_3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                "ALTER TABLE completed_sessions ADD COLUMN latitude REAL"
            )
            db.execSQL(
                "ALTER TABLE completed_sessions ADD COLUMN longitude REAL"
            )
            db.execSQL(
                "ALTER TABLE completed_sessions ADD COLUMN locationName TEXT"
            )
        }
    }

    fun getDatabase(context: Context): FocusBloomDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                FocusBloomDatabase::class.java,
                "focusbloom_database"
            )
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                .build()

            INSTANCE = instance
            instance
        }
    }
}
