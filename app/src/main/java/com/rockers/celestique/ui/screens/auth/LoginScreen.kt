package com.rockers.celestique.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.rockers.celestique.data.model.LoginRequest
import com.rockers.celestique.data.remote.RetrofitInstance
import com.rockers.celestique.navigation.Routes
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// 🎨 Violet Theme Colors
private val VioletPrimary = Color(0xFF7C4DFF)
private val VioletSoft = Color(0xFFEDE7F6)
private val VioletDarkText = Color(0xFF2E1A47)

@Composable
fun LoginScreen(navController: NavHostController) {

    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    // State
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    // Animations
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        visible = true
    }

    // Background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White,
                        VioletSoft,
                        Color.White
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Header
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn() + expandVertically()
            ) {

                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Surface(
                        modifier = Modifier.size(80.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = VioletPrimary,
                        shadowElevation = 8.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "C",
                                color = Color.White,
                                style = MaterialTheme.typography.displaySmall
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Welcome Back",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        ),
                        color = VioletDarkText
                    )

                    Text(
                        text = "Sign in to continue your fashion journey",
                        style = MaterialTheme.typography.bodyMedium,
                        color = VioletDarkText.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Login Form
            AnimatedVisibility(
                visible = visible,
                enter = slideInVertically { it / 2 } + fadeIn()
            ) {

                Column(modifier = Modifier.fillMaxWidth()) {

                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            errorMessage = ""
                        },
                        label = { Text("Email Address") },
                        leadingIcon = { Icon(Icons.Default.Email, null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions {
                            focusManager.moveFocus(FocusDirection.Down)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VioletPrimary,
                            focusedLabelColor = VioletPrimary,
                            cursorColor = VioletPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            errorMessage = ""
                        },
                        label = { Text("Password") },
                        leadingIcon = { Icon(Icons.Default.Lock, null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions {
                            focusManager.clearFocus()
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VioletPrimary,
                            focusedLabelColor = VioletPrimary,
                            cursorColor = VioletPrimary
                        )
                    )

                    Box(
                        modifier = Modifier
                            .height(32.dp)
                            .padding(vertical = 4.dp)
                    ) {
                        if (errorMessage.isNotEmpty()) {
                            Text(
                                text = errorMessage,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }

                    val buttonScale by animateFloatAsState(
                        targetValue = if (isLoading) 0.97f else 1f,
                        label = "scale"
                    )

                    Button(
                        onClick = {

                            if (email.isBlank() || password.isBlank()) {
                                errorMessage = "Required fields are empty"
                                return@Button
                            }

                            isLoading = true
                            errorMessage = ""

                            scope.launch {

                                delay(800)

                                /*
                                ❌ ORIGINAL BACKEND LOGIN (TEMP DISABLED)

                                try {
                                    val response = RetrofitInstance.api.login(
                                        LoginRequest(email, password)
                                    )

                                    if (response.isSuccessful) {
                                        navController.navigate(Routes.Home.route) {
                                            popUpTo(Routes.Login.route) { inclusive = true }
                                        }
                                    } else {
                                        errorMessage = response.errorBody()?.string()
                                            ?: "Invalid credentials"
                                    }

                                } catch (e: Exception) {
                                    errorMessage = "Unable to connect to server"
                                }
                                */

                                // ✅ TEMPORARY LOGIN UNTIL SERVER IS FIXED
                                navController.navigate(Routes.Home.route) {
                                    popUpTo(Routes.Login.route) { inclusive = true }
                                }

                                isLoading = false
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .graphicsLayer(
                                scaleX = buttonScale,
                                scaleY = buttonScale
                            ),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VioletPrimary,
                            contentColor = Color.White
                        )
                    ) {

                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = Color.White,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text("Sign In")
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    TextButton(
                        onClick = {
                            navController.navigate(Routes.Register.route)
                        }
                    ) {
                        Text(
                            "Don't have an account? Register",
                            color = VioletPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}