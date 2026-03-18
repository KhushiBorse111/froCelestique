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
import androidx.compose.ui.draw.clip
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
fun MenSubCategoryScreen(navController: NavController) {

    val subCategories = listOf(
        Triple("Shirts", R.drawable.category_shirts_new, "products/men/shirts"),
        Triple("T-Shirts", R.drawable.category_tshirts_new, "products/men/tshirts"),
        Triple("Blazers", R.drawable.category_jackets, "products/men/blazers"),
        Triple("Trousers", R.drawable.category_trousers_new, "products/men/trousers")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Men Collection",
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

/* ---------- SUBCATEGORY CARD ---------- */

@Composable
fun SubCategoryCard(
    label: String,
    imageRes: Int,
    onClick: () -> Unit
) {

    var pressed by remember { mutableStateOf(false) }

    val scale = if (pressed) 1.03f else 1f

    Card(
        onClick = {
            pressed = true
            onClick()
        },
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .scale(scale)
    ) {

        Box {

            // IMAGE
            Image(
                painter = painterResource(imageRes),
                contentDescription = label,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF3EEFF)),
                contentScale = ContentScale.Crop
            )

            // WHITE FADE OVERLAY
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.9f),
                                Color.White.copy(alpha = 0.5f),
                                Color.Transparent
                            )
                        )
                    )
            )

            // TEXT (PREMIUM STYLE)
            Text(
                text = label,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.4.sp,
                color = Color.Black,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 20.dp)
            )
        }
    }
}