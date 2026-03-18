package com.rockers.celestique.ui.screens.main

import com.rockers.celestique.R
import com.rockers.celestique.ui.components.BottomNavigationBar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

import androidx.compose.material3.*
import androidx.compose.foundation.clickable
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.navigation.NavController

import kotlinx.coroutines.delay

@Composable
fun HomeScreen(navController: NavController) {

    val primaryPurple = Color(0xFF7C4DFF)
    val softPurple = Color(0xFFEDE7F6)
    val darkText = Color(0xFF2E1A47)

    val searchText = remember { mutableStateOf("") }

    Scaffold(

        bottomBar = {
            BottomNavigationBar(navController)
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = primaryPurple
            ) {
                Icon(Icons.Filled.CameraAlt, contentDescription = "Try-On")
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .background(
                    Brush.verticalGradient(
                        listOf(Color.White, softPurple, Color.White)
                    )
                )
                .padding(16.dp)
        ) {

            /* ---------- APP TITLE ---------- */

            Text(
                "Celestique",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = darkText
            )

            Spacer(modifier = Modifier.height(12.dp))

            /* ---------- SEARCH BAR ---------- */

            OutlinedTextField(
                value = searchText.value,
                onValueChange = { searchText.value = it },
                placeholder = { Text("Search outfits, styles...") },
                leadingIcon = {
                    Icon(Icons.Filled.Search, contentDescription = "Search")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))

            /* ---------- HERO ---------- */

            HeroBannerSlider()

            Spacer(modifier = Modifier.height(20.dp))

            /* ---------- STYLE CATEGORIES ---------- */

            SectionTitle("Style Categories")

            val categories = listOf(
                Triple(R.drawable.category_men, "Men", "subcategory/men"),
                Triple(R.drawable.category_women, "Women", "subcategory/women"),
                Triple(R.drawable.category_jackets, "Jackets", "subcategory/jackets"),
                Triple(R.drawable.category_shirts, "Shirts", "subcategory/shirts"),
                Triple(R.drawable.category_dresses, "Dresses", "subcategory/dresses"),
                Triple(R.drawable.category_shoes, "Shoes", "subcategory/shoes")
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                items(categories) { (image, label, route) ->

                    Box(
                        modifier = Modifier
                            .width(145.dp)
                            .height(185.dp)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable {
                                navController.navigate(route)
                            }
                    ) {

                        /* IMAGE */

                        Image(
                            painter = painterResource(image),
                            contentDescription = label,
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color(0xFFF3EEFF)), // FIX for transparent images
                            contentScale = ContentScale.Crop
                        )

                        /* GRADIENT OVERLAY */

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Transparent,
                                            Color.Black.copy(alpha = 0.6f)
                                        )
                                    )
                                )
                        )

                        /* TEXT */

                        Text(
                            text = label,
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(12.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            /* ---------- AI STUDIO ---------- */

            SectionTitle("AI Fashion Studio")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                FeatureCard("Virtual Try-On", Icons.Filled.CameraEnhance)
                FeatureCard("AI Outfit", Icons.Filled.AutoAwesome)
                FeatureCard("Occasion Stylist", Icons.Filled.Event)
            }

            Spacer(modifier = Modifier.height(22.dp))

            /* ---------- PERSONAL ---------- */

            SectionTitle("Personal Styling")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                FeatureCard("Size Finder", Icons.Filled.Straighten)
                FeatureCard("Skin Tone", Icons.Filled.Palette)

                FeatureCard(
                    "Smart Recommendation",
                    Icons.Filled.Psychology,
                    isSmallestText = true
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            /* ---------- INSPIRATION ---------- */

            SectionTitle("Fashion Inspiration")

            val inspirationImages = listOf(
                R.drawable.inspiration_streetwear,
                R.drawable.inspiration_summer,
                R.drawable.inspiration_winter,
                R.drawable.inspiration_minimal
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                items(inspirationImages) { img ->

                    Card(
                        elevation = CardDefaults.cardElevation(6.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {

                        Image(
                            painter = painterResource(img),
                            contentDescription = "Inspiration",
                            modifier = Modifier
                                .width(190.dp)
                                .height(250.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

/* ---------- HERO SLIDER ---------- */

@Composable
fun HeroBannerSlider() {

    val banners = listOf(
        Triple(R.drawable.hero_fashion_banner,"Your AI Fashion Assistant","Discover your perfect style"),
        Triple(R.drawable.banner_winter_collection,"Winter Collection","Stay warm with elegant winter outfits"),
        Triple(R.drawable.banner_summer_collection,"Summer Collection","Light, vibrant & breezy summer fashion")
    )

    val pagerState = rememberPagerState(pageCount = { banners.size })

    LaunchedEffect(Unit) {
        while (true) {
            delay(4000)
            val next = (pagerState.currentPage + 1) % banners.size
            pagerState.animateScrollToPage(next)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    ) { page ->

        val banner = banners[page]

        Box {

            Image(
                painter = painterResource(banner.first),
                contentDescription = "Banner",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(18.dp)),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(0.5f))
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {

                Text(
                    banner.second,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )

                Text(
                    banner.third,
                    color = Color.White,
                    fontSize = 14.sp
                )
            }
        }
    }
}

/* ---------- SECTION TITLE ---------- */

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

/* ---------- FEATURE CARD ---------- */

@Composable
fun FeatureCard(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSmallestText: Boolean = false
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(115.dp)
    ) {

        Card(
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF4F1FF))
        ) {

            Box(
                modifier = Modifier
                    .size(88.dp)
                    .background(
                        Color(0xFFEDE7F6),
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    icon,
                    contentDescription = label,
                    tint = Color(0xFF7C4DFF),
                    modifier = Modifier.size(46.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = label,
            fontSize = if (isSmallestText) 12.sp else 14.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}