package com.vedicmathsmaster.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.vedicmathsmaster.app.model.ThemePreference

// Sacred Saffron, Royal Indigo & Warm Parchment palette
val SaffronPrimary = Color(0xFFC25900)
val SaffronContainer = Color(0xFFFFE0C2)
val OnSaffronContainer = Color(0xFF3E1900)

val IndigoSecondary = Color(0xFF283166)
val IndigoContainer = Color(0xFFDEE2FF)
val OnIndigoContainer = Color(0xFF0E1544)

val TealTertiary = Color(0xFF0F766E)
val TealContainer = Color(0xFFCCFBF1)
val OnTealContainer = Color(0xFF042F2E)

val CreamBackground = Color(0xFFFCF8F2)
val CreamSurface = Color(0xFFFFFCF7)
val CreamSurfaceVariant = Color(0xFFF3ECE1)
val WarmOutline = Color(0xFFD8CCBC)
val WarmText = Color(0xFF1F1B16)
val WarmTextMuted = Color(0xFF635A4F)

// Dark theme: Midnight Indigo & Burnished Gold
val GoldDarkPrimary = Color(0xFFFBBF24)
val GoldDarkContainer = Color(0xFF4A2E00)
val OnGoldDarkContainer = Color(0xFFFFE4B5)

val PeriwinkleDarkSecondary = Color(0xFFA5B4FC)
val PeriwinkleDarkContainer = Color(0xFF252D59)
val OnPeriwinkleDarkContainer = Color(0xFFE0E7FF)

val EmeraldDarkTertiary = Color(0xFF5EEAD4)
val EmeraldDarkContainer = Color(0xFF115E59)
val OnEmeraldDarkContainer = Color(0xFFCCFBF1)

val MidnightBackground = Color(0xFF0E101F)
val MidnightSurface = Color(0xFF15182D)
val MidnightSurfaceVariant = Color(0xFF1F233F)
val MidnightOutline = Color(0xFF32385E)
val MidnightText = Color(0xFFF3EFEA)
val MidnightTextMuted = Color(0xFFA8AECA)

val SuccessGreen = Color(0xFF15803D)
val SuccessGreenContainer = Color(0xFFDCFCE7)
val ErrorRed = Color(0xFFDC2626)
val ErrorRedContainer = Color(0xFFFEE2E2)

private val LightColors = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = Color.White,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = IndigoSecondary,
    onSecondary = Color.White,
    secondaryContainer = IndigoContainer,
    onSecondaryContainer = OnIndigoContainer,
    tertiary = TealTertiary,
    onTertiary = Color.White,
    tertiaryContainer = TealContainer,
    onTertiaryContainer = OnTealContainer,
    background = CreamBackground,
    onBackground = WarmText,
    surface = CreamSurface,
    onSurface = WarmText,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = WarmTextMuted,
    outline = WarmOutline,
    outlineVariant = Color(0xFFE8DFD3),
    error = ErrorRed,
    errorContainer = ErrorRedContainer
)

private val DarkColors = darkColorScheme(
    primary = GoldDarkPrimary,
    onPrimary = Color(0xFF2E1A00),
    primaryContainer = GoldDarkContainer,
    onPrimaryContainer = OnGoldDarkContainer,
    secondary = PeriwinkleDarkSecondary,
    onSecondary = Color(0xFF111842),
    secondaryContainer = PeriwinkleDarkContainer,
    onSecondaryContainer = OnPeriwinkleDarkContainer,
    tertiary = EmeraldDarkTertiary,
    onTertiary = Color(0xFF042F2E),
    tertiaryContainer = EmeraldDarkContainer,
    onTertiaryContainer = OnEmeraldDarkContainer,
    background = MidnightBackground,
    onBackground = MidnightText,
    surface = MidnightSurface,
    onSurface = MidnightText,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = MidnightTextMuted,
    outline = MidnightOutline,
    outlineVariant = Color(0xFF272C4C),
    error = Color(0xFFF87171),
    errorContainer = Color(0xFF450A0A)
)

private val AppTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 38.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun VedicMathsTheme(
    themePreference: ThemePreference = ThemePreference.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themePreference) {
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
