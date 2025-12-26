package com.example.aisports.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
fun WelcomeScreen(
    onGetStarted: () -> Unit,
    onSignIn: () -> Unit
) {
    // background gradient for depth
    val bg = Brush.verticalGradient(
        listOf(AppBackgroundDark, AppSurfaceDark)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Top badge + title
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(PrimaryGreen, PrimaryCyan))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("AI", color = Color.Black, fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.width(12.dp))

                Column {
                    Text("AI Sports", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                    Text("Cricket performance suite", color = TextMuted, fontSize = 12.sp)
                }
            }

            // Hero content
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Train. Record. Improve.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary
                )

                Text(
                    "Use mobile camera + smart AI to analyze batting, bowling, fielding and fitness.",
                    color = TextMuted,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(6.dp))

                // preview card with subtle glow
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp),
                    colors = CardDefaults.cardColors(containerColor = CardSurface),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize().padding(14.dp)) {
                        Column(modifier = Modifier.align(Alignment.TopStart)) {
                            Text("Quick Demo", color = TextMuted, fontSize = 12.sp)
                            Text("Bowling line & length", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                        }

                        // small stat chips bottom-left
                        Row(modifier = Modifier.align(Alignment.BottomStart), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ChipSmall("AI Ready")
                            ChipSmall("Video Capture")
                            ChipSmall("Offline Mode")
                        }
                    }
                }
            }

            // Action buttons
            Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = onGetStarted,
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen, contentColor = Color.Black)
                ) {
                    Text("Get Started", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                }

                OutlinedButton(
                    onClick = onSignIn,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(999.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextMuted)
                ) {
                    Text("Continue with Google or Sign in", fontSize = 14.sp)
                }

                Text(
                    "By continuing you accept Terms & Privacy",
                    color = TextMuted,
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Composable
private fun ChipSmall(text: String) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0x113B82F6))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(text, color = TextPrimary, fontSize = 12.sp)
    }
}
