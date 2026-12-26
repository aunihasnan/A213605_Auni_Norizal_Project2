
package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
class FocusViewModel(
    private val repository: StudyTaskRepository,
    private val sessionRepository: CompletedSessionRepository,
    private val locationHelper: LocationHelper
) : ViewModel() {

    private fun getTodayDateKey(): String {
        return SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.getDefault()
        ).format(Calendar.getInstance().time)
    }

    // ==========================================
    // CURRENT SESSION
    // ==========================================

    private val _session = mutableStateOf(FocusSession())
    val session: State<FocusSession> = _session

    // ==========================================
    // COMPLETED SESSIONS
    // ==========================================

    private val _completedSessions =
        mutableStateOf<List<FocusSession>>(emptyList())

    val completedSessions: State<List<FocusSession>> =
        _completedSessions

    // Store the date each session was completed
    private val _completedSessionDates =
        mutableStateOf<List<String>>(emptyList())

    // Total completed sessions
    val totalCompletedSessions: Int
        get() = _completedSessions.value.size

    // Total study time
    val totalStudyTimeSeconds: Int
        get() = _completedSessions.value.sumOf { it.durationSeconds }

    // ==========================================
    // FLOWER COLLECTION
    // ==========================================

    private val springFlowers = listOf(
        "Sunflower",
        "Tulip",
        "Cherry Blossom",
        "Lavender",
        "Peony"
    )

    // All flowers collected permanently
    private val _collectedFlowers =
        mutableStateOf<List<String>>(emptyList())

    val collectedFlowers: State<List<String>> =
        _collectedFlowers

    // Flowers earned today
    private val _todayFlowers =
        mutableStateOf<List<String>>(emptyList())

    val todayFlowers: State<List<String>> =
        _todayFlowers

    // Track the date of today's rewards
    private var rewardDate = getTodayDateKey()

    // ==========================================
    // TODAY'S STUDY TIME
    // ==========================================

    val todayStudyTimeSeconds: Int
        get() {
            val today = getTodayDateKey()

            return _completedSessions.value
                .zip(_completedSessionDates.value)
                .filter { (_, date) -> date == today }
                .sumOf { (session, _) ->
                    session.durationSeconds
                }
        }

    // Today's study minutes
    val todayStudyMinutes: Int
        get() = todayStudyTimeSeconds / 60

    // Number of flowers earned today
    val flowersEarnedToday: Int
        get() = todayStudyTimeSeconds / 3600

    // Minutes until the next flower
    val minutesUntilNextFlower: Int
        get() {
            val remainingSeconds =
                3600 - (todayStudyTimeSeconds % 3600)

            return remainingSeconds / 60
        }

    // Progress toward the next flower (0.0 to 1.0)
    val nextFlowerProgress: Float
        get() {
            val progressSeconds =
                todayStudyTimeSeconds % 3600

            return progressSeconds / 3600f
        }

    // ==========================================
    // UPDATE CURRENT SESSION
    // ==========================================

    fun updateSession(
        title: String,
        category: String,
        durationSeconds: Int
    ) {
        _session.value = FocusSession(
            title = title,
            category = category,
            durationSeconds = durationSeconds
        )
    }

    fun updateTitle(title: String) {
        _session.value =
            _session.value.copy(title = title)
    }

    fun updateCategory(category: String) {
        _session.value =
            _session.value.copy(category = category)
    }

    fun updateDuration(durationSeconds: Int) {
        _session.value =
            _session.value.copy(
                durationSeconds = durationSeconds
            )
    }

    // ==========================================
    // COMPLETE SESSION
    // ==========================================



    fun completeSession() {

        val today = getTodayDateKey()

        // Reset today's flowers when a new day begins
        if (rewardDate != today) {
            _todayFlowers.value = emptyList()
            rewardDate = today
        }

        val completedSession = _session.value.copy()

        // Save completed session and GPS location in Room
        viewModelScope.launch {

            // Get current GPS location
            val location = locationHelper.getCurrentLocation()

// Convert GPS coordinates into a readable address
            val locationName = location?.let {
                locationHelper.getLocationName(
                    it.latitude,
                    it.longitude
                )
            }

// Save completed session with GPS information
            sessionRepository.insertSession(
                CompletedSessionEntity(
                    title = completedSession.title,
                    category = completedSession.category,
                    durationSeconds = completedSession.durationSeconds,
                    completedAt = System.currentTimeMillis(),

                    latitude = location?.latitude,
                    longitude = location?.longitude,
                    locationName = locationName
                )
            )
        }
    }



    // ==========================================
    // FLOWER REWARD LOGIC
    // ==========================================

    private fun updateFlowerRewards() {

        // Calculate today's completed study hours
        val totalHoursToday =
            todayStudyTimeSeconds / 3600

        // Calculate total completed study hours
        // across the user's entire study journey
        val totalHoursOverall =
            totalStudyTimeSeconds / 3600

        // Award today's flowers for every completed hour
        while (_todayFlowers.value.size < totalHoursToday) {

            val dailyFlowerIndex =
                _todayFlowers.value.size % springFlowers.size

            val dailyFlower =
                springFlowers[dailyFlowerIndex]

            // Add today's reward
            _todayFlowers.value =
                _todayFlowers.value + dailyFlower
        }

        // Unlock permanent collection based on
        // total study hours across all days
        for (hour in 1..totalHoursOverall) {

            val flowerIndex =
                (hour - 1) % springFlowers.size

            val flower =
                springFlowers[flowerIndex]

            // Add flower permanently if not already collected
            if (flower !in _collectedFlowers.value) {
                _collectedFlowers.value =
                    _collectedFlowers.value + flower
            }
        }
    }

    // ==========================================
