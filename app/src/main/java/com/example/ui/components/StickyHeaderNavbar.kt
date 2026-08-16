package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.CardMembership
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CyanGlow
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.GamingCardSurface
import com.example.ui.theme.GamingDarkBg
import com.example.ui.theme.GamingSurfaceVariant
import com.example.ui.theme.OrangeFlame
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun StickyHeaderNavbar(
    activeTab: String,
    onTabSelected: (String) -> Unit,
    onOpenLogin: () -> Unit,
    onOpenSupport: () -> Unit,
    isLoggedIn: Boolean = false,
    rewardCoins: Int = 120,
    modifier: Modifier = Modifier
) {
    Surface(
        color = GamingDarkBg.copy(alpha = 0.96f),
        tonalElevation = 8.dp,
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.Transparent, Color(0x3300E5FF))
                ),
                shape = androidx.compose.ui.graphics.RectangleShape
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            // Main Branding Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Logo & Name
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onTabSelected("home") }
                        .padding(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(CyanNeon, OrangeFlame)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Diamond,
                            contentDescription = "BD TOPUP Logo",
                            tint = Color.Black,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "BD ",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = TextPrimary,
                                    letterSpacing = 1.sp
                                )
                            )
                            Text(
                                text = "TOPUP",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = CyanNeon,
                                    letterSpacing = 1.sp
                                )
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF10B981))
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "BANGLADESH #1 OFFICIAL",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = TextSecondary
                                )
                            )
                        }
                    }
                }

                // Action icons (Support & Login)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // 24/7 Support Icon Button
                    IconButton(
                        onClick = onOpenSupport,
                        modifier = Modifier
                            .testTag("support_button")
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(GamingSurfaceVariant)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Headphones,
                            contentDescription = "24/7 Support Hotline",
                            tint = CyanNeon,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Login / Profile Pill Button
                    Row(
                        modifier = Modifier
                            .testTag("nav_login_button")
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                if (isLoggedIn) Brush.horizontalGradient(
                                    listOf(Color(0xFF1E293B), Color(0xFF0F172A))
                                ) else Brush.horizontalGradient(
                                    listOf(OrangeFlame, Color(0xFFD84315))
                                )
                            )
                            .border(
                                width = 1.dp,
                                color = if (isLoggedIn) CyanNeon.copy(alpha = 0.5f) else Color.Transparent,
                                shape = RoundedCornerShape(20.dp)
                            )
                            .clickable { onOpenLogin() }
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (isLoggedIn) Icons.Default.Verified else Icons.Default.AccountCircle,
                            contentDescription = "Login or Account Profile",
                            tint = if (isLoggedIn) CyanNeon else Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isLoggedIn) "$rewardCoins 🪙" else "Login",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 12.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.size(8.dp))

            // Sticky Navigation Tabs
            val scrollState = rememberScrollState()
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavTabItem(
                    title = "Home",
                    icon = Icons.Default.Home,
                    isSelected = activeTab == "home",
                    onClick = { onTabSelected("home") },
                    tag = "nav_tab_home"
                )
                NavTabItem(
                    title = "Free Fire",
                    icon = Icons.Default.Diamond,
                    isSelected = activeTab == "diamonds",
                    onClick = { onTabSelected("diamonds") },
                    tag = "nav_tab_diamonds"
                )
                NavTabItem(
                    title = "Weekly/Monthly",
                    icon = Icons.Default.CardMembership,
                    isSelected = activeTab == "membership",
                    onClick = { onTabSelected("membership") },
                    tag = "nav_tab_membership"
                )
                NavTabItem(
                    title = "Orders",
                    icon = Icons.Default.ReceiptLong,
                    isSelected = activeTab == "orders",
                    onClick = { onTabSelected("orders") },
                    tag = "nav_tab_orders"
                )
                NavTabItem(
                    title = "Account",
                    icon = Icons.Default.AccountCircle,
                    isSelected = activeTab == "profile",
                    onClick = { onTabSelected("profile") },
                    tag = "nav_tab_profile"
                )
            }
        }
    }
}

@Composable
private fun NavTabItem(
    title: String,
    icon: ImageVector,
    isSelected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) CyanNeon.copy(alpha = 0.16f) else GamingSurfaceVariant.copy(alpha = 0.6f),
        label = "tab_bg"
    )
    val contentColor by animateColorAsState(
        targetValue = if (isSelected) CyanNeon else TextSecondary,
        label = "tab_color"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) CyanNeon else Color.Transparent,
        label = "tab_border"
    )

    Row(
        modifier = Modifier
            .testTag(tag)
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = contentColor,
            modifier = Modifier.size(15.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = contentColor,
                fontSize = 12.sp
            )
        )
    }
}
