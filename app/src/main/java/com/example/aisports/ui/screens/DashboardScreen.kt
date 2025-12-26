package com.example.aisports.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aisports.ui.theme.*

@Composable
fun DashboardScreen(
    onModuleClick: (String) -> Unit = {},
    onSessionClick: (String) -> Unit = {}
) {
    // Dynamic data - can be loaded from ViewModel/API later
    var userName by remember { mutableStateOf("Rahul") }
    var userLevel by remember { mutableStateOf(4) }
    var userRole by remember { mutableStateOf("Rising Star • Batsman") }
    var dayStreak by remember { mutableStateOf(12) }
    var avgFormScore by remember { mutableStateOf(84.5) }
    var sessionsCompleted by remember { mutableStateOf(12) }
    var currentXP by remember { mutableStateOf(1250) }
    var totalXP by remember { mutableStateOf(1500) }
    
    val modules = remember {
        listOf(
            ModuleData("Batting", "12 Drills", Icons.Default.Info, 0.75f),
            ModuleData("Bowling", "8 Drills", Icons.Default.ArrowForward, 0.60f),
            ModuleData("Fielding", "15 Drills", Icons.Default.Star, 0.85f),
            ModuleData("Fitness", "6 Tests", Icons.Default.Favorite, 0.50f)
        )
    }
    
    val recentSessions = remember {
        listOf(
            SessionData("Cover Drive Practice", "Today, 10:30 AM", 92),
            SessionData("Yorker Accuracy", "Yesterday, 4:15 PM", 78)
        )
    }
    
    val progressPercentage = (currentXP.toFloat() / totalXP.toFloat()).coerceIn(0f, 1f)
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackgroundDark)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            // Header Section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF1E293B)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("👤", fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                userName,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                color = CardSurface,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    "Lv $userLevel",
                                    fontSize = 11.sp,
                                    color = TextPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = Color(0xFFFFD166),
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                userRole,
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
                
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "$dayStreak",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Day streak",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            
            // Stats Cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    icon = Icons.Default.ArrowForward,
                    value = "$avgFormScore",
                    label = "Avg. Form Score",
                    trend = "+12%",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    icon = Icons.Default.DateRange,
                    value = "$sessionsCompleted",
                    label = "Sessions Completed",
                    badge = "This Week",
                    modifier = Modifier.weight(1f)
                )
            }
            
            Spacer(modifier = Modifier.height(18.dp))
            
            // Season Progress
            SeasonProgressCard(
                currentXP = currentXP,
                totalXP = totalXP,
                progress = progressPercentage
            )
            
            Spacer(modifier = Modifier.height(18.dp))
            
            // Training Modules
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Training Modules",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                TextButton(onClick = {}) {
                    Text("View All", color = TextMuted, fontSize = 14.sp)
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // Modules Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(200.dp)
            ) {
                items(modules) { module ->
                    ModuleCard(
                        module = module,
                        onClick = { onModuleClick(module.title) }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(18.dp))
            
            // Recent Sessions
            Text(
                "Recent Sessions",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            recentSessions.forEach { session ->
                RecentSessionCard(
                    session = session,
                    onClick = { onSessionClick(session.title) }
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
            
            Spacer(modifier = Modifier.height(22.dp))
            
            // Bottom Navigation
            BottomNavBar()
        }
    }
}

@Composable
private fun StatCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    trend: String? = null,
    badge: String? = null,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(AppSurfaceDark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(18.dp))
                }
                if (badge != null) {
                    Surface(
                        color = AppSurfaceDark,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            badge,
                            fontSize = 11.sp,
                            color = TextMuted,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                if (trend != null) {
                    Text(
                        trend,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = PrimaryGreen
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                value,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                label,
                fontSize = 12.sp,
                color = TextMuted
            )
        }
    }
}

@Composable
private fun SeasonProgressCard(
    currentXP: Int,
    totalXP: Int,
    progress: Float
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                "Season Progress",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            // Progress Bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(30.dp))
                    .background(AppSurfaceDark)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(30.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(PrimaryGreen, PrimaryCyan)
                            )
                        )
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "$currentXP / $totalXP XP",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = Color(0xFFFFD166),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "+250",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }
        }
    }
}

@Composable
private fun ModuleCard(
    module: ModuleData,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(AppSurfaceDark),
                contentAlignment = Alignment.Center
            ) {
                Icon(module.icon, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    module.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    module.subtitle,
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun RecentSessionCard(
    session: SessionData,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(AppSurfaceDark),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, tint = TextPrimary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    session.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    session.time,
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "${session.score}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (session.score >= 80) PrimaryGreen else Color(0xFFFFB020)
                )
                Text(
                    "Score",
                    fontSize = 11.sp,
                    color = TextMuted
                )
            }
        }
    }
}

@Composable
private fun BottomNavBar() {
    var selectedIndex by remember { mutableStateOf(0) }
    
    val navItems = listOf(
        NavItem("Home", Icons.Default.Home),
        NavItem("Drills", Icons.Default.DateRange),
        NavItem("Rank", Icons.Default.Star),
        NavItem("Stats", Icons.Default.ArrowForward),
        NavItem("Profile", Icons.Default.Person)
    )
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            navItems.forEachIndexed { index, item ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable { selectedIndex = index }
                ) {
                    Icon(
                        item.icon,
                        contentDescription = item.label,
                        tint = if (index == selectedIndex) PrimaryCyan else TextMuted,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        item.label,
                        fontSize = 12.sp,
                        color = if (index == selectedIndex) PrimaryCyan else TextMuted
                    )
                }
            }
        }
    }
}

// Data classes
data class ModuleData(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val progress: Float
)

data class SessionData(
    val title: String,
    val time: String,
    val score: Int
)

data class NavItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

