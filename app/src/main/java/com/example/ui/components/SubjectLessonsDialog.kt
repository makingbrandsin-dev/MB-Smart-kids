package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.db.LessonProgress
import com.example.ui.theme.*

@Composable
fun SubjectLessonsDialog(
    subjectName: String,
    subjectEmoji: String,
    lessons: List<LessonProgress>,
    onDismiss: () -> Unit,
    onSelectLesson: (LessonProgress) -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.82f)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(KidPrimary.copy(alpha = 0.15f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(subjectEmoji, fontSize = 28.sp)
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = subjectName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = KidTextPrimary
                            )
                            Text(
                                text = "${lessons.size} CBSE Grade 1 Lessons",
                                fontSize = 12.sp,
                                color = KidTextSecondary
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(KidBackground)
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = KidTextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lessons List
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    itemsIndexed(lessons) { index, lesson ->
                        val isUnlocked = lesson.isUnlocked
                        val isCompleted = lesson.isCompleted

                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCompleted) KidSuccess.copy(alpha = 0.08f) else KidBackground
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = isUnlocked) {
                                    onSelectLesson(lesson)
                                }
                                .testTag("subject_dialog_lesson_$index")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isCompleted) KidSuccess
                                            else if (isUnlocked) KidPrimary
                                            else Color.LightGray
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isCompleted) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = "Done", tint = Color.White)
                                    } else if (isUnlocked) {
                                        Text("${index + 1}", fontWeight = FontWeight.Bold, color = Color.White)
                                    } else {
                                        Icon(Icons.Default.Lock, contentDescription = "Locked", tint = Color.White)
                                    }
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lesson.lessonTitle,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = if (isUnlocked) KidTextPrimary else KidTextSecondary
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        if (isCompleted) {
                                            Text("Completed • ", fontSize = 12.sp, color = KidSuccess, fontWeight = FontWeight.Bold)
                                            repeat(lesson.starsEarned) {
                                                Icon(
                                                    Icons.Default.Star,
                                                    contentDescription = "Star",
                                                    tint = KidRewardYellow,
                                                    modifier = Modifier.size(14.dp)
                                                )
                                            }
                                        } else if (isUnlocked) {
                                            Text("Ready to Play", fontSize = 12.sp, color = KidPrimary)
                                        } else {
                                            Text("Complete previous lesson", fontSize = 12.sp, color = KidTextSecondary)
                                        }
                                    }
                                }

                                if (isUnlocked) {
                                    Button(
                                        onClick = { onSelectLesson(lesson) },
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (isCompleted) KidSecondary else KidPrimary
                                        ),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            if (isCompleted) "Review" else "Start",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
