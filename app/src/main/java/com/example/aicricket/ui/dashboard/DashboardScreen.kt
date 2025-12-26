package com.example.aicricket.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(onStartAnalysis: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFE8F5E9)) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Header()
            Spacer(modifier = Modifier.height(16.dp))
            SkillsGrid()
            Spacer(modifier = Modifier.height(16.dp))
            StartAnalysisButton(onClick = onStartAnalysis)
            Spacer(modifier = Modifier.height(24.dp))
            RecentActivities()
            Spacer(modifier = Modifier.height(24.dp))
            Achievements()
        }
    }
}

@Composable
fun Header() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF4CAF50))
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
                Row {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color.White)
                    Spacer(modifier = Modifier.width(16.dp))
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Welcome back!", color = Color.White.copy(alpha = 0.8f))
            Text("Virat Sharma", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            ) {
                Text("87", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
            }
            Text("Overall", color = Color.White.copy(alpha = 0.8f))
            Spacer(modifier = Modifier.height(8.dp))
            Chip(label = "National Rank #24")
        }
    }
}

@Composable
fun SkillsGrid() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SkillCard("Batting", 92, "12 tests", Icons.Filled.SportsCricket, Modifier.weight(1f))
            SkillCard("Bowling", 85, "10 tests", Icons.Filled.Sports, Modifier.weight(1f))
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SkillCard("Fielding", 88, "8 tests", Icons.Filled.Sports, Modifier.weight(1f))
            SkillCard("Fitness", 84, "15 tests", Icons.Filled.FitnessCenter, Modifier.weight(1f))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkillCard(name: String, score: Int, tests: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(imageVector = icon, contentDescription = name, modifier = Modifier.height(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(name, fontWeight = FontWeight.Bold)
            Text("$score", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            LinearProgressIndicator(
                progress = score / 100f,
                modifier = Modifier.fillMaxWidth()
            )
            Text(tests, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun StartAnalysisButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                Text("Start AI Analysis", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Choose your skill to assess", color = Color.White.copy(alpha = 0.8f))
            }
            Icon(Icons.Default.ArrowForward, contentDescription = null, tint = Color.White)
        }
    }
}

@Composable
fun RecentActivities() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        SectionHeader("Recent Activities")
        ActivityItem("Batting - Cover Drive", "Today", "Excellent", "94%", "+5%")
        ActivityItem("Bowling - Fast Ball", "Yesterday", "Good", "88%", "+2%")
        ActivityItem("Fielding - Catching", "2 days ago", "Excellent", "91%", "+8%")
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("View All", color = Color(0xFF4CAF50))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityItem(title: String, date: String, tag: String, score: String, change: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(date, fontSize = 12.sp, color = Color.Gray)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Chip(label = tag, color = if (tag == "Excellent") Color(0xFFDCEDC8) else Color(0xFFC5CAE9))
                Spacer(modifier = Modifier.width(8.dp))
                Column(horizontalAlignment = Alignment.End) {
                    Text(score, fontWeight = FontWeight.Bold)
                    Text(change, color = Color.Green, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun Achievements() {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        SectionHeader("Achievements")
        AchievementItem("Speed Demon", "100+ bowling analyses", true)
        AchievementItem("Perfect Form", "10 consecutive excellent scores", true)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementItem(title: String, description: String, unlocked: Boolean) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Filled.EmojiEvents, contentDescription = "Trophy", tint = Color(0xFFFBC02D))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(description, fontSize = 14.sp)
            }
            Chip(label = if (unlocked) "Unlocked" else "Locked", color = if (unlocked) Color(0xFF4CAF50) else Color.Gray)
        }
    }
}

@Composable
fun Chip(label: String, color: Color = Color.LightGray) {
    Box(
        modifier = Modifier
            .background(color, RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(label, fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(onStartAnalysis = {})
}