// STUDY TASKS
// ==========================================

    private val _studyTasks =
        mutableStateOf<List<StudyTask>>(emptyList())

    val studyTasks: State<List<StudyTask>> =
        _studyTasks

    // Observe tasks from Room Database

    init {
        // Observe Study Tasks from Room
        viewModelScope.launch {
            repository.allTasks.collect { tasks ->
                _studyTasks.value = tasks.map { task ->
                    StudyTask(
                        id = task.id,
                        title = task.title,
                        subject = task.subject,
                        priority = task.priority,
                        deadline = task.deadline,
                        isCompleted = task.isCompleted
                    )
                }
            }
        }


// Observe completed sessions from Room
        viewModelScope.launch {
            sessionRepository.allCompletedSessions.collect { sessions ->

                // Restore completed sessions with GPS information
                _completedSessions.value = sessions.map { session ->
                    FocusSession(
                        title = session.title,
                        category = session.category,
                        durationSeconds = session.durationSeconds,
                        latitude = session.latitude,
                        longitude = session.longitude,
                        locationName = session.locationName
                    )
                }

                // Restore completion dates
                _completedSessionDates.value = sessions.map { session ->
                    SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                    ).format(java.util.Date(session.completedAt))
                }

                // Update flower rewards
                updateFlowerRewards()
            }
        }
    }


    // Add a new study task
    fun addStudyTask(
        title: String,
        subject: String,
        priority: String,
        deadline: String
    ) {
        viewModelScope.launch {
            repository.insertTask(
                StudyTaskEntity(
                    title = title,
                    subject = subject,
                    priority = priority,
                    deadline = deadline
                )
            )
        }
    }

    // Mark task as completed or incomplete
    fun toggleTaskCompletion(taskId: Int) {
        val task = _studyTasks.value.find { it.id == taskId }
            ?: return

        val updatedTask = task.copy(
            isCompleted = !task.isCompleted
        )

        viewModelScope.launch {
            repository.updateTask(
                StudyTaskEntity(
                    id = updatedTask.id,
                    title = updatedTask.title,
                    subject = updatedTask.subject,
                    priority = updatedTask.priority,
                    deadline = updatedTask.deadline,
                    isCompleted = updatedTask.isCompleted
                )
            )
        }
    }

    // Delete a study task
    fun deleteStudyTask(taskId: Int) {
        val task = _studyTasks.value.find { it.id == taskId }
            ?: return

        viewModelScope.launch {
            repository.deleteTask(
                StudyTaskEntity(
                    id = task.id,
                    title = task.title,
                    subject = task.subject,
                    priority = task.priority,
                    deadline = task.deadline,
                    isCompleted = task.isCompleted
                )
            )
        }
    }
}
