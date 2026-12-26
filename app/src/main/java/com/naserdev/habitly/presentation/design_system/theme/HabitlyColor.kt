package com.naserdev.habitly.presentation.design_system.theme

import androidx.compose.ui.graphics.Color

data class HabitlyColor(
    val primary:Primary,
    val secondary:Secondary,
    val tertiary:Tertiary,
    val surface: Surface,
    val income: Color,
    val expense: Color,
    val streak: Color,
){
    data class Primary(
        val primary: Color,
        val onPrimary: Color,
        val primaryContainer: Color,
        val onPrimaryContainer: Color
    )
    data class Secondary(
        val secondary: Color,
        val onSecondary: Color,
        val secondaryContainer: Color,
        val onSecondaryContainer: Color
    )
    data class Tertiary(
        val tertiary: Color,
        val onTertiary: Color,
        val tertiaryContainer: Color,
        val onTertiaryContainer: Color
    )
    data class Surface(
        val surface: Color,
        val lowestSurface: Color,
        val lowSurface: Color,
    )
}