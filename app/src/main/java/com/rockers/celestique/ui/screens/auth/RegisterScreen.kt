package com.rockers.celestique.ui.screens.auth

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rockers.celestique.data.model.RegisterRequest
import com.rockers.celestique.data.remote.RetrofitInstance
import com.rockers.celestique.navigation.Routes
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private val VioletPrimary = Color(0xFF7C4DFF)
private val VioletDarkText = Color(0xFF2E1A47)
private val BorderIdle = Color(0xFFD0C8E8)

@Composable
fun RegisterScreen(navController: NavHostController) {

    val scope = rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(300)
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color.White, Color(0xFFF3EEFF), Color.White)
                )
            )
    ) {

        Box(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.TopCenter)
                .offset(y = 90.dp)
                .background(
                    Brush.radialGradient(
                        listOf(
                            VioletPrimary.copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    )
                )
                .blur(70.dp)
        )

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn() + scaleIn(initialScale = 0.96f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "Create Account",
                    style = MaterialTheme.typography.headlineLarge,
                    color = VioletDarkText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Join Celestique AI Fashion",
                    style = MaterialTheme.typography.bodyMedium,
                    color = VioletDarkText.copy(alpha = 0.7f)
                )

                Spacer(modifier = Modifier.height(40.dp))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White,
                    tonalElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {

                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            placeholder = { Text("Full Name") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = outlinedFieldColors()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            placeholder = { Text("Email Address") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = outlinedFieldColors()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            placeholder = { Text("Password") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = outlinedFieldColors()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        OutlinedTextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            placeholder = { Text("Confirm Password") },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = outlinedFieldColors()
                        )

                        if (errorMessage.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = errorMessage,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                when {
                                    name.isEmpty() || email.isEmpty()
                                            || password.isEmpty() || confirmPassword.isEmpty() -> {
                                        errorMessage = "All fields are required"
                                        return@Button
                                    }

                                    password != confirmPassword -> {
                                        errorMessage = "Passwords do not match"
                                        return@Button
                                    }
                                }

                                isLoading = true
                                errorMessage = ""

                                scope.launch {
                                    try {
                                        val response = RetrofitInstance.api.register(
                                            RegisterRequest(name, email, password)
                                        )

                                        if (response.isSuccessful) {
                                            navController.navigate(Routes.Login.route) {
                                                popUpTo(Routes.Register.route) { inclusive = true }
                                            }
                                        } else {
                                            errorMessage = response.errorBody()?.string()
                                                ?: "Registration failed"
                                        }

                                    } catch (e: Exception) {
                                        errorMessage = "Unable to connect to server"
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = VioletPrimary,
                                contentColor = Color.White
                            )
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(22.dp),
                                    color = Color.White,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Text("Create Account")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                TextButton(onClick = { navController.popBackStack() }) {
                    Text(
                        "Already have an account? Login",
                        color = VioletDarkText.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
private fun outlinedFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = VioletPrimary,
        unfocusedBorderColor = BorderIdle,
        focusedPlaceholderColor = VioletDarkText.copy(alpha = 0.5f),
        unfocusedPlaceholderColor = VioletDarkText.copy(alpha = 0.5f),
        cursorColor = VioletPrimary
    )
