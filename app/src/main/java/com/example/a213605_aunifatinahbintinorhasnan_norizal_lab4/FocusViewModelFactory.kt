
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class FocusViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val database = DatabaseProvider.getDatabase(context)

        val taskDao = database.studyTaskDao()
        val taskRepository = StudyTaskRepository(taskDao)

        val sessionDao = database.completedSessionDao()
        val sessionRepository =
            CompletedSessionRepository(sessionDao)

        return FocusViewModel(
            taskRepository,
            sessionRepository,
            LocationHelper(context)
        ) as T
    }
}
