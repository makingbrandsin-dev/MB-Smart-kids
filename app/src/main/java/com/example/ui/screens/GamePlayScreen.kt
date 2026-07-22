package com.example.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.LessonProgress
import com.example.ui.theme.*
import kotlin.random.Random

enum class GameType {
    BALLOON_POP,
    MEMORY_MATCH,
    TRACING,
    SORTING
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamePlayScreen(
    lesson: LessonProgress?,
    onBackClick: () -> Unit,
    onGameComplete: (coins: Int, stars: Int) -> Unit,
    onSpeakText: (String) -> Unit
) {
    var selectedGameType by remember { mutableStateOf(GameType.BALLOON_POP) }
    var score by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Interactive Game Arcade 🎮", fontWeight = FontWeight.Bold, fontSize = 17.sp)
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = KidRewardYellow.copy(alpha = 0.25f),
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text(
                            "Score: $score 🎯",
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            color = Color(0xFFB45309)
                        )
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Game Selector Tabs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                GameType.entries.forEach { type ->
                    val isSelected = selectedGameType == type
                    val label = when(type) {
                        GameType.BALLOON_POP -> "🎈 Pop"
                        GameType.MEMORY_MATCH -> "🃏 Match"
                        GameType.TRACING -> "✏️ Trace"
                        GameType.SORTING -> "📦 Sort"
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) KidPrimary else Color.White,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedGameType = type }
                    ) {
                        Text(
                            text = label,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else KidTextSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 10.dp)
                        )
                    }
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (selectedGameType) {
                    GameType.BALLOON_POP -> BalloonPopGame(onPop = { score += 10; onSpeakText("Pop!") })
                    GameType.MEMORY_MATCH -> MemoryMatchGame(onMatch = { score += 20; onSpeakText("Matched!") })
                    GameType.TRACING -> TracingGame(onTraceComplete = { score += 30; onSpeakText("Great tracing!") })
                    GameType.SORTING -> SortingGame(onSorted = { score += 15; onSpeakText("Correct box!") })
                }
            }

            Button(
                onClick = { onGameComplete(score + 50, 3) },
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KidSuccess),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("claim_game_rewards_button")
            ) {
                Text("Complete Game & Claim +${score + 50} 💰!", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun BalloonPopGame(onPop: () -> Unit) {
    var poppedCount by remember { mutableIntStateOf(0) }
    val letters = listOf("A", "B", "1", "2", "C", "3")

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Tap to Pop Balloon 'A' or '1'! 🎈", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = KidPrimary)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                letters.chunked(3).forEach { group ->
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        group.forEach { letter ->
                            var isPopped by remember { mutableStateOf(false) }
                            val bg = when(letter) {
                                "A" -> KidPrimary
                                "1" -> KidAccentOrange
                                else -> KidSecondary
                            }

                            if (!isPopped) {
                                Box(
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(CircleShape)
                                        .background(bg)
                                        .clickable {
                                            isPopped = true
                                            poppedCount += 1
                                            onPop()
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(letter, fontWeight = FontWeight.Bold, fontSize = 28.sp, color = Color.White)
                                }
                            } else {
                                Box(
                                    modifier = Modifier.size(76.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("💥", fontSize = 32.sp)
                                }
                            }
                        }
                    }
                }
            }

            Text("Balloons Popped: $poppedCount", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = KidTextSecondary)
        }
    }
}

@Composable
fun MemoryMatchGame(onMatch: () -> Unit) {
    val items = remember { mutableStateListOf("🍎", "🍎", "🐶", "🐶", "⭐", "⭐") }
    var flippedIndices by remember { mutableStateOf(setOf<Int>()) }
    var matchedIndices by remember { mutableStateOf(setOf<Int>()) }

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text("Memory Pair Match 🃏", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidPrimary)

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items.chunked(3).forEachIndexed { rowIndex, rowItems ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        rowItems.forEachIndexed { colIndex, symbol ->
                            val index = rowIndex * 3 + colIndex
                            val isFlipped = flippedIndices.contains(index) || matchedIndices.contains(index)

                            Card(
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isFlipped) KidRewardYellow.copy(alpha = 0.3f) else KidPrimary
                                ),
                                modifier = Modifier
                                    .size(80.dp)
                                    .clickable {
                                        if (!isFlipped && flippedIndices.size < 2) {
                                            val newFlipped = flippedIndices + index
                                            flippedIndices = newFlipped
                                            if (newFlipped.size == 2) {
                                                val first = newFlipped.first()
                                                val second = newFlipped.last()
                                                if (items[first] == items[second]) {
                                                    matchedIndices = matchedIndices + first + second
                                                    onMatch()
                                                }
                                                // reset flipped
                                                flippedIndices = emptySet()
                                            }
                                        }
                                    }
                            ) {
                                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (isFlipped) symbol else "❓",
                                        fontSize = 32.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Text("Matches Found: ${matchedIndices.size / 2} / 3", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
fun TracingGame(onTraceComplete: () -> Unit) {
    val pathPoints = remember { mutableStateListOf<Offset>() }

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Trace Letter 'A' ✏️", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidPrimary)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Use your finger to trace over the letter guidelines!", fontSize = 13.sp, color = KidTextSecondary)

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(KidBackground)
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            pathPoints.add(change.position)
                            if (pathPoints.size > 30) {
                                onTraceComplete()
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                // Background Letter Guide
                Text(
                    text = "A",
                    fontSize = 180.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.LightGray.copy(alpha = 0.5f)
                )

                // User Trace Canvas
                Canvas(modifier = Modifier.fillMaxSize()) {
                    if (pathPoints.size > 1) {
                        for (i in 0 until pathPoints.size - 1) {
                            drawLine(
                                color = KidPrimary,
                                start = pathPoints[i],
                                end = pathPoints[i + 1],
                                strokeWidth = 18f
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = { pathPoints.clear() },
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = "Clear")
                Spacer(modifier = Modifier.width(6.dp))
                Text("Clear Drawing")
            }
        }
    }
}

@Composable
fun SortingGame(onSorted: () -> Unit) {
    var sortedCount by remember { mutableIntStateOf(0) }

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Text("Sorting Box Challenge 📦", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = KidPrimary)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SubjectEnglishColor.copy(alpha = 0.2f)),
                    modifier = Modifier
                        .size(110.dp)
                        .clickable { sortedCount += 1; onSorted() }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("🔤", fontSize = 36.sp)
                        Text("Letters Box", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }

                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = SubjectMathColor.copy(alpha = 0.2f)),
                    modifier = Modifier
                        .size(110.dp)
                        .clickable { sortedCount += 1; onSorted() }
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text("🔢", fontSize = 36.sp)
                        Text("Numbers Box", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = KidRewardYellow.copy(alpha = 0.3f),
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Tap the correct box for 'Letter B'! 🍎",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }

            Text("Sorted Items: $sortedCount", fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}
