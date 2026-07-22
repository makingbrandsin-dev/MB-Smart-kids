package com.example.data.repository

import com.example.data.db.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class KidRepository(
    private val childProfileDao: ChildProfileDao,
    private val lessonProgressDao: LessonProgressDao,
    private val homeworkDao: HomeworkDao
) {
    val childProfile: Flow<ChildProfile?> = childProfileDao.getProfileFlow()
    val allLessons: Flow<List<LessonProgress>> = lessonProgressDao.getAllProgress()
    val allHomework: Flow<List<HomeworkItem>> = homeworkDao.getAllHomework()

    suspend fun initializeDefaultData() {
        if (childProfileDao.getProfile() == null) {
            childProfileDao.insertOrUpdateProfile(ChildProfile())
        }
        val currentLessons = lessonProgressDao.getAllProgress().firstOrNull()
        if (currentLessons.isNullOrEmpty() || currentLessons.size < 30) {
            val defaultLessons = listOf(
                // English (Alphabet Kingdom) - 8 Lessons
                LessonProgress("eng_1", "english", "Alphabet Kingdom", "A to D & Phonics Sounds", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("eng_2", "english", "Alphabet Kingdom", "E to H & Vowel Sounds", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_3", "english", "Alphabet Kingdom", "I to L & Phonics Fun", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_4", "english", "Alphabet Kingdom", "M to P & Sight Words", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_5", "english", "Alphabet Kingdom", "Q to T & Action Words", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_6", "english", "Alphabet Kingdom", "U to Z & Naming Words", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_7", "english", "Alphabet Kingdom", "Rhyming Words Adventure", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("eng_8", "english", "Alphabet Kingdom", "Story Time: The Little Red Hen", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Maths (Number Forest) - 8 Lessons
                LessonProgress("math_1", "maths", "Number Forest", "Counting Numbers 1 to 10", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("math_2", "maths", "Number Forest", "Counting Numbers 11 to 20", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_3", "maths", "Number Forest", "Addition Safari (1 + 2 = 3)", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_4", "maths", "Number Forest", "Subtraction Fun Apples", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_5", "maths", "Number Forest", "2D & 3D Shapes Explorer", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_6", "maths", "Number Forest", "Comparing Numbers (> and <)", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_7", "maths", "Number Forest", "Indian Coins & Money Fun", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("math_8", "maths", "Number Forest", "Time & Clock Wonders", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // EVS Safari (Environmental Studies) - 7 Lessons
                LessonProgress("evs_1", "evs", "EVS Safari", "My Body & 5 Senses", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("evs_2", "evs", "EVS Safari", "My Family & Loving Home", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("evs_3", "evs", "EVS Safari", "Animals & Their Young Ones", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("evs_4", "evs", "EVS Safari", "Plants & Flowers Around Us", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("evs_5", "evs", "EVS Safari", "Healthy Food & Good Habits", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("evs_6", "evs", "EVS Safari", "Air & Water Conservation", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("evs_7", "evs", "EVS Safari", "Good Manners & Safety Rules", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Hindi Village (Hindi) - 6 Lessons
                LessonProgress("hindi_1", "hindi", "Hindi Village", "Swar (स्वर) - अ से ऊ", isUnlocked = true, isCompleted = true, starsEarned = 2),
                LessonProgress("hindi_2", "hindi", "Hindi Village", "Swar Part 2 - ऋ से अः", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("hindi_3", "hindi", "Hindi Village", "Vyanjan (व्यंजन) - क से ङ", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("hindi_4", "hindi", "Hindi Village", "Vyanjan Part 2 - च से न", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("hindi_5", "hindi", "Hindi Village", "Hindi Counting (गिनती १ से १०)", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("hindi_6", "hindi", "Hindi Village", "Animals & Birds in Hindi", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Telugu Bhasha (Telugu) - 6 Lessons
                LessonProgress("telugu_1", "telugu", "Telugu Bhasha", "Achulu (అచ్చులు) - అ to ఈ", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("telugu_2", "telugu", "Telugu Bhasha", "Achulu Part 2 - ఉ to ఔ", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("telugu_3", "telugu", "Telugu Bhasha", "Hallulu (హల్లులు) - క to ఙ", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("telugu_4", "telugu", "Telugu Bhasha", "Hallulu Part 2 - చ to న", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("telugu_5", "telugu", "Telugu Bhasha", "Telugu Numbers (అంకెలు 1-10)", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("telugu_6", "telugu", "Telugu Bhasha", "Telugu Animals & Sweet Words", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // GK Island - 5 Lessons
                LessonProgress("gk_1", "gk", "GK Island", "Seasons & Weather Wonders", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("gk_2", "gk", "GK Island", "National Symbols of India", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("gk_3", "gk", "GK Island", "Our Community Helpers", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("gk_4", "gk", "GK Island", "Festivals of Joy in India", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("gk_5", "gk", "GK Island", "Keeping Earth Clean & Green", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Creative Studio - 3 Lessons
                LessonProgress("art_1", "creative", "Creative Studio", "Coloring Rainbow & 7 Colors", isUnlocked = true, isCompleted = true, starsEarned = 3),
                LessonProgress("art_2", "creative", "Creative Studio", "Drawing Shapes & House Art", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("art_3", "creative", "Creative Studio", "Animal Sketching & Finger Paint", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Ocean World - 3 Lessons
                LessonProgress("ocean_1", "ocean", "Ocean World", "Dolphins & Whales Explorer", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("ocean_2", "ocean", "Ocean World", "Coral Reefs & Sea Turtles", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("ocean_3", "ocean", "Ocean World", "Fish Friends & Saving Ocean", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Space Adventure - 3 Lessons
                LessonProgress("space_1", "space", "Space Adventure", "Our Sun, Moon & Bright Stars", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("space_2", "space", "Space Adventure", "8 Planets in Solar System", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("space_3", "space", "Space Adventure", "Astronauts & Rocket Launch", isUnlocked = true, isCompleted = false, starsEarned = 0),

                // Graduation Castle - 2 Lessons
                LessonProgress("castle_1", "castle", "Graduation Castle", "CBSE Grade 1 Grand Championship", isUnlocked = true, isCompleted = false, starsEarned = 0),
                LessonProgress("castle_2", "castle", "Graduation Castle", "Graduation & Gold Trophy", isUnlocked = true, isCompleted = false, starsEarned = 0)
            )
            lessonProgressDao.insertAll(defaultLessons)
        }

        val currentHomework = homeworkDao.getAllHomework().firstOrNull()
        if (currentHomework.isNullOrEmpty()) {
            homeworkDao.insertHomework(HomeworkItem(1, "Count objects up to 10 in Number Forest", "Maths", "Today", false))
            homeworkDao.insertHomework(HomeworkItem(2, "Learn Phonics sound for B and C", "English", "Tomorrow", false))
            homeworkDao.insertHomework(HomeworkItem(3, "Draw 3 animals in Creative Studio", "EVS & Art", "Friday", true))
        }
    }

    suspend fun completeLesson(lessonId: String, stars: Int, coinsEarned: Int) {
        val list = lessonProgressDao.getAllProgress().firstOrNull() ?: emptyList()
        val current = list.find { it.lessonId == lessonId }
        if (current != null) {
            lessonProgressDao.insertOrUpdate(
                current.copy(
                    isCompleted = true,
                    starsEarned = maxOf(current.starsEarned, stars)
                )
            )
            childProfileDao.addRewards("child_1", coinsEarned, stars)
            // Unlock next lesson
            val index = list.indexOf(current)
            if (index != -1 && index + 1 < list.size) {
                val next = list[index + 1]
                lessonProgressDao.insertOrUpdate(next.copy(isUnlocked = true))
            }
        }
    }

    suspend fun updateAvatar(avatarId: String) {
        val profile = childProfileDao.getProfile() ?: ChildProfile()
        childProfileDao.insertOrUpdateProfile(profile.copy(avatarId = avatarId))
    }

    suspend fun setHomeworkStatus(id: Int, isCompleted: Boolean) {
        homeworkDao.setCompleted(id, isCompleted)
    }
}
