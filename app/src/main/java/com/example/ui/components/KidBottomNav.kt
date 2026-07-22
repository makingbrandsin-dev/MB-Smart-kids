package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

enum class KidTab(val route: String, val label: String, val emoji: String, val activeIcon: ImageVector, val inactiveIcon: ImageVector) {
    HOME("home", "Home", "🏠", Icons.Filled.Home, Icons.Outlined.Home),
    JOURNEY("journey", "Journey", "🗺️", Icons.Filled.Map, Icons.Outlined.Map),
    REWARDS("rewards", "Rewards", "🎁", Icons.Filled.CardGiftcard, Icons.Outlined.CardGiftcard),
    PROFILE("profile", "Profile", "👤", Icons.Filled.Person, Icons.Outlined.Person)
}

@Composable
fun KidBottomNav(
    currentTab: KidTab,
    onTabSelected: (KidTab) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .shadow(12.dp, shape = RoundedCornerShape(28.dp)),
        shape = RoundedCornerShape(28.dp),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            KidTab.entries.forEach { tab ->
                val selected = currentTab == tab
                val activeBg by animateColorAsState(
                    targetValue = if (selected) KidPrimary.copy(alpha = 0.12f) else Color.Transparent,
                    label = "tabBg"
                )
                val iconColor by animateColorAsState(
                    targetValue = if (selected) KidPrimary else KidTextSecondary,
                    label = "tabIcon"
                )

                Row(
                    modifier = Modifier
                        .testTag("nav_tab_${tab.route}")
                        .clip(RoundedCornerShape(20.dp))
                        .background(activeBg)
                        .clickable { onTabSelected(tab) }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = tab.emoji,
                        fontSize = if (selected) 20.sp else 18.sp
                    )
                    if (selected) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = tab.label,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = KidPrimary
                        )
                    }
                }
            }
        }
    }
}
