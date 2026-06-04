package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey val id: Int = 1,
    val streak: Int = 0,
    val lastActiveTimestamp: Long = 0L,
    val totalXp: Int = 0,
    val currentLevel: Int = 1,
    val completedLessons: String = "", // CSV e.g., "1,3"
    val completedQuizzes: String = "", // CSV e.g., "verbs,colors"
    val wordsLearnedCount: Int = 0,
    val matchedCount: Int = 0,
    val dailyReminderEnabled: Boolean = true,
    val doubleXpActive: Boolean = false,
    val claimsMask: Int = 0 // Bitmap for claimed static achievements/rewards
)

@Entity(tableName = "favorite_word")
data class FavoriteWord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val english: String,
    val tamil: String,
    val phonetic: String,
    val sentenceEng: String,
    val sentenceTam: String,
    val addedTimestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "leaderboard_bot")
data class LeaderboardBot(
    @PrimaryKey val id: Int,
    val name: String,
    val tamilName: String,
    val xp: Int,
    val avatarId: String
)
