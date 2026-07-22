package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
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
import com.example.data.db.ChildProfile
import com.example.ui.theme.*

data class SubjectAccuracy(val name: String, val color: Color, val percent: Float)

val subjectAccuracies = listOf(
    SubjectAccuracy("English (Alphabet)", SubjectEnglishColor, 0.85f),
    SubjectAccuracy("Maths (Number Forest)", SubjectMathColor, 0.75f),
    SubjectAccuracy("EVS Safari", SubjectEvsColor, 0.60f),
    SubjectAccuracy("Hindi Village", SubjectHindiColor, 0.50f),
    SubjectAccuracy("GK Island", SubjectGkColor, 0.65f)
)

@Composable
fun ProfileScreen(
    profile: ChildProfile?,
    onParentHubClick: () -> Unit,
    onTeacherHubClick: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(KidBackground)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Child Profile Header Card
        item {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(KidPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👦", fontSize = 42.sp)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = profile?.name ?: "Aarav",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = KidTextPrimary
                    )

                    Text(
                        text = profile?.grade ?: "CBSE Grade 1 Student",
                        fontSize = 13.sp,
                        color = KidTextSecondary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🔥 5 Days", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = KidAccentOrange)
                            Text("Streak", fontSize = 12.sp, color = KidTextSecondary)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("32 Lessons", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = KidPrimary)
                            Text("Completed", fontSize = 12.sp, color = KidTextSecondary)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("85%", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = KidSuccess)
                            Text("Accuracy", fontSize = 12.sp, color = KidTextSecondary)
                        }
                    }
                }
            }
        }

        // Subject Mastery Breakdown
        item {
            Text(
                text = "Subject Mastery Breakdown 📊",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    subjectAccuracies.forEach { item ->
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(item.name, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = KidTextPrimary)
                                Text("${(item.percent * 100).toInt()}%", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = item.color)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            LinearProgressIndicator(
                                progress = { item.percent },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(CircleShape),
                                color = item.color,
                                trackColor = Color(0xFFF1F5F9)
                            )
                        }
                    }
                }
            }
        }

        // Parent & Educator Mode Launchers
        item {
            Text(
                text = "Manage Profile & Portals 🔐",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onParentHubClick() }
                    .testTag("profile_parent_hub")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.SupervisorAccount, contentDescription = null, tint = KidPrimary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Parent Dashboard & Controls", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text("Screen time, homework & reports", fontSize = 12.sp, color = KidTextSecondary)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = KidTextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onTeacherHubClick() }
                    .testTag("profile_teacher_hub")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.School, contentDescription = null, tint = KidAccentOrange)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Teacher & Educator Hub", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text("CBSE Grade 1 Roster & Assignments", fontSize = 12.sp, color = KidTextSecondary)
                    }
                    Icon(Icons.Default.ChevronRight, contentDescription = null, tint = KidTextSecondary)
                }
            }
        }
    }
}
