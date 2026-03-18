package com.rockers.celestique.ui.screens.category

import com.rockers.celestique.R

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WomenSubCategoryScreen(navController: NavController) {

    val subCategories = listOf(
        Triple("Traditional Wear", R.drawable.category_traditional, "products/women/traditional"),
        Triple("Western Wear", R.drawable.category_western, "products/women/western"),
        Triple("Tops", R.drawable.category_tops, "products/women/tops"),
        Triple("Jeans", R.drawable.category_jeans, "products/women/jeans")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Women Collection",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            items(subCategories) { (label, image, route) ->

                SubCategoryCard(
                    label = label,
                    imageRes = image,
                    onClick = {
                        navController.navigate(route)
                    }
                )
            }
        }
    }
}
/*Style Category - MenSubCategoryScreen and WomenSubCategoryScreen build successfully(2 sub category screen completed)[AC]*/