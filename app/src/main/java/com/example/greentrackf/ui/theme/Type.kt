package com.example.greentrackf.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.greentrackf.R

val FuentePixel = FontFamily(
    Font(R.font.pixelfy_sans, FontWeight.Normal)
)

val Tipografia = Typography(
    bodyLarge = TextStyle(
        fontFamily = FuentePixel,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FuentePixel,
        fontSize = 22.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FuentePixel,
        fontSize = 20.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FuentePixel,
        fontSize = 12.sp
    )
)
