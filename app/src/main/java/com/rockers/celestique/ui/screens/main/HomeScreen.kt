package com.rockers.celestique.ui.screens.main
import com.rockers.celestique.R
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {

    val primaryPurple = Color(0xFF7C4DFF)
    val softPurple = Color(0xFFEDE7F6)
    val darkText = Color(0xFF2E1A47)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color.White, softPurple, Color.White))
            )
            .padding(16.dp)
    ) {
        // Top App Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Celestique", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = darkText)
            Icon(Icons.Filled.Home, contentDescription = "Search Icon", tint = primaryPurple)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero Banner
        Image(
            painter = painterResource(id = R.drawable.hero_fashion_banner),
            contentDescription = "Hero Banner",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Your AI Fashion Assistant",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = darkText,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Categories
        val categories = listOf(
            R.drawable.category_men,
            R.drawable.category_women,
            R.drawable.category_jackets,
            R.drawable.category_shirts,
            R.drawable.category_dresses,
            R.drawable.category_shoes
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(categories) { cat ->
                Image(
                    painter = painterResource(id = cat),
                    contentDescription = "Category",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // AI Fashion Studio Section
        Text("AI Fashion Studio", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = darkText)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            FeatureCard("Virtual Try-On", R.drawable.virtual_try_on_icon, primaryPurple) // PNG
            FeatureCard("AI Outfit", Icons.Filled.Checkroom, primaryPurple)
            FeatureCard("Occasion Stylist", Icons.Filled.ShoppingBag, primaryPurple)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Personal Styling Section
        Text("Personal Styling", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = darkText)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            FeatureCard("Size Finder", R.drawable.size_finder_icon, primaryPurple) // PNG
            FeatureCard("Skin Tone", R.drawable.skin_tone_icon, primaryPurple)     // PNG
            FeatureCard("Smart Recommendation", Icons.Filled.Home, primaryPurple)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Digital Wardrobe Section
        Text("Digital Wardrobe", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = darkText)
        FeatureCard("Wardrobe", Icons.Filled.Checkroom, primaryPurple, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        // Fashion Inspiration
        Text("Fashion Inspiration", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = darkText)
        val inspirationImages = listOf(
            R.drawable.inspiration_streetwear,
            R.drawable.inspiration_summer,
            R.drawable.inspiration_winter,
            R.drawable.inspiration_minimal
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(inspirationImages) { img ->
                Image(
                    painter = painterResource(id = img),
                    contentDescription = "Fashion Inspiration",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Collection Banners
        val banners = listOf(
            R.drawable.banner_winter_collection,
            R.drawable.banner_summer_collection,
           // R.drawable.banner_festival_collection
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(banners) { banner ->
                Image(
                    painter = painterResource(id = banner),
                    contentDescription = "Collection Banner",
                    modifier = Modifier
                        .size(width = 300.dp, height = 120.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

// FeatureCard for Material Icons
@Composable
fun FeatureCard(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(100.dp)
            .height(100.dp)
            .background(color.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(icon, contentDescription = label, tint = color, modifier = Modifier.size(36.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 14.sp, color = color, fontWeight = FontWeight.SemiBold)
    }
}

// FeatureCard for PNG Image icons
@Composable
fun FeatureCard(label: String, iconResId: Int, color: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .width(100.dp)
            .height(100.dp)
            .background(color.copy(alpha = 0.1f), RoundedCornerShape(16.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = label,
            modifier = Modifier.size(36.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(label, fontSize = 14.sp, color = color, fontWeight = FontWeight.SemiBold)
    }
}