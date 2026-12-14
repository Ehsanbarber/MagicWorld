package com.magicworld.kids.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.LayoutDirection

private val MagicWorldColorScheme = lightColorScheme(
    primary = AccentPink,
    onPrimary = Color.White,
    secondary = PastelPurple,
    onSecondary = MainText,
    background = SoftBackground,
    onBackground = MainText,
    surface = White,
    onSurface = MainText,
    tertiary = StarYellow
)

@Composable
fun MagicWorldTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        MaterialTheme(
            colorScheme = MagicWorldColorScheme,
            typography = Typography,
            content = content
        )
    }
}
