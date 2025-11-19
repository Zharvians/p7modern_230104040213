package id.antasari.p7modern_230104040213.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import id.antasari.p7modern_230104040213.ui.screens.*
import id.antasari.p7modern_230104040213.ui.theme.AppTheme
import androidx.compose.foundation.layout.padding


@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var darkMode by remember { mutableStateOf(false) }

    AppTheme(useDarkTheme = darkMode) {

        val navBackStackEntry = navController.currentBackStackEntryAsState().value
        val currentRoute = navBackStackEntry?.destination?.route

        Scaffold(
            bottomBar = {
                if (currentRoute != NavRoutes.Login.route &&
                    currentRoute != NavRoutes.ChangePassword.route
                ) {
                    BottomNavBar(navController)
                }
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = NavRoutes.Login.route,
                modifier = modifier.padding(innerPadding),
                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { 300 },
                        animationSpec = tween(350)
                    ) + fadeIn(animationSpec = tween(300))
                },
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -200 },
                        animationSpec = tween(300)
                    ) + fadeOut(animationSpec = tween(250))
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -300 },
                        animationSpec = tween(350)
                    ) + fadeIn(animationSpec = tween(300))
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { 200 },
                        animationSpec = tween(300)
                    ) + fadeOut(animationSpec = tween(250))
                }
            ) {

                // LOGIN
                composable(NavRoutes.Login.route) {
                    LoginScreen(
                        onLoginSuccess = {
                            navController.navigate(NavRoutes.Home.route) {
                                popUpTo(NavRoutes.Login.route) { inclusive = true }
                            }
                        }
                    )
                }

                // HOME
                composable(NavRoutes.Home.route) {
                    HomeScreen(userName = "Muhammad Ade Ramadhani")
                }

                // PROFILE
                composable(NavRoutes.Profile.route) {
                    ProfileScreen(
                        name = "Muhammad Ade Ramadhani",
                        email = "rama@gmail.com"
                    )
                }

                // SETTINGS (UPDATED)
                composable(NavRoutes.Settings.route) {
                    SettingsScreen(
                        isDarkMode = darkMode,
                        onDarkModeToggle = { darkMode = it },
                        onChangePasswordClick = {
                            navController.navigate(NavRoutes.ChangePassword.route)
                        }
                    )
                }

                // 🔐 CHANGE PASSWORD ROUTE (BARU)
                composable(NavRoutes.ChangePassword.route) {
                    ChangePasswordScreen(
                        onSuccess = {
                            navController.popBackStack()   // balik ke settings
                        }
                    )
                }
            }
        }
    }
}
