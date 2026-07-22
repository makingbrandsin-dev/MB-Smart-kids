package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.data.db.LessonProgress
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.MBSmartKidsTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MBSmartKidsTheme {
                MainAppNavHost()
            }
        }
    }
}

@Composable
fun MainAppNavHost(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val childProfile by viewModel.childProfile.collectAsStateWithLifecycle()
    val lessons by viewModel.lessons.collectAsStateWithLifecycle()
    val homeworkList by viewModel.homeworkList.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isAiLoading by viewModel.isAiLoading.collectAsStateWithLifecycle()
    val rewardEvent by viewModel.rewardEvent.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(KidTab.HOME) }
    var selectedLessonForDetail by remember { mutableStateOf<LessonProgress?>(null) }
    var selectedSubjectIdForDialog by remember { mutableStateOf<String?>(null) }

    // Subject Lessons Selector Dialog Overlay
    selectedSubjectIdForDialog?.let { subjectId ->
        val subjectLessons = lessons.filter { it.subjectId == subjectId }
        val sampleLesson = subjectLessons.firstOrNull()
        val subjectName = sampleLesson?.subjectName ?: "Subject Lessons"
        val subjectEmoji = when(subjectId) {
            "english" -> "🔤"
            "maths" -> "🔢"
            "evs" -> "🦁"
            "hindi" -> "🇮🇳"
            "telugu" -> "🌺"
            "gk" -> "🏝️"
            "creative" -> "🎨"
            "ocean" -> "🐬"
            "space" -> "🚀"
            "castle" -> "👑"
            else -> "📚"
        }

        SubjectLessonsDialog(
            subjectName = subjectName,
            subjectEmoji = subjectEmoji,
            lessons = subjectLessons,
            onDismiss = { selectedSubjectIdForDialog = null },
            onSelectLesson = { lesson ->
                selectedLessonForDetail = lesson
                selectedSubjectIdForDialog = null
                navController.navigate("lesson_detail")
            }
        )
    }

    // Reward Celebration Popup Overlay
    rewardEvent?.let { event ->
        RewardPopupDialog(
            rewardEvent = event,
            onDismiss = { viewModel.dismissRewardEvent() }
        )
    }

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            Scaffold(
                topBar = {
                    KidTopBar(
                        profile = childProfile,
                        onAiTutorClick = { navController.navigate("ai_tutor") },
                        onSpeakClick = { viewModel.speak("Welcome to MB Smart Kids! 38 lessons ready for Grade 1!") }
                    )
                },
                bottomBar = {
                    KidBottomNav(
                        currentTab = currentTab,
                        onTabSelected = { currentTab = it }
                    )
                },
                containerColor = com.example.ui.theme.KidBackground
            ) { padding ->
                Box(modifier = Modifier.padding(padding)) {
                    when (currentTab) {
                        KidTab.HOME -> HomeScreen(
                            lessons = lessons,
                            onSubjectClick = { subjectId ->
                                selectedSubjectIdForDialog = subjectId
                            },
                            onLessonClick = { lesson ->
                                selectedLessonForDetail = lesson
                                navController.navigate("lesson_detail")
                            },
                            onAiTutorClick = { navController.navigate("ai_tutor") },
                            onParentDashboardClick = { navController.navigate("parent_dashboard") },
                            onTeacherDashboardClick = { navController.navigate("teacher_dashboard") },
                            onSpeakText = { text -> viewModel.speak(text) }
                        )

                        KidTab.JOURNEY -> JourneyMapScreen(
                            lessons = lessons,
                            onSelectZone = { zoneId ->
                                selectedSubjectIdForDialog = zoneId
                            },
                            onLessonClick = { lesson ->
                                selectedLessonForDetail = lesson
                                navController.navigate("lesson_detail")
                            }
                        )

                        KidTab.REWARDS -> RewardsScreen(
                            profile = childProfile,
                            onSelectAvatar = { avatarId -> viewModel.selectAvatar(avatarId) }
                        )

                        KidTab.PROFILE -> ProfileScreen(
                            profile = childProfile,
                            onParentHubClick = { navController.navigate("parent_dashboard") },
                            onTeacherHubClick = { navController.navigate("teacher_dashboard") }
                        )
                    }
                }
            }
        }

        composable("lesson_detail") {
            val currentLesson = selectedLessonForDetail ?: lessons.firstOrNull() ?: LessonProgress("eng_1", "english", "Alphabet Kingdom", "A to D & Phonics Sounds")
            LessonDetailScreen(
                lesson = currentLesson,
                onBackClick = { navController.popBackStack() },
                onStartGame = { navController.navigate("game_play") },
                onCompleteLesson = { stars, coins ->
                    viewModel.completeLessonGame(currentLesson.lessonId, stars, coins)
                    navController.popBackStack()
                },
                onSpeakText = { text -> viewModel.speak(text) }
            )
        }

        composable("game_play") {
            GamePlayScreen(
                lesson = selectedLessonForDetail,
                onBackClick = { navController.popBackStack() },
                onGameComplete = { coins, stars ->
                    val lessonId = selectedLessonForDetail?.lessonId ?: "eng_1"
                    viewModel.completeLessonGame(lessonId, stars, coins)
                    navController.popBackStack()
                },
                onSpeakText = { text -> viewModel.speak(text) }
            )
        }

        composable("ai_tutor") {
            AiTutorScreen(
                messages = chatMessages,
                isLoading = isAiLoading,
                onBackClick = { navController.popBackStack() },
                onAskQuestion = { question -> viewModel.askAiTutor(question) },
                onSpeakText = { text -> viewModel.speak(text) }
            )
        }

        composable("parent_dashboard") {
            ParentDashboardScreen(
                profile = childProfile,
                homeworkList = homeworkList,
                onBackClick = { navController.popBackStack() },
                onToggleHomework = { id, currentStatus -> viewModel.toggleHomework(id, currentStatus) }
            )
        }

        composable("teacher_dashboard") {
            TeacherDashboardScreen(
                onBackClick = { navController.popBackStack() },
                onAssignHomework = { title, subject ->
                    viewModel.speak("CBSE Homework assigned successfully to class 1A!")
                }
            )
        }
    }
}
