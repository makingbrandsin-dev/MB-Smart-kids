package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "child_profiles")
data class ChildProfile(
    @PrimaryKey val id: String = "child_1",
    val name: String = "Aarav",
    val grade: String = "CBSE Grade 1",
    val avatarId: String = "boy_1",
    val coins: Int = 1250,
    val stars: Int = 45,
    val diamonds: Int = 12,
    val streakDays: Int = 5,
    val screenTimeMinutes: Int = 25,
    val maxScreenTimeMinutes: Int = 60
)

@Entity(tableName = "lesson_progress")
data class LessonProgress(
    @PrimaryKey val lessonId: String,
    val subjectId: String,
    val subjectName: String,
    val lessonTitle: String,
    val isUnlocked: Boolean = true,
    val isCompleted: Boolean = false,
    val starsEarned: Int = 0,
    val totalQuestions: Int = 5,
    val correctAnswers: Int = 0
)

@Entity(tableName = "homework_items")
data class HomeworkItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subject: String,
    val dueDate: String,
    val isCompleted: Boolean = false,
    val teacherName: String = "Mrs. Sharma"
)
