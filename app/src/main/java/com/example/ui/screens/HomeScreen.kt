package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SupervisorAccount
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.LessonProgress
import com.example.ui.components.MascotBanner
import com.example.ui.theme.*

data class SubjectInfo(
    val id: String,
    val title: String,
    val cbseTopic: String,
    val emoji: String,
    val color: Color,
    val totalLessons: Int
)

val cbseSubjects = listOf(
    SubjectInfo("english", "Alphabet Kingdom", "English • 8 Lessons", "🔤", SubjectEnglishColor, 8),
    SubjectInfo("maths", "Number Forest", "Maths • 8 Lessons", "🔢", SubjectMathColor, 8),
    SubjectInfo("evs", "EVS Safari", "Science • 7 Lessons", "🦁", SubjectEvsColor, 7),
    SubjectInfo("hindi", "Hindi Village", "Hindi • 6 Lessons", "🇮🇳", SubjectHindiColor, 6),
    SubjectInfo("telugu", "Telugu Bhasha", "Telugu • 6 Lessons", "🌺", Color(0xFFD97706), 6),
    SubjectInfo("gk", "GK Island", "Knowledge • 5 Lessons", "🏝️", SubjectGkColor, 5),
    SubjectInfo("creative", "Creative Studio", "Drawing • 3 Lessons", "🎨", SubjectCreativeColor, 3),
    SubjectInfo("ocean", "Ocean World", "Marine • 3 Lessons", "🐬", Color(0xFF0284C7), 3),
    SubjectInfo("space", "Space Adventure", "Cosmic • 3 Lessons", "🚀", Color(0xFF312E81), 3),
    SubjectInfo("castle", "Graduation Castle", "Master • 2 Lessons", "👑", Color(0xFFB45309), 2)
)

@Composable
fun HomeScreen(
    lessons: List<LessonProgress>,
    onSubjectClick: (String) -> Unit,
    onLessonClick: (LessonProgress) -> Unit,
    onAiTutorClick: () -> Unit,
    onParentDashboardClick: () -> Unit,
    onTeacherDashboardClick: () -> Unit,
    onSpeakText: (String) -> Unit
) {
    val activeLesson = lessons.find { it.isUnlocked && !it.isCompleted } ?: lessons.firstOrNull()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(KidBackground)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(8.dp))
            MascotBanner(
                message = "Squeak! Hi Aarav! Ready for your Grade 1 adventure? 44 exciting lessons await you across all 10 subjects, including Telugu! 🐿️",
                onSpeakClick = {
                    onSpeakText("Squeak! Hi Aarav! Ready for your Grade 1 adventure? 44 exciting lessons await you across all 10 subjects, including Telugu!")
                },
                onMascotClick = onAiTutorClick
            )
        }

        // Daily Challenge Banner
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = KidSecondary.copy(alpha = 0.15f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("daily_challenge_card")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(KidSecondary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎯", fontSize = 28.sp)
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Daily Challenge",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = KidPrimary
                        )
                        Text(
                            "Pop 5 Letter Balloons in Alphabet Kingdom!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = KidTextPrimary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("Reward: +50 💰 +2 ⭐", fontSize = 12.sp, color = KidAccentOrange, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Continue Learning Card
        if (activeLesson != null) {
            item {
                Text(
                    text = "Continue Learning 🚀",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = KidTextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onLessonClick(activeLesson) }
                        .testTag("continue_learning_card")
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(KidPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("⭐", fontSize = 30.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = activeLesson.subjectName.uppercase(),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = KidPrimary
                            )
                            Text(
                                text = activeLesson.lessonTitle,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = KidTextPrimary
                            )
                            Text(
                                text = "CBSE Grade 1 Interactive Lesson",
                                fontSize = 12.sp,
                                color = KidTextSecondary
                            )
                        }

                        IconButton(
                            onClick = { onLessonClick(activeLesson) },
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(KidSuccess)
                        ) {
                            Icon(
                                Icons.Default.PlayArrow,
                                contentDescription = "Play Lesson",
                                tint = Color.White
                            )
                        }
                    }
                }
            }
        }

        // CBSE Subjects Grid/Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "CBSE Grade 1 Subjects (44 Lessons) 📚",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = KidTextPrimary
                )
            }
        }

        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                cbseSubjects.chunked(2).forEach { rowSubjects ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowSubjects.forEach { subject ->
                            val subjectLessons = lessons.filter { it.subjectId == subject.id }
                            val completed = subjectLessons.count { it.isCompleted }

                            Card(
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = subject.color.copy(alpha = 0.15f)),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onSubjectClick(subject.id) }
                                    .testTag("subject_card_${subject.id}")
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(subject.emoji, fontSize = 32.sp)
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(subject.color),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                Icons.Default.PlayArrow,
                                                contentDescription = "Open",
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = subject.title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = KidTextPrimary
                                    )
                                    Text(
                                        text = "${subject.cbseTopic} • $completed/${subject.totalLessons}",
                                        fontSize = 11.sp,
                                        color = KidTextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Quick Portals (Parent & Teacher Dashboards)
        item {
            Text(
                text = "Adult & Educator Portals 🔒",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onParentDashboardClick() }
                        .testTag("parent_portal_button")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.SupervisorAccount,
                            contentDescription = "Parent Dashboard",
                            tint = KidPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Parent Hub", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Reports & Controls", fontSize = 11.sp, color = KidTextSecondary)
                        }
                    }
                }

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onTeacherDashboardClick() }
                        .testTag("teacher_portal_button")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.School,
                            contentDescription = "Teacher Dashboard",
                            tint = KidAccentOrange,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Teacher Hub", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Class Roster", fontSize = 11.sp, color = KidTextSecondary)
                        }
                    }
                }
            }
        }
    }
}
