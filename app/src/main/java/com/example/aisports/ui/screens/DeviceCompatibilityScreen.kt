package com.example.aisports.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aisports.ui.theme.*

@Composable
fun DeviceCompatibilityScreen(
    onContinue: () -> Unit
) {
    var checksPassed by remember { mutableStateOf(false) }
    
    // Simulate checking device compatibility
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(2000) // Simulate check time
        checksPassed = true
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackgroundDark)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            
            // Phone Icon
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(PrimaryCyan, PrimaryGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("📱", fontSize = 60.sp)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Title
            Text(
                "Device Compatibility Check",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Subtitle
            Text(
                "Verifying your device is ready",
                fontSize = 16.sp,
                color = TextMuted
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Checklist
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                CompatibilityCheckItem(
                    icon = "📷",
                    title = "Camera Access",
                    isChecked = checksPassed
                )
                CompatibilityCheckItem(
                    icon = "💾",
                    title = "Storage Space",
                    isChecked = checksPassed
                )
                CompatibilityCheckItem(
                    icon = "📶",
                    title = "Network Connection",
                    isChecked = checksPassed
                )
                CompatibilityCheckItem(
                    icon = "🔋",
                    title = "Battery Level",
                    isChecked = checksPassed
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Status Message
            if (checksPassed) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF10B981).copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("✓", fontSize = 24.sp, color = PrimaryGreen)
                        Column {
                            Text(
                                "All checks passed!",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextPrimary
                            )
                            Text(
                                "Your device is ready for testing",
                                fontSize = 14.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Continue Button
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryCyan,
                    contentColor = Color.White
                ),
                enabled = checksPassed
            ) {
                Text(
                    "Continue to App",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun CompatibilityCheckItem(
    icon: String,
    title: String,
    isChecked: Boolean
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(icon, fontSize = 24.sp)
                Text(
                    title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary
                )
            }
            
            if (isChecked) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(PrimaryGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text("✓", fontSize = 16.sp, color = Color.White, fontWeight = FontWeight.Bold)
                }
            } else {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = PrimaryCyan,
                    strokeWidth = 2.dp
                )
            }
        }
    }
}

