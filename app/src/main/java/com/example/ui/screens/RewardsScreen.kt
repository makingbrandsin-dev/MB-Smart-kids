package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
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
import com.example.data.db.ChildProfile
import com.example.ui.theme.*

data class AvatarOption(
    val id: String,
    val name: String,
    val emoji: String,
    val isUnlocked: Boolean = true
)

val avatarOptions = listOf(
    AvatarOption("boy_1", "Aarav", "👦"),
    AvatarOption("girl_1", "Ananya", "👧"),
    AvatarOption("panda_1", "Panda", "🐼"),
    AvatarOption("robot_1", "Robo", "🤖"),
    AvatarOption("squirrel_1", "Nutty", "🐿️"),
    AvatarOption("fox_1", "Foxy", "🦊")
)

data class BadgeItem(
    val title: String,
    val description: String,
    val emoji: String,
    val isUnlocked: Boolean
)

val badges = listOf(
    BadgeItem("Alphabet Champion", "Completed 5 English Lessons", "🏆", true),
    BadgeItem("Math Wizard", "Counted up to 20 flawlessly", "🧙‍♂️", true),
    BadgeItem("EVS Explorer", "Explored Animals & Nature", "🦁", true),
    BadgeItem("Streak Master", "Maintained 5-Day Learning Streak", "🔥", true),
    BadgeItem("Puzzle Genius", "Cleared 10 Mini Games", "🧩", false),
    BadgeItem("Graduation Legend", "Complete Grade 1 Castle", "👑", false)
)

@Composable
fun RewardsScreen(
    profile: ChildProfile?,
    onSelectAvatar: (String) -> Unit
) {
    val coins = profile?.coins ?: 1250
    val stars = profile?.stars ?: 45
    val currentAvatar = profile?.avatarId ?: "boy_1"

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(KidBackground)
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 90.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Reward Chest & Avatars 🎁",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = KidTextPrimary
            )
        }

        // Stats Summary Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("💰", fontSize = 28.sp)
                        Text("$coins", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFFB45309))
                        Text("Coins", fontSize = 12.sp, color = KidTextSecondary)
                    }

                    Divider(modifier = Modifier.height(40.dp).width(1.dp), color = Color(0xFFE2E8F0))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("⭐", fontSize = 28.sp)
                        Text("$stars", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidPrimary)
                        Text("Stars", fontSize = 12.sp, color = KidTextSecondary)
                    }

                    Divider(modifier = Modifier.height(40.dp).width(1.dp), color = Color(0xFFE2E8F0))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("💎", fontSize = 28.sp)
                        Text("12", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidSecondary)
                        Text("Diamonds", fontSize = 12.sp, color = KidTextSecondary)
                    }
                }
            }
        }

        // Choose Your Avatar
        item {
            Text(
                text = "Choose Your Character Avatar 🎭",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(avatarOptions) { avatar ->
                    val isSelected = currentAvatar == avatar.id
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) KidPrimary.copy(alpha = 0.15f) else Color.White
                        ),
                        modifier = Modifier
                            .size(90.dp)
                            .border(
                                width = if (isSelected) 3.dp else 1.dp,
                                color = if (isSelected) KidPrimary else Color(0xFFE2E8F0),
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { onSelectAvatar(avatar.id) }
                            .testTag("avatar_${avatar.id}")
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(avatar.emoji, fontSize = 36.sp)
                            Text(
                                avatar.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (isSelected) KidPrimary else KidTextPrimary
                            )
                        }
                    }
                }
            }
        }

        // Unlocked Badges
        item {
            Text(
                text = "Badges & Trophies 🏆",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = KidTextPrimary
            )
        }

        items(badges) { badge ->
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (badge.isUnlocked) Color.White else Color(0xFFF1F5F9)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(
                                if (badge.isUnlocked) KidRewardYellow.copy(alpha = 0.3f) else Color.LightGray.copy(alpha = 0.3f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(if (badge.isUnlocked) badge.emoji else "🔒", fontSize = 28.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = badge.title,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = if (badge.isUnlocked) KidTextPrimary else KidTextSecondary
                        )
                        Text(
                            text = badge.description,
                            fontSize = 12.sp,
                            color = KidTextSecondary
                        )
                    }

                    if (badge.isUnlocked) {
                        Text(
                            text = "Unlocked!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = KidSuccess
                        )
                    }
                }
            }
        }

        // Graduation Certificate Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = KidPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("📜 Official CBSE Grade 1 Certificate", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Awarded to ${profile?.name ?: "Aarav"} for completing Grade 1 Modules!",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
