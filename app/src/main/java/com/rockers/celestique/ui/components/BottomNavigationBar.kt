package com.rockers.celestique.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale

import androidx.navigation.NavController
import com.rockers.celestique.navigation.Routes

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun BottomNavigationBar(navController: NavController) {

    var selectedIndex by remember { mutableStateOf(0) }

    val primaryPurple = Color(0xFF7C4DFF)

    val items = listOf(
        BottomNavItem("Home", Icons.Filled.Home, Routes.Home.route),
        BottomNavItem("Try-On", Icons.Filled.CameraAlt, Routes.TryOn.route),
        BottomNavItem("Wardrobe", Icons.Filled.Checkroom, Routes.Wardrobe.route),
        BottomNavItem("Profile", Icons.Filled.Person, Routes.Profile.route)
    )

    NavigationBar {

        items.forEachIndexed { index, item ->

            val scale by animateFloatAsState(
                targetValue = if (selectedIndex == index) 1.2f else 1f,
                label = ""
            )

            NavigationBarItem(

                selected = selectedIndex == index,

                onClick = {
                    selectedIndex = index
                    navController.navigate(item.route)
                },

                icon = {

                    Icon(
                        item.icon,
                        contentDescription = item.label,
                        modifier = Modifier.scale(scale),
                        tint = if (selectedIndex == index)
                            primaryPurple
                        else
                            Color.Gray
                    )
                },

                label = {

                    Text(
                        item.label,
                        color = if (selectedIndex == index)
                            primaryPurple
                        else
                            Color.Gray
                    )
                }
            )
        }
    }
}