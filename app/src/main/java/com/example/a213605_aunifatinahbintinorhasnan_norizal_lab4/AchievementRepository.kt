package com.example.a213605_aunifatinahbintinorhasnan_norizal_lab4

import com.google.firebase.firestore.FirebaseFirestore

class AchievementRepository {

    private val db = FirebaseManager.db

    private val achievementsCollection =
        db.collection("achievements")

    fun addAchievement(
        achievement: StudyAchievement,
        onComplete: (Boolean) -> Unit
    ) {
        val document = achievementsCollection.document()

        val newAchievement = achievement.copy(
            id = document.id
        )

        document.set(newAchievement)
            .addOnSuccessListener {
                onComplete(true)
            }
            .addOnFailureListener {
                onComplete(false)
            }
    }

    fun getAchievements(
        onResult: (List<StudyAchievement>) -> Unit
    ) {
        achievementsCollection
            .orderBy("timestamp")
            .get()
            .addOnSuccessListener { result ->
                val achievements = result.toObjects(
                    StudyAchievement::class.java
                )
                onResult(achievements)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }

}