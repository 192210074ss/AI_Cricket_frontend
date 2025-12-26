package com.example.aisports.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.aisports.ui.screens.*
import com.example.aisports.viewmodel.AuthViewModel

@androidx.compose.material3.ExperimentalMaterial3Api
@Composable
fun AppNavigation(navController: NavHostController) {
    val authViewModel: AuthViewModel = viewModel()
    val authState by authViewModel.authState.collectAsState()
    
    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(
                onGetStarted = {
                    navController.navigate("onboarding1")
                },
                onSignIn = {
                    navController.navigate("create_account")
                }
            )
        }
        
        composable("onboarding1") {
            OnboardingScreen1(
                onContinue = {
                    navController.navigate("onboarding2")
                },
                onSkip = {
                    navController.navigate("create_account")
                },
                currentPage = 1,
                totalPages = 3
            )
        }
        
        composable("onboarding2") {
            OnboardingScreen2(
                onContinue = {
                    navController.navigate("onboarding3")
                },
                onSkip = {
                    navController.navigate("create_account")
                },
                currentPage = 2,
                totalPages = 3
            )
        }
        
        composable("onboarding3") {
            OnboardingScreen3(
                onGetStarted = {
                    navController.navigate("create_account")
                },
                onSignIn = {
                    navController.navigate("create_account")
                },
                currentPage = 3,
                totalPages = 3
            )
        }
        
        composable("create_account") {
            CreateAccountScreen(
                onCreateAccount = { name, email, phone, password ->
                    authViewModel.createUser(name, email, phone, password)
                },
                onGoogleSignIn = {
                    // Skip to email verification for Google sign in
                    navController.navigate("email_verification/user@google.com")
                },
                onSignIn = {
                    // Navigate to email verification (can add separate sign in screen later)
                    navController.navigate("email_verification/user@example.com")
                },
                authState = authState,
                onNavigateToEmailVerification = { email ->
                    navController.navigate("email_verification/$email") {
                        popUpTo("create_account") { inclusive = false }
                    }
                }
            )
        }
        
        composable("email_verification/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            EmailVerificationScreen(
                email = email,
                onVerify = { code ->
                    // TODO: Verify code with backend
                    navController.navigate("complete_profile") {
                        popUpTo("create_account") { inclusive = true }
                    }
                },
                onResendCode = {
                    // TODO: Resend verification code
                }
            )
        }
        
        composable("complete_profile") {
            CompleteProfileScreen(
                onComplete = { dob, gender, height, weight, sport ->
                    // TODO: Save profile data to backend
                    navController.navigate("profile_complete") {
                        popUpTo("welcome") { inclusive = true }
                    }
                }
            )
        }
        
        composable("profile_complete") {
            ProfileCompleteScreen(
                onContinue = {
                    navController.navigate("device_compatibility")
                }
            )
        }
        
        composable("device_compatibility") {
            DeviceCompatibilityScreen(
                onContinue = {
                    // Navigate to Dashboard after device check
                    navController.navigate("dashboard") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable("dashboard") {
            DashboardScreen(
                onModuleClick = { moduleName ->
                    // Navigate to drills or specific module screen
                    when (moduleName) {
                        "Batting" -> {
                            // TODO: Navigate to batting drills
                        }
                        "Bowling" -> {
                            // TODO: Navigate to bowling drills
                        }
                        "Fielding" -> {
                            // TODO: Navigate to fielding drills
                        }
                        "Fitness" -> {
                            // TODO: Navigate to fitness tests
                        }
                    }
                },
                onSessionClick = { sessionName ->
                    // TODO: Navigate to session details
                }
            )
        }
    }
}

