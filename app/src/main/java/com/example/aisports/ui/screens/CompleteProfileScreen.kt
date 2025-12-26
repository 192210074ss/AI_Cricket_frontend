package com.example.aisports.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aisports.ui.theme.*
import java.util.Calendar

@androidx.compose.material3.ExperimentalMaterial3Api
@Composable
fun CompleteProfileScreen(
    onComplete: (String, String, String, String, String) -> Unit
) {
    var dateOfBirth by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("175") }
    var weight by remember { mutableStateOf("70") }
    // Cricket-only app - dynamically set but fixed value
    val primarySport = remember { "Cricket" }
    var showDatePicker by remember { mutableStateOf(false) }
    
    // Date picker state
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis() - (18L * 365 * 24 * 60 * 60 * 1000) // Default to 18 years ago
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackgroundDark)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Spacer(modifier = Modifier.height(40.dp))
            
            // Header
            Column {
                Text(
                    "Complete Your Profile",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "Help us personalize your experience",
                    fontSize = 16.sp,
                    color = TextMuted
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Date of Birth with working date picker
            Column {
                Text(
                    "Date of Birth",
                    fontSize = 14.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Box(modifier = Modifier.clickable { showDatePicker = true }) {
                    OutlinedTextField(
                        value = dateOfBirth,
                        onValueChange = { },
                        placeholder = { Text("mm/dd/yyyy", color = TextMuted) },
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            Icon(Icons.Default.DateRange, contentDescription = "Select date", tint = TextMuted)
                        },
                        colors = TextFieldDefaults.colors(
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = PrimaryCyan,
                            unfocusedIndicatorColor = Color(0xFF334155),
                            focusedPlaceholderColor = TextMuted,
                            unfocusedPlaceholderColor = TextMuted
                        ),
                        shape = RoundedCornerShape(12.dp),
                        readOnly = true,
                        enabled = false
                    )
                }
                
                // Date Picker Dialog
                if (showDatePicker) {
                    DatePickerDialog(
                        onDismissRequest = { showDatePicker = false },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    datePickerState.selectedDateMillis?.let { millis ->
                                        val calendar = Calendar.getInstance()
                                        calendar.timeInMillis = millis
                                        val month = calendar.get(Calendar.MONTH) + 1
                                        val day = calendar.get(Calendar.DAY_OF_MONTH)
                                        val year = calendar.get(Calendar.YEAR)
                                        dateOfBirth = String.format("%02d/%02d/%04d", month, day, year)
                                    }
                                    showDatePicker = false
                                }
                            ) {
                                Text("OK", color = PrimaryCyan)
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = { showDatePicker = false }
                            ) {
                                Text("Cancel", color = TextMuted)
                            }
                        },
                        colors = DatePickerDefaults.colors(
                            containerColor = CardSurface
                        )
                    ) {
                        DatePicker(state = datePickerState)
                    }
                }
            }
            
            // Gender
            Column {
                Text(
                    "Gender",
                    fontSize = 14.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    GenderButton(
                        text = "Male",
                        isSelected = gender == "Male",
                        onClick = { gender = "Male" },
                        modifier = Modifier.weight(1f)
                    )
                    GenderButton(
                        text = "Female",
                        isSelected = gender == "Female",
                        onClick = { gender = "Female" },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            // Height
            Column {
                Text(
                    "Height (cm)",
                    fontSize = 14.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = height,
                    onValueChange = { if (it.all { char -> char.isDigit() }) height = it },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
            
            // Weight
            Column {
                Text(
                    "Weight (kg)",
                    fontSize = 14.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = weight,
                    onValueChange = { if (it.all { char -> char.isDigit() }) weight = it },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
            
            // Primary Sport - Cricket only (dynamic but fixed)
            Column {
                Text(
                    "Primary Sport",
                    fontSize = 14.sp,
                    color = TextMuted,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = primarySport,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        Icon(Icons.Default.Info, contentDescription = "Cricket", tint = PrimaryCyan)
                    },
                    colors = TextFieldDefaults.colors(
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = PrimaryCyan,
                        unfocusedIndicatorColor = Color(0xFF334155)
                    ),
                    shape = RoundedCornerShape(12.dp),
                    enabled = false
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Complete Profile Button
            Button(
                onClick = {
                    if (dateOfBirth.isNotBlank() && gender.isNotBlank() && 
                        height.isNotBlank() && weight.isNotBlank()) {
                        onComplete(dateOfBirth, gender, height, weight, primarySport)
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
                enabled = dateOfBirth.isNotBlank() && gender.isNotBlank() && 
                         height.isNotBlank() && weight.isNotBlank()
            ) {
                Text(
                    "Complete Profile",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun GenderButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) PrimaryCyan else Color(0xFF1E293B),
            contentColor = if (isSelected) Color.White else TextMuted
        )
    ) {
        Text(
            text,
            fontSize = 16.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

