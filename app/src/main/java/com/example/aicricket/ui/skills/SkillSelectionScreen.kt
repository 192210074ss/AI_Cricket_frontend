package com.example.aicricket.ui.skills

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Skill(val name: String, val difficulty: String, val duration: String, val icon: ImageVector)
data class SkillCategory(val name: String, val color: Color, val skills: List<Skill>)

val skillCategories = listOf(
    SkillCategory(
        name = "Batting",
        color = Color(0xFF4CAF50),
        skills = listOf(
            Skill("Pull Shot", "Hard", "2 min", Icons.Filled.Check),
            Skill("Straight Drive", "Easy", "2 min", Icons.Filled.Check),
            Skill("Cut Shot", "Medium", "2 min", Icons.Filled.Check),
            Skill("Hook Shot", "Hard", "2 min", Icons.Filled.Check),
            Skill("Sweep Shot", "Medium", "2 min", Icons.Filled.Check)
        )
    ),
    SkillCategory(
        name = "Bowling",
        color = Color(0xFF2196F3),
        skills = listOf(
            Skill("Fast Ball", "Medium", "2 min", Icons.Filled.Check),
            Skill("Slow Ball", "Easy", "2 min", Icons.Filled.Check),
            Skill("Bouncer", "Hard", "3 min", Icons.Filled.Check),
            Skill("Off Spin", "Medium", "3 min", Icons.Filled.Check),
            Skill("Leg Spin", "Hard", "3 min", Icons.Filled.Check),
            Skill("Slower Ball", "Medium", "3 min", Icons.Filled.Check)
        )
    ),
    SkillCategory(
        name = "Fielding",
        color = Color(0xFF9C27B0),
        skills = listOf(
            Skill("Catching - High Ball", "Medium", "2 min", Icons.Filled.Check),
            Skill("Catching - Ground", "Easy", "2 min", Icons.Filled.Check),
            Skill("Throwing Accuracy", "Medium", "2 min", Icons.Filled.Check),
            Skill("Diving Catch", "Hard", "2 min", Icons.Filled.Check),
            Skill("Direct Hit", "Hard", "2 min", Icons.Filled.Check)
        )
    ),
    SkillCategory(
        name = "Fitness",
        color = Color(0xFFFF9800),
        skills = listOf(
            Skill("Sprint Test", "Easy", "1 min", Icons.Filled.Check),
            Skill("Yo-Yo Test", "Hard", "15 min", Icons.Filled.Check),
            Skill("Agility Test", "Medium", "5 min", Icons.Filled.Check),
            Skill("Vertical Jump", "Easy", "3 min", Icons.Filled._Check),
            Skill("Strength Assessment", "Medium", "10 min", Icons.Filled.Check)
        )
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SkillSelectionScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Cricket Skill") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            skillCategories.forEach { category ->
                item {
                    CategoryHeader(category.name, category.color)
                }
                items(category.skills) {
                    SkillItem(it)
                }
            }
        }
    }
}

@Composable
fun CategoryHeader(name: String, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(color)
            .padding(16.dp)
    ) {
        Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun SkillItem(skill: Skill) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* Handle skill selection */ }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(skill.name, fontWeight = FontWeight.Bold)
            Row {
                Chip(label = skill.difficulty)
                Spacer(modifier = Modifier.width(4.dp))
                Text("• ${skill.duration}", fontSize = 12.sp, color = Color.Gray)
            }
        }
        Icon(skill.icon, contentDescription = skill.name, tint = Color.Gray)
    }
    Divider()
}

@Composable
fun Chip(label: String) {
    Box(
        modifier = Modifier
            .background(Color.LightGray.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(label, fontSize = 12.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun SkillSelectionScreenPreview() {
    SkillSelectionScreen(onBack = {})
}
