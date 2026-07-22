package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.LessonProgress
import com.example.ui.theme.*

data class WorldZone(
    val id: String,
    val name: String,
    val emoji: String,
    val description: String,
    val gradient: List<Color>,
    val isUnlocked: Boolean = true
)

val worldZones = listOf(
    WorldZone("english", "Alphabet Kingdom", "🏰🔤", "Learn A-Z, Phonics & Story Time", listOf(Color(0xFF6366F1), Color(0xFF818CF8))),
    WorldZone("maths", "Number Forest", "🌲🔢", "Counting 1-20, Addition & Shapes", listOf(Color(0xFF0284C7), Color(0xFF38BDF8))),
    WorldZone("evs", "EVS Safari", "🦁🌿", "My Body, Animals & Plants", listOf(Color(0xFF16A34A), Color(0xFF4ADE80))),
    WorldZone("hindi", "Hindi Village", "🇮🇳🛖", "Swar & Vyanjan (अ से ज्ञ)", listOf(Color(0xFFEA580C), Color(0xFFFB923C))),
    WorldZone("telugu", "Telugu Bhasha", "🌺🇮🇳", "Achulu, Hallulu & Words (అచ్చులు, హల్లులు)", listOf(Color(0xFFD97706), Color(0xFFFBBF24))),
    WorldZone("gk", "GK Island", "🏝️☀️", "Seasons, Weather & India Symbols", listOf(Color(0xFF9333EA), Color(0xFFA78BFA))),
    WorldZone("creative", "Creative Studio", "🎨🌈", "Coloring Rainbows & Fun Art", listOf(Color(0xFFDB2777), Color(0xFFF472B6))),
    WorldZone("ocean", "Ocean World", "🐬🌊", "Undersea Creatures & Water Life", listOf(Color(0xFF0284C7), Color(0xFF06B6D4))),
    WorldZone("space", "Space Adventure", "🚀🪐", "Planets, Stars & Moon Science", listOf(Color(0xFF312E81), Color(0xFF4338CA))),
    WorldZone("castle", "Graduation Castle", "👑🎓", "Final CBSE Grade 1 Master Quiz", listOf(Color(0xFFB45309), Color(0xFFFACC15)))
)

@Composable
fun JourneyMapScreen(
    lessons: List<LessonProgress>,
    onSelectZone: (String) -> Unit,
    onLessonClick: (LessonProgress) -> Unit
) {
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
                text = "CBSE Grade 1 World Map 🗺️",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = KidTextPrimary
            )
            Text(
                text = "Tap any kingdom to explore interactive story lessons & games!",
                fontSize = 13.sp,
                color = KidTextSecondary
            )
        }

        items(worldZones) { zone ->
            val zoneLessons = lessons.filter { it.subjectId == zone.id }
            val completedCount = zoneLessons.count { it.isCompleted }
            val totalCount = maxOf(zoneLessons.size, 1)

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectZone(zone.id) }
                    .testTag("world_zone_${zone.id}")
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.horizontalGradient(colors = zone.gradient),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.25f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(zone.emoji, fontSize = 36.sp)
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = zone.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = zone.description,
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Progress indicator
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LinearProgressIndicator(
                                    progress = { if (zoneLessons.isNotEmpty()) completedCount.toFloat() / totalCount else 0.5f },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(8.dp)
                                        .clip(CircleShape),
                                    color = KidRewardYellow,
                                    trackColor = Color.White.copy(alpha = 0.3f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "$completedCount/$totalCount",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = Color.White
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentAlignment = Alignment.Center
                        ) {
                            if (completedCount == totalCount && totalCount > 0) {
                                Icon(Icons.Default.Check, contentDescription = "Completed", tint = KidSuccess)
                            } else {
                                Icon(Icons.Default.Star, contentDescription = "Open", tint = KidPrimary)
                            }
                        }
                    }
                }
            }
        }
    }
}
