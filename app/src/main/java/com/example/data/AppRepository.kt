package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlin.math.floor

class AppRepository(
    private val db: AppDatabase
) {
    private val userProgressDao = db.userProgressDao()
    private val favoriteWordDao = db.favoriteWordDao()
    private val leaderboardBotDao = db.leaderboardBotDao()

    val userProgressFlow: Flow<UserProgress?> = userProgressDao.getUserProgressFlow()
    val favoritesFlow: Flow<List<FavoriteWord>> = favoriteWordDao.getAllFavoritesFlow()
    val botsFlow: Flow<List<LeaderboardBot>> = leaderboardBotDao.getAllBotsFlow()

    suspend fun ensureProfileAndBotsSeeded() {
        // Clear and seed clean competitor bots (Duolingo Style competitive system)
        leaderboardBotDao.deleteAllBots()
        leaderboardBotDao.insertBots(
            listOf(
                LeaderboardBot(id = 101, name = "Kavin", tamilName = "கவின்", xp = 320, avatarId = "kavin"),
                LeaderboardBot(id = 102, name = "Anjali", tamilName = "அஞ்சலி", xp = 210, avatarId = "anjali"),
                LeaderboardBot(id = 103, name = "Arjun", tamilName = "அர்ஜுன்", xp = 150, avatarId = "arjun"),
                LeaderboardBot(id = 104, name = "Priya", tamilName = "பிரியா", xp = 90, avatarId = "priya"),
                LeaderboardBot(id = 105, name = "Sanya", tamilName = "சன்யா", xp = 40, avatarId = "sanya")
            )
        )

        val profile = userProgressDao.getUserProgressDirect()
        if (profile == null) {
            userProgressDao.insertUserProgress(
                UserProgress(
                    id = 1,
                    streak = 1,
                    lastActiveTimestamp = System.currentTimeMillis(),
                    totalXp = 0,
                    currentLevel = 1,
                    completedLessons = "",
                    completedQuizzes = "",
                    wordsLearnedCount = 0,
                    matchedCount = 0,
                    dailyReminderEnabled = true,
                    doubleXpActive = false,
                    claimsMask = 0
                )
            )
        }
    }

    suspend fun addXp(points: Int) {
        val currentProfile = userProgressDao.getUserProgressDirect() ?: return
        val currentXp = currentProfile.totalXp
        val newXp = currentXp + points
        
        // Simple Level Up Threshold: 200 XP per level
        val newLevel = (newXp / 250) + 1
        
        userProgressDao.insertUserProgress(
            currentProfile.copy(
                totalXp = newXp,
                currentLevel = newLevel
            )
        )
        
        // Simulate bots getting small XP bumps (e.g. 10..30 XP) so the leaderboard looks dynamic and competitive
        val bots = leaderboardBotDao.getAllBotsFlow().firstOrNull() ?: return
        for (bot in bots) {
            val randomXpGain = (10..30).random()
            leaderboardBotDao.updateBotXp(bot.id, bot.xp + randomXpGain)
        }
    }

    suspend fun updateStreak() {
        val currentProfile = userProgressDao.getUserProgressDirect() ?: return
        val now = System.currentTimeMillis()
        val lastActive = currentProfile.lastActiveTimestamp
        
        if (lastActive == 0L) {
            userProgressDao.insertUserProgress(
                currentProfile.copy(streak = 1, lastActiveTimestamp = now)
            )
            return
        }

        val diffMs = now - lastActive
        val diffDays = diffMs / (1000 * 60 * 60 * 24)

        val newStreak = when {
            diffDays == 1L -> currentProfile.streak + 1 // Consecutive day
            diffDays > 1L -> 1 // Streak broken, reset to 1
            else -> currentProfile.streak // Done today, preserve
        }

        userProgressDao.insertUserProgress(
            currentProfile.copy(
                streak = newStreak,
                lastActiveTimestamp = now
            )
        )
    }

    suspend fun completeLesson(lessonId: Int, xpEarned: Int) {
        val profile = userProgressDao.getUserProgressDirect() ?: return
        val completedCsv = profile.completedLessons
        
        val list = if (completedCsv.isEmpty()) emptyList() else completedCsv.split(",")
        val isAlreadyCompleted = list.contains(lessonId.toString())
        
        if (!isAlreadyCompleted) {
            val newList = (list + lessonId.toString()).joinToString(",")
            userProgressDao.insertUserProgress(
                profile.copy(
                    completedLessons = newList
                )
            )
            addXp(xpEarned)
            updateStreak()
        }
    }

    suspend fun completeQuiz(quizId: String, xpEarned: Int) {
        val profile = userProgressDao.getUserProgressDirect() ?: return
        val completedCsv = profile.completedQuizzes
        
        val list = if (completedCsv.isEmpty()) emptyList() else completedCsv.split(",")
        val isAlreadyCompleted = list.contains(quizId)
        
        val newList = if (!isAlreadyCompleted) {
            (list + quizId).joinToString(",")
        } else {
            completedCsv
        }

        userProgressDao.insertUserProgress(
            profile.copy(
                completedQuizzes = newList,
                wordsLearnedCount = profile.wordsLearnedCount + 3 // Assume learning 3 new words
            )
        )
        addXp(xpEarned)
        updateStreak()
    }

    suspend fun incrementMatchedCount() {
        val profile = userProgressDao.getUserProgressDirect() ?: return
        userProgressDao.insertUserProgress(
            profile.copy(matchedCount = profile.matchedCount + 1)
        )
        addXp(10) // Small win
    }

    suspend fun isFavorite(english: String): Boolean {
        return favoriteWordDao.isFavoriteDirect(english)
    }

    suspend fun addFavorite(word: FavoriteWord) {
        favoriteWordDao.insertFavoriteWord(word)
    }

    suspend fun removeFavorite(english: String) {
        favoriteWordDao.deleteFavoriteByEnglish(english)
    }

    suspend fun claimAchievement(achievementIndex: Int, xpBonus: Int) {
        val profile = userProgressDao.getUserProgressDirect() ?: return
        val currentMask = profile.claimsMask
        val newMask = currentMask or (1 shl achievementIndex)
        
        userProgressDao.insertUserProgress(
            profile.copy(claimsMask = newMask)
        )
        addXp(xpBonus)
    }
}
