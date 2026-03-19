package com.rockers.celestique.ui.screens.category

import com.rockers.celestique.R
import com.rockers.celestique.ui.components.SubCategoryCard   // ✅ IMPORT

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.*

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JacketSubCategoryScreen(navController: NavController) {

    val subCategories = listOf(
        Triple("Reefer Jackets", R.drawable.jacket_reefer, "products/jacket/reefer"),
        Triple("Puffer Jackets", R.drawable.jacket_puffer, "products/jacket/puffer"),
        Triple("Denim Jackets", R.drawable.jacket_denim, "products/jacket/denim"),
        Triple("Bomber Jackets", R.drawable.jacket_bomber, "products/jacket/bomber")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Jackets Collection",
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