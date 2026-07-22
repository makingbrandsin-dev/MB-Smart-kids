package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.LessonProgress
import com.example.data.model.LessonContent
import com.example.data.model.LessonDataProvider
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    lesson: LessonProgress,
    onBackClick: () -> Unit,
    onStartGame: (LessonProgress) -> Unit,
    onCompleteLesson: (stars: Int, coins: Int) -> Unit,
    onSpeakText: (String) -> Unit
) {
    val content = remember(lesson.lessonId) { LessonDataProvider.getContent(lesson.lessonId) }

    var activeStep by remember { mutableIntStateOf(0) } // 0=Story, 1=Teach, 2=Practice, 3=Quiz
    var selectedQuizAnswer by remember { mutableIntStateOf(-1) }
    var isQuizSubmitted by remember { mutableStateOf(false) }

    val steps = listOf("Story 📖", "Teach 🎓", "Practice ✏️", "Quiz 🎯")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(lesson.lessonTitle, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(lesson.subjectName, fontSize = 12.sp, color = KidTextSecondary)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { onSpeakText("${lesson.lessonTitle}. ${content.storyTitle}") }) {
                        Icon(Icons.Default.VolumeUp, contentDescription = "Listen", tint = KidPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KidBackground)
            )
        },
        containerColor = KidBackground
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Step Progress Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                steps.forEachIndexed { index, stepName ->
                    val isActive = index == activeStep
                    val isDone = index < activeStep
                    val bg = if (isActive) KidPrimary else if (isDone) KidSuccess else Color.White

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = bg,
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .clickable { activeStep = index }
                    ) {
                        Text(
                            text = stepName,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isActive || isDone) Color.White else KidTextSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Step Content Box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                when (activeStep) {
                    0 -> StoryStep(content, onSpeakText)
                    1 -> TeachStep(content, onSpeakText)
                    2 -> PracticeStep(content, lesson, onStartGame)
                    3 -> QuizStep(
                        content = content,
                        selectedOption = selectedQuizAnswer,
                        isSubmitted = isQuizSubmitted,
                        onSelectOption = { selectedQuizAnswer = it },
                        onSubmit = {
                            isQuizSubmitted = true
                            val isCorrect = selectedQuizAnswer == content.correctOptionIndex
                            onSpeakText(if (isCorrect) "Great job! That's correct!" else "Nice effort! Let's review!")
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Navigation Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (activeStep > 0) {
                    OutlinedButton(
                        onClick = { activeStep -= 1 },
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                    ) {
                        Text("Previous", fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                }

                Button(
                    onClick = {
                        if (activeStep < 3) {
                            activeStep += 1
                        } else {
                            onCompleteLesson(3, 100)
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (activeStep == 3) KidSuccess else KidPrimary),
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("lesson_next_button")
                ) {
                    Text(
                        text = if (activeStep < 3) "Next Step ➔" else "Finish & Claim Rewards! 🎉",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun StoryStep(content: LessonContent, onSpeakText: (String) -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(CircleShape)
                    .background(KidRewardYellow.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Text(content.emoji, fontSize = 50.sp)
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = content.storyTitle,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = KidPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = content.storyText,
                fontSize = 15.sp,
                color = KidTextPrimary,
                textAlign = TextAlign.Center,
                lineHeight = 23.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            IconButton(
                onClick = { onSpeakText("${content.storyTitle}. ${content.storyText}") },
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(KidSecondary)
            ) {
                Icon(Icons.Default.VolumeUp, contentDescription = "Read Story", tint = Color.White)
            }
        }
    }
}

@Composable
fun TeachStep(content: LessonContent, onSpeakText: (String) -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = content.teachTitle,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = KidPrimary.copy(alpha = 0.1f)),
                    modifier = Modifier
                        .size(110.dp)
                        .clickable { onSpeakText(content.teachExampleBig) }
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(content.teachExampleBig, fontWeight = FontWeight.Bold, fontSize = 28.sp, color = KidPrimary, textAlign = TextAlign.Center)
                    }
                }

                Text("➔", fontSize = 28.sp, color = KidTextSecondary)

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = KidAccentOrange.copy(alpha = 0.15f)),
                    modifier = Modifier
                        .size(110.dp)
                        .clickable { onSpeakText(content.teachNote) }
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(content.teachExampleSmall, fontSize = 36.sp, textAlign = TextAlign.Center)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = KidBackground,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = content.teachNote,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = KidTextPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun PracticeStep(
    content: LessonContent,
    lesson: LessonProgress,
    onStartGame: (LessonProgress) -> Unit
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("🎮 Interactive Mini Game 🎮", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = KidPrimary)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = content.practiceInstructions,
                fontSize = 15.sp,
                color = KidTextSecondary,
                textAlign = TextAlign.Center,
                lineHeight = 22.sp
            )
            Spacer(modifier = Modifier.height(28.dp))
            Button(
                onClick = { onStartGame(lesson) },
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KidAccentOrange),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("start_game_button")
            ) {
                Text("Launch Game Arcade! 🎈", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

@Composable
fun QuizStep(
    content: LessonContent,
    selectedOption: Int,
    isSubmitted: Boolean,
    onSelectOption: (Int) -> Unit,
    onSubmit: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Quick Quiz 🎯", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = KidPrimary)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = content.quizQuestion,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = KidTextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))

            content.quizOptions.forEachIndexed { index, option ->
                val isSelected = selectedOption == index
                val border = if (isSelected) KidPrimary else Color(0xFFE2E8F0)
                val bg = if (isSelected) KidPrimary.copy(alpha = 0.12f) else Color.White

                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = bg,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .border(2.dp, border, RoundedCornerShape(18.dp))
                        .clickable { if (!isSubmitted) onSelectOption(index) }
                        .testTag("quiz_option_$index")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = option,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = KidTextPrimary
                        )
                        if (isSelected) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = KidPrimary)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            if (!isSubmitted) {
                Button(
                    onClick = onSubmit,
                    enabled = selectedOption != -1,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = KidPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text("Check Answer ✨", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            } else {
                val isCorrect = selectedOption == content.correctOptionIndex
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isCorrect) KidSuccess.copy(alpha = 0.15f) else KidDanger.copy(alpha = 0.15f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isCorrect) "🌟 ${content.quizExplanation} (+50 Coins!)" else "Nice try! ${content.quizExplanation}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (isCorrect) KidSuccess else KidDanger,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}
