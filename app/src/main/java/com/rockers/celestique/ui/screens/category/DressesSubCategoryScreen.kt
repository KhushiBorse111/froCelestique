package com.rockers.celestique.ui.screens.category



import com.rockers.celestique.R
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DressesSubCategoryScreen(navController: NavController) {

    val subCategories = listOf(
        Triple("Saree", R.drawable.category_saree, "products/dresses/saree"),
        Triple("Kurta Set", R.drawable.category_kurta, "products/dresses/kurta"),
        Triple("Anarkali", R.drawable.category_anarkali, "products/dresses/anarkali"),
        Triple("Lehenga", R.drawable.category_lehenga, "products/dresses/lehenga")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Dresses Collection",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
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