package com.rockers.celestique.ui.theme

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.TextFieldColors

@Composable
fun glassTextFieldColors(): TextFieldColors =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Color(0xFF7A6CFF),
        unfocusedBorderColor = Color.White.copy(alpha = 0.25f),
        focusedLabelColor = Color(0xFF7A6CFF),
        unfocusedLabelColor = Color.White.copy(alpha = 0.6f),
        cursorColor = Color(0xFF7A6CFF),
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White
    )
