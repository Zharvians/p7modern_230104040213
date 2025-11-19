package id.antasari.p7modern_230104040213.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import id.antasari.p7modern_230104040213.ui.components.AppTextField
import id.antasari.p7modern_230104040213.ui.components.PrimaryButton
import id.antasari.p7modern_230104040213.ui.theme.GoldPrimary
import id.antasari.p7modern_230104040213.ui.theme.TextGray
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ---------------------------------------------------------
//  LOGIN SCREEN — FIXED VERSION
// ---------------------------------------------------------

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    // rename Animatable to avoid name clash with fadeIn() function
    val alphaAnim = remember { Animatable(0f) }

    // coroutine scope for button actions
    val scope = rememberCoroutineScope()

    // Fade-in animation for entire screen
    LaunchedEffect(Unit) {
        alphaAnim.animateTo(1f, animationSpec = tween(700))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp)
            .graphicsLayer { alpha = alphaAnim.value } // use renamed anim
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ---------------------------------------------------------
            // TITLE + SUBTITLE
            // ---------------------------------------------------------

            LoginTitle()

            Spacer(modifier = Modifier.height(32.dp))

            // ---------------------------------------------------------
            // EMAIL FIELD
            // ---------------------------------------------------------

            AppTextField(
                value = email,
                onValueChange = {
                    email = it
                    if (errorMessage.isNotEmpty()) errorMessage = ""
                },
                placeholder = "Email",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ---------------------------------------------------------
            // PASSWORD FIELD (with visibility toggle)
            // ---------------------------------------------------------

            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    if (errorMessage.isNotEmpty()) errorMessage = ""
                },
                placeholder = { Text("Password", color = TextGray) },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                textStyle = MaterialTheme.typography.bodyLarge,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GoldPrimary,
                    unfocusedBorderColor = TextGray,
                    cursorColor = GoldPrimary
                ),
                visualTransformation = if (passwordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.VisibilityOff
                            else Icons.Default.Visibility,
                            contentDescription = null,
                            tint = GoldPrimary
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ---------------------------------------------------------
            // ERROR MESSAGE APPEAR WITH ANIMATION
            // ---------------------------------------------------------

            AnimatedVisibility(
                visible = errorMessage.isNotEmpty(),
                enter = enterFade() + slideInVertically(),
                exit = exitFade() + slideOutVertically()
            ) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // ---------------------------------------------------------
            // LOGIN BUTTON (with loading state)
            // ---------------------------------------------------------

            PrimaryButton(
                text = if (isLoading) "Processing..." else "Login",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {

                if (isLoading) return@PrimaryButton

                if (email.isBlank() || password.isBlank()) {
                    errorMessage = "Email or password cannot be empty."
                    return@PrimaryButton
                }

                // use coroutine scope instead of LaunchedEffect inside click
                isLoading = true
                scope.launch {
                    delay(1500)
                    isLoading = false

                    // Simple validation demo
                    if (email == "rama@gmail.com" && password == "1234") {
                        onLoginSuccess()
                    } else {
                        errorMessage = "Invalid email or password."
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            ForgotPasswordText()

            Spacer(modifier = Modifier.height(30.dp))

            LoginFooterGradient()
        }
    }
}

// ---------------------------------------------------------
//  TITLE COMPONENT
// ---------------------------------------------------------

@Composable
fun LoginTitle() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text(
            text = "Welcome Back",
            style = MaterialTheme.typography.headlineMedium,
            color = GoldPrimary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Login to continue",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

// ---------------------------------------------------------
//  FORGOT PASSWORD TEXT
// ---------------------------------------------------------

@Composable
fun ForgotPasswordText() {
    Text(
        text = "Forgot your password?",
        style = MaterialTheme.typography.bodySmall,
        color = GoldPrimary,
        modifier = Modifier.clickable { }
    )
}

// ---------------------------------------------------------
//  FOOTER GRADIENT EFFECT
// ---------------------------------------------------------

@Composable
fun LoginFooterGradient() {
    Box(
        modifier = Modifier
            .height(80.dp)
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        GoldPrimary.copy(alpha = 0.12f),
                        Color.Transparent
                    )
                )
            )
    )
}

// ---------------------------------------------------------
//  BONUS: Fade animations (renamed to avoid clash)
// ---------------------------------------------------------

@Composable
fun enterFade(t: Int = 350): EnterTransition =
    fadeIn(animationSpec = tween(t))

@Composable
fun exitFade(t: Int = 350): ExitTransition =
    fadeOut(animationSpec = tween(t))
