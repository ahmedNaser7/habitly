package com.naserdev.habitly.presentation.design_system.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.naserdev.habitly.R

private val habitlyFontFamily = FontFamily(
    Font(R.font.red_hat_text_bold, FontWeight.ExtraBold),
    Font(R.font.red_hat_text_semi_bold, FontWeight.Bold),
    Font(R.font.instrument_sans_semi_bold, FontWeight.SemiBold),
    Font(R.font.spline_sans_mono_medium, FontWeight.Medium),
    Font(R.font.instrument_sans_regular, FontWeight.Normal),
)

fun buildHabitlyTypography() =
    HabitlyTypography(
        displayLarge = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 44.sp,
            lineHeight = 52.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.5.sp
        ),
        headlineLarge = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 32.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.25.sp
        ),
        titleLarge = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.5.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 0.25.sp
        ),
        labelLarge = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.1.sp
        ),
        monoMedium = TextStyle(
            fontFamily = habitlyFontFamily,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.sp
        )
    )

val LocalHabitlyTypography = staticCompositionLocalOf { buildHabitlyTypography() }