package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ChildProfile
import com.example.ui.theme.*

@Composable
fun KidTopBar(
    profile: ChildProfile?,
    onAiTutorClick: () -> Unit,
    onSpeakClick: () -> Unit
) {
    val coins = profile?.coins ?: 1250
    val stars = profile?.stars ?: 45
    val streak = profile?.streakDays ?: 5

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding(),
        color = KidBackground
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Child Avatar + Name
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(KidPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Text("👦", fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = profile?.name ?: "Aarav",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = KidTextPrimary
                    )
                    Text(
                        text = "Grade 1",
                        fontSize = 11.sp,
                        color = KidTextSecondary
                    )
                }
            }

            // Stat Chips (Coins, Stars, Streak)
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Streak
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = KidAccentOrange.copy(alpha = 0.15f),
                    modifier = Modifier.clip(RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔥", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            "$streak",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = KidAccentOrange
                        )
                    }
                }

                // Coins
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = KidRewardYellow.copy(alpha = 0.25f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("💰", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            "$coins",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFFB45309)
                        )
                    }
                }

                // Stars
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = KidSecondary.copy(alpha = 0.2f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⭐", fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            "$stars",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = KidPrimary
                        )
                    }
                }

                // AI Tutor Quick Launch Button
                IconButton(
                    onClick = onAiTutorClick,
                    modifier = Modifier
                        .testTag("ai_tutor_button")
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(KidPrimary)
                ) {
                    Icon(
                        Icons.Default.AutoAwesome,
                        contentDescription = "AI Tutor",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
