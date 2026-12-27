package com.naserdev.habitly.presentation.design_system.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

private val TertiaryHabitlyColor = HabitlyColor.Tertiary(
    tertiary = Color(0xFF914D00),
    onTertiary = Color(0xFFFFF7F4),
    tertiaryContainer = Color(0xFFFE932C),
    onTertiaryContainer = Color(0xFF4A2500)
)

private val LightHabitlyColor = HabitlyColor(
    primary = HabitlyColor.Primary(
        primary = Color(0xFF1A696C),
        onPrimary = Color(0xFFE3FEFF),
        primaryContainer = Color(0xFFA8EFF2),
        onPrimaryContainer = Color(0xFF005B5F)
    ),
    secondary = HabitlyColor.Secondary(
        secondary = Color(0xFF486370),
        onSecondary = Color(0xFFF3FAFF),
        secondaryContainer = Color(0xFFCAE7F6),
        onSecondaryContainer = Color(0xFF3A5562)
    ),
    tertiary = TertiaryHabitlyColor,
    surface = HabitlyColor.Surface(
        surface = Color(0xFFF6FAFA),
        lowestSurface = Color(0xFFFFFFFF),
        lowSurface = Color(0xFFEEF5F5)
    ),
    income = Color(0xFF006D30),
    expense = Color(0xFFAC3400),
    streak = Color(0xFF9D4D00)
)

private val DarkHabitlyColor = HabitlyColor(
    primary = HabitlyColor.Primary(
        primary = Color(0xFF9BD0D2),
        onPrimary = Color(0xFF0C474A),
        primaryContainer = Color(0xFF255A5D),
        onPrimaryContainer = Color(0xFFB8EDEF)
    ),
    secondary = HabitlyColor.Secondary(
        secondary = Color(0xFFAECBDA),
        onSecondary = Color(0xFF294450),
        secondaryContainer = Color(0xFF243F4B),
        onSecondaryContainer = Color(0xFFA7C4D2)
    ),
    tertiary = TertiaryHabitlyColor,
    surface = HabitlyColor.Surface(
        surface = Color(0xFF0A0F0F),
        lowestSurface = Color(0xFF080C0C),
        lowSurface = Color(0xFF131B1B)
    ),
    income = Color(0xFF78DF8B),
    expense = Color(0xFFFFB59D),
    streak = Color(0xFFFFB77D)
)

val LocalColorScheme = staticCompositionLocalOf { LightHabitlyColor }

@Composable
fun HabitlyTheme(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    scope: @Composable () -> Unit
) {
    val habitlyColorScheme = remember(isDarkTheme) {
        if (isDarkTheme) DarkHabitlyColor else LightHabitlyColor
    }

    val habitlyTypography = remember {
        buildHabitlyTypography()
    }

    CompositionLocalProvider(
        LocalColorScheme provides habitlyColorScheme,
        LocalHabitlyTypography provides habitlyTypography,
        content = scope
    )
}
object HabitlyTheme {
    val colorScheme: HabitlyColor
        @Composable
        @ReadOnlyComposable
        get() = LocalColorScheme.current

    val typography: HabitlyTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalHabitlyTypography.current
}