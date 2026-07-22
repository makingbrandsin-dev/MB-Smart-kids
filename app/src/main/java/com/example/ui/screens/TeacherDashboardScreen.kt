package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.School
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
import com.example.ui.theme.*

data class StudentInfo(
    val id: String,
    val name: String,
    val rollNo: Int,
    val emoji: String,
    var isPresent: Boolean = true,
    val stars: Int = 45
)

val defaultStudents = listOf(
    StudentInfo("s1", "Aarav Sharma", 1, "👦", true, 45),
    StudentInfo("s2", "Ananya Verma", 2, "👧", true, 52),
    StudentInfo("s3", "Kabir Gupta", 3, "👦", false, 38),
    StudentInfo("s4", "Diya Patel", 4, "👧", true, 60),
    StudentInfo("s5", "Rohan Singh", 5, "👦", true, 40)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeacherDashboardScreen(
    onBackClick: () -> Unit,
    onAssignHomework: (title: String, subject: String) -> Unit
) {
    val students = remember { mutableStateListOf(*defaultStudents.toTypedArray()) }
    var showAssignDialog by remember { mutableStateOf(false) }
    var newTitle by remember { mutableStateOf("") }
    var newSubject by remember { mutableStateOf("English") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Teacher & Educator Hub 🏫", fontWeight = FontWeight.Bold, fontSize = 17.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = KidBackground)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showAssignDialog = true },
                icon = { Icon(Icons.Default.Add, contentDescription = "Assign Homework") },
                text = { Text("Assign CBSE Homework", fontWeight = FontWeight.Bold) },
                containerColor = KidPrimary,
                contentColor = Color.White
            )
        },
        containerColor = KidBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 90.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Teacher Header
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
                                .background(KidAccentOrange),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.School, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text("Mrs. Sharma", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
                            Text("Class Teacher • CBSE Grade 1-A", fontSize = 12.sp, color = KidTextSecondary)
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = KidPrimary.copy(alpha = 0.15f)
                        ) {
                            Text("5 Students", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = KidPrimary, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                        }
                    }
                }
            }

            // Attendance Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Daily Class Attendance 📋", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidTextPrimary)
                    Text(
                        "${students.count { it.isPresent }}/${students.size} Present",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = KidSuccess
                    )
                }
            }

            items(students) { student ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(student.emoji, fontSize = 28.sp)

                        Spacer(modifier = Modifier.width(12.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(student.name, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = KidTextPrimary)
                            Text("Roll No: ${student.rollNo} • ⭐ ${student.stars} Stars", fontSize = 12.sp, color = KidTextSecondary)
                        }

                        FilterChip(
                            selected = student.isPresent,
                            onClick = {
                                val idx = students.indexOf(student)
                                if (idx != -1) {
                                    students[idx] = student.copy(isPresent = !student.isPresent)
                                }
                            },
                            label = { Text(if (student.isPresent) "Present" else "Absent", fontWeight = FontWeight.Bold) },
                            leadingIcon = {
                                if (student.isPresent) Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                            }
                        )
                    }
                }
            }
        }
    }

    if (showAssignDialog) {
        AlertDialog(
            onDismissRequest = { showAssignDialog = false },
            title = { Text("Assign CBSE Homework 📝", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = newTitle,
                        onValueChange = { newTitle = it },
                        label = { Text("Homework Title") },
                        placeholder = { Text("e.g. Practice Phonics sounds A-E") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newSubject,
                        onValueChange = { newSubject = it },
                        label = { Text("Subject") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newTitle.isNotBlank()) {
                            onAssignHomework(newTitle, newSubject)
                            newTitle = ""
                            showAssignDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = KidPrimary)
                ) {
                    Text("Publish Homework")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAssignDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
