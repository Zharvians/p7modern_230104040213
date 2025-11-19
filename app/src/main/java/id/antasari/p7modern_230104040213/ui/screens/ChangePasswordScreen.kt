package id.antasari.p7modern_230104040213.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.*
import androidx.compose.ui.unit.dp
import id.antasari.p7modern_230104040213.ui.theme.GoldPrimary
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun ChangePasswordScreen(
    onSuccess: () -> Unit
) {
    var oldPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var oldVis by remember { mutableStateOf(false) }
    var newVis by remember { mutableStateOf(false) }
    var confirmVis by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text("Change Password", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(24.dp))

        // Old Password
        OutlinedTextField(
            value = oldPassword,
            onValueChange = {
                oldPassword = it
                error = ""
            },
            placeholder = { Text("Old Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (oldVis) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton({ oldVis = !oldVis }) {
                    Icon(
                        if (oldVis) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = null,
                        tint = GoldPrimary
                    )
                }
            }
        )

        Spacer(Modifier.height(16.dp))

        // New Password
        OutlinedTextField(
            value = newPassword,
            onValueChange = {
                newPassword = it
                error = ""
            },
            placeholder = { Text("New Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (newVis) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton({ newVis = !newVis }) {
                    Icon(
                        if (newVis) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = null,
                        tint = GoldPrimary
                    )
                }
            }
        )

        Spacer(Modifier.height(16.dp))

        // Confirm Password
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
                error = ""
            },
            placeholder = { Text("Confirm New Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (confirmVis) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton({ confirmVis = !confirmVis }) {
                    Icon(
                        if (confirmVis) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = null,
                        tint = GoldPrimary
                    )
                }
            }
        )

        Spacer(Modifier.height(12.dp))

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(24.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            enabled = !loading,
            onClick = {
                if (oldPassword != "1234") {
                    error = "Old password incorrect."
                    return@Button
                }
                if (newPassword.length < 4) {
                    error = "New password must be at least 4 characters."
                    return@Button
                }
                if (newPassword != confirmPassword) {
                    error = "Password confirmation does not match."
                    return@Button
                }

                loading = true
                scope.launch {
                    delay(1500)
                    loading = false
                    onSuccess()
                }
            }
        ) {
            Text(if (loading) "Changing..." else "Change Password")
        }
    }
}
