package com.example.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ChildProfileDao {
    @Query("SELECT * FROM child_profiles WHERE id = :id")
    fun getProfileFlow(id: String = "child_1"): Flow<ChildProfile?>

    @Query("SELECT * FROM child_profiles WHERE id = :id")
    suspend fun getProfile(id: String = "child_1"): ChildProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProfile(profile: ChildProfile)

    @Query("UPDATE child_profiles SET coins = coins + :addedCoins, stars = stars + :addedStars WHERE id = :id")
    suspend fun addRewards(id: String = "child_1", addedCoins: Int, addedStars: Int)
}

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress ORDER BY subjectId, lessonId")
    fun getAllProgress(): Flow<List<LessonProgress>>

    @Query("SELECT * FROM lesson_progress WHERE subjectId = :subjectId")
    fun getProgressBySubject(subjectId: String): Flow<List<LessonProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: LessonProgress)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<LessonProgress>)
}

@Dao
interface HomeworkDao {
    @Query("SELECT * FROM homework_items ORDER BY id DESC")
    fun getAllHomework(): Flow<List<HomeworkItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHomework(item: HomeworkItem)

    @Query("UPDATE homework_items SET isCompleted = :completed WHERE id = :id")
    suspend fun setCompleted(id: Int, completed: Boolean)
}
