package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProgressDao {
    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    fun getUserProgressFlow(): Flow<UserProgress?>

    @Query("SELECT * FROM user_progress WHERE id = 1 LIMIT 1")
    suspend fun getUserProgressDirect(): UserProgress?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProgress(progress: UserProgress)

    @Update
    suspend fun updateUserProgress(progress: UserProgress)
}

@Dao
interface FavoriteWordDao {
    @Query("SELECT * FROM favorite_word ORDER BY addedTimestamp DESC")
    fun getAllFavoritesFlow(): Flow<List<FavoriteWord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteWord(word: FavoriteWord)

    @Query("DELETE FROM favorite_word WHERE english = :english")
    suspend fun deleteFavoriteByEnglish(english: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_word WHERE english = :english LIMIT 1)")
    suspend fun isFavoriteDirect(english: String): Boolean
}

@Dao
interface LeaderboardBotDao {
    @Query("SELECT * FROM leaderboard_bot ORDER BY xp DESC")
    fun getAllBotsFlow(): Flow<List<LeaderboardBot>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBots(bots: List<LeaderboardBot>)

    @Query("UPDATE leaderboard_bot SET xp = :newXp WHERE id = :id")
    suspend fun updateBotXp(id: Int, newXp: Int)

    @Query("DELETE FROM leaderboard_bot")
    suspend fun deleteAllBots()
}

@Database(
    entities = [UserProgress::class, FavoriteWord::class, LeaderboardBot::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userProgressDao(): UserProgressDao
    abstract fun favoriteWordDao(): FavoriteWordDao
    abstract fun leaderboardBotDao(): LeaderboardBotDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "karka_english_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
