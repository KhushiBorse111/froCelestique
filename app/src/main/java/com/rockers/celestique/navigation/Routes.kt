package com.rockers.celestique.navigation

sealed class Routes(val route: String) {

    // 🔮 Future splash
    object Splash : Routes("splash")

    // 🚀 Entry flow
    object Welcome : Routes("welcome")
    object Login : Routes("login")
    object Register : Routes("register")

    // 🏠 Main app
    object Home : Routes("home")

    // 🔮 Future features
    object Assistant : Routes("assistant")
    object Profile : Routes("profile")
}
