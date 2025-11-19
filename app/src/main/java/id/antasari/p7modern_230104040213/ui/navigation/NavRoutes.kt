package id.antasari.p7modern_230104040213.ui.navigation

sealed class NavRoutes(val route: String) {
    object Login : NavRoutes("login")
    object Home : NavRoutes("home")
    object Profile : NavRoutes("profile")
    object Settings : NavRoutes("settings")

    // 🔐 Tambahin ini
    object ChangePassword : NavRoutes("change_password")
}
