package io.github.yutakax17.advancedhelloworld.compose.core

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

public object AdvancedHelloWorldColors {
    public val Primary: Color = Color(0xFF315DA8)
    public val OnPrimary: Color = Color.White
    public val Secondary: Color = Color(0xFF526070)
    public val Error: Color = Color(0xFFBA1A1A)

    public fun light(): ColorScheme = lightColorScheme(
        primary = Primary,
        onPrimary = OnPrimary,
        secondary = Secondary,
        error = Error,
    )

    public fun dark(): ColorScheme = darkColorScheme(
        primary = Color(0xFFA9C7FF),
        onPrimary = Color(0xFF002F66),
        secondary = Color(0xFFB9C7DB),
        error = Color(0xFFFFB4AB),
    )
}

public object AdvancedHelloWorldSpacing {
    public val ExtraSmall: Dp = 4.dp
    public val Small: Dp = 8.dp
    public val Medium: Dp = 16.dp
    public val Large: Dp = 24.dp
    public val ExtraLarge: Dp = 32.dp
    public val MinimumTouchTarget: Dp = 48.dp
}

public val AdvancedHelloWorldTypography: Typography = Typography()

@Composable
public fun AdvancedHelloWorldTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) {
            AdvancedHelloWorldColors.dark()
        } else {
            AdvancedHelloWorldColors.light()
        },
        typography = AdvancedHelloWorldTypography,
        content = content,
    )
}
