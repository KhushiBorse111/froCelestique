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
    object MenSubCategory : Routes("subcategory/men")
    object WomenSubCategory : Routes("subcategory/women")
    object DressesSubCategory : Routes("subcategory/dresses")
    object JacketSubCategory : Routes("subcategory/jackets")

    // 🔮 Future features
    object TryOn : Routes("tryon")
    object Wardrobe : Routes("wardrobe")
    object Assistant : Routes("assistant")
    object Profile : Routes("profile")
}
