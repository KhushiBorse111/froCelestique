package com.rockers.celestique

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rockers.celestique.navigation.Routes
import com.rockers.celestique.ui.screens.auth.LoginScreen
import com.rockers.celestique.ui.screens.auth.RegisterScreen
import com.rockers.celestique.ui.screens.auth.WelcomeScreen   // ✅ FIXED IMPORT
import com.rockers.celestique.ui.screens.main.HomeScreen
import com.rockers.celestique.ui.theme.CelestiqueTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CelestiqueTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Welcome.route // ✅ App opens with Welcome
    ) {

        // 🌟 Welcome Screen (First Launch)
        composable(Routes.Welcome.route) {
            WelcomeScreen(navController)
        }

        // 🔐 Login
        composable(Routes.Login.route) {
            LoginScreen(navController)
        }

        // 📝 Register
        composable(Routes.Register.route) {
            RegisterScreen(navController)
        }

        // 🏠 Home
        composable(Routes.Home.route) {
            HomeScreen()
        }
    }
}
