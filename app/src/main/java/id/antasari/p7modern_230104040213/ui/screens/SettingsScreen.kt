package id.antasari.p7modern_230104040213.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import id.antasari.p7modern_230104040213.ui.components.AppCard
import id.antasari.p7modern_230104040213.ui.theme.GoldPrimary
import id.antasari.p7modern_230104040213.ui.theme.TextGray
import androidx.compose.ui.graphics.vector.ImageVector


@Composable
fun SettingsScreen(
    isDarkMode: Boolean,
    onDarkModeToggle: (Boolean) -> Unit,
    onChangePasswordClick: () -> Unit
) {

    var notifEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(28.dp)
    ) {

        // 🌟 HEADER
        Text(
            text = "Settings",
            style = MaterialTheme.typography.titleLarge,
            color = GoldPrimary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // ==========================================================
        // 🟨 APPEARANCE CARD
        // ==========================================================
        AppCard {
            Column {

                Text(
                    text = "Appearance",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🌙 Dark Mode
                SettingsRow(
                    icon = Icons.Default.DarkMode,
                    title = "Dark Mode",
                    subtitle = "Adjust theme automatically",
                    trailing = {
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onDarkModeToggle,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = GoldPrimary,
                                checkedTrackColor = GoldPrimary.copy(alpha = 0.3f),
                                uncheckedThumbColor = TextGray,
                                uncheckedTrackColor = TextGray.copy(alpha = 0.3f)
                            )
                        )
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                // 🔔 Notification toggle
                SettingsRow(
                    icon = Icons.Default.Notifications,
                    title = "Notifications",
                    subtitle = "Enable app alerts & updates",
                    trailing = {
                        Switch(
                            checked = notifEnabled,
                            onCheckedChange = { notifEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = GoldPrimary,
                                checkedTrackColor = GoldPrimary.copy(alpha = 0.3f),
                                uncheckedThumbColor = TextGray,
                                uncheckedTrackColor = TextGray.copy(alpha = 0.3f)
                            )
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // ==========================================================
        // 🟦 ACCOUNT CARD
        // ==========================================================
        AppCard {
            Column {
                Text(
                    text = "Account",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🔐 Change password
                SettingsRowClickable(
                    icon = Icons.Default.Lock,
                    title = "Change Password",
                    onClick = onChangePasswordClick
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🛡 Manage sessions
                SettingsRowClickable(
                    icon = Icons.Default.Security,
                    title = "Manage Sessions",
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // ==========================================================
        // 🟩 ABOUT CARD
        // ==========================================================
        AppCard {
            Column {

                Text(
                    text = "About",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                SettingsRowClickable(
                    icon = Icons.Default.Info,
                    title = "About App",
                    subtitle = "Version 1.0.0 • LunarModernUI"
                )
            }
        }
    }
}

// =====================================================================
// 🔧 Reusable Components
// =====================================================================

@Composable
fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    trailing: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            Icon(icon, contentDescription = null, tint = GoldPrimary)

            Spacer(Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextGray
                )
            }
        }

        trailing()
    }
}

@Composable
fun SettingsRowClickable(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(icon, contentDescription = null, tint = GoldPrimary)

        Spacer(Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                color = GoldPrimary
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextGray
                )
            }
        }
    }
}
