package com.runnexa.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object RunnexaColors {
    val Primary = Color(0xFFFF6B24)
    val Background = Color(0xFF090909)
    val Surface = Color(0xFF171717)
    val Elevated = Color(0xFF222222)
    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFA1A1AA)
    val Success = Color(0xFF22C55E)
    val Error = Color(0xFFEF4444)
}

private val Scheme = darkColorScheme(
    primary = RunnexaColors.Primary,
    onPrimary = Color.Black,
    background = RunnexaColors.Background,
    onBackground = RunnexaColors.TextPrimary,
    surface = RunnexaColors.Surface,
    onSurface = RunnexaColors.TextPrimary,
    surfaceVariant = RunnexaColors.Elevated,
    onSurfaceVariant = RunnexaColors.TextSecondary,
    error = RunnexaColors.Error,
)

private val RunnexaTypography = Typography(
    headlineLarge = TextStyle(fontWeight = FontWeight.Black, fontSize = 32.sp, letterSpacing = 1.sp),
    titleLarge = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Normal, fontSize = 14.sp),
    labelSmall = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, letterSpacing = 0.8.sp),
)

@Composable
fun RunnexaTheme(content: @Composable () -> Unit) =
    MaterialTheme(colorScheme = Scheme, typography = RunnexaTypography, content = content)
