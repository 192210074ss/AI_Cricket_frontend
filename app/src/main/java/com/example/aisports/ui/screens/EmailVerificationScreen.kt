package com.example.aisports.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.draw.clip
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aisports.ui.theme.*

@Composable
fun EmailVerificationScreen(
    email: String,
    onVerify: (String) -> Unit,
    onResendCode: () -> Unit
) {
    var code by remember { mutableStateOf(List(6) { "" }) }
    var focusedIndex by remember { mutableStateOf(0) }
    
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
            Spacer(modifier = Modifier.height(80.dp))
            
            // Envelope Icon
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        androidx.compose.ui.graphics.Brush.linearGradient(
                            colors = listOf(PrimaryCyan, PrimaryGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text("✉️", fontSize = 60.sp)
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Title
            Text(
                "Verify Your Email",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Instructions
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    "Enter the 6-digit code sent to",
                    fontSize = 16.sp,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    email,
                    fontSize = 16.sp,
                    color = PrimaryCyan,
                    fontWeight = FontWeight.Medium,
                    textDecoration = TextDecoration.Underline
                )
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Code Input Fields
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                repeat(6) { index ->
                    val codeValue = code.getOrNull(index) ?: ""
                    OutlinedTextField(
                        value = codeValue,
                        onValueChange = { value ->
                            if (value.length <= 1 && value.all { it.isDigit() }) {
                                val newCode = code.toMutableList()
                                if (index < newCode.size) {
                                    newCode[index] = value
                                } else {
                                    newCode.add(value)
                                }
                                code = newCode
                                if (value.isNotEmpty() && index < 5) {
                                    focusedIndex = index + 1
                                }
                            }
                        },
                        modifier = Modifier
                            .width(48.dp)
                            .height(64.dp),
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        ),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true,
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = PrimaryCyan,
                            unfocusedIndicatorColor = Color(0xFF334155)
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Resend Code and Skip
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Didn't receive the code? ",
                        fontSize = 14.sp,
                        color = TextMuted
                    )
                    TextButton(onClick = onResendCode) {
                        Text(
                            "Resend Code",
                            fontSize = 14.sp,
                            color = PrimaryCyan,
                            textDecoration = TextDecoration.Underline
                        )
                    }
                }
                
                TextButton(
                    onClick = { onVerify("000000") } // Skip with dummy code
                ) {
                    Text(
                        "Skip verification",
                        fontSize = 14.sp,
                        color = TextMuted
                    )
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Verify Button
            Button(
                onClick = {
                    val verificationCode = code.joinToString("")
                    if (verificationCode.length == 6) {
                        onVerify(verificationCode)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = PrimaryCyan,
                    contentColor = Color.White
                ),
                enabled = code.joinToString("").length == 6
            ) {
                Text(
                    "Verify & Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

