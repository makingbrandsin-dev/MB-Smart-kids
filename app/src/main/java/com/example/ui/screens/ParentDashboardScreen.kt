package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ChildProfile
import com.example.data.db.HomeworkItem
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParentDashboardScreen(
    profile: ChildProfile?,
    homeworkList: List<HomeworkItem>,
    onBackClick: () -> Unit,
    onToggleHomework: (Int, Boolean) -> Unit
) {
    var screenTimeLimit by remember { mutableFloatStateOf(60f) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Parent Dashboard & Controls 🔒", fontWeight = FontWeight.Bold, fontSize = 17.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KidBackground)
            )
        },
        containerColor = KidBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Selected Child Overview
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(KidPrimary),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👦", fontSize = 32.sp)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(profile?.name ?: "Aarav", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
                            Text("CBSE Grade 1 Student", fontSize = 12.sp, color = KidTextSecondary)
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = KidSuccess.copy(alpha = 0.15f)
                        ) {
                            Text("Active • 45m Today", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = KidSuccess, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                    }
                }
            }

            // Weekly Analytics Summary
            item {
                Text("Weekly Learning Summary 📈", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("32", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = KidPrimary)
                            Text("Lessons Done", fontSize = 12.sp, color = KidTextSecondary)
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("18", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = KidAccentOrange)
                            Text("Quizzes Cleared", fontSize = 12.sp, color = KidTextSecondary)
                        }
                    }

                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text("85%", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = KidSuccess)
                            Text("Accuracy %", fontSize = 12.sp, color = KidTextSecondary)
                        }
                    }
                }
            }

            // Screen Time & Security Controls
            item {
                Text("Screen Time Controls ⏳", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
                Spacer(modifier = Modifier.height(6.dp))

                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Timer, contentDescription = null, tint = KidPrimary)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Daily Limit:", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                            Text("${screenTimeLimit.toInt()} Minutes / Day", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = KidPrimary)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Slider(
                            value = screenTimeLimit,
                            onValueChange = { screenTimeLimit = it },
                            valueRange = 15f..120f,
                            steps = 6,
                            colors = SliderDefaults.colors(thumbColor = KidPrimary, activeTrackColor = KidPrimary)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Notifications, contentDescription = null, tint = KidAccentOrange)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Daily Progress Push Alerts", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Switch(
                                checked = notificationsEnabled,
                                onCheckedChange = { notificationsEnabled = it },
                                colors = SwitchDefaults.colors(checkedThumbColor = KidPrimary)
                            )
                        }
                    }
                }
            }

            // Homework Assignments
            item {
                Text("Assigned CBSE Homework 📚", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
            }

            items(homeworkList) { item ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = item.isCompleted,
                            onCheckedChange = { onToggleHomework(item.id, item.isCompleted) }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = item.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = if (item.isCompleted) KidTextSecondary else KidTextPrimary
                            )
                            Text(
                                text = "${item.subject} • Due: ${item.dueDate} • By ${item.teacherName}",
                                fontSize = 12.sp,
                                color = KidTextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}
