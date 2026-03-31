package com.example.week_9mfa

import androidx.compose.runtime.*

@Composable
fun BiometricMFAApp() {
    var isPasswordValid by remember { mutableStateOf(false) }
    var isAuthenticated by remember { mutableStateOf(false) }

    when {
        !isPasswordValid -> MockLoginScreen {
            isPasswordValid = true
        }

        !isAuthenticated -> BiometricPromptScreen {
            isAuthenticated = true
        }

        else -> AuthenticatedContent()
    }
}