package com.swiggy.bitebuddy.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BiteBuddyLightColorScheme = lightColorScheme(
    primary = SwiggyOrange,
    onPrimary = PureWhite,
    primaryContainer = SwiggyOrangeSoft,
    onPrimaryContainer = DeepNavy,
    secondary = MintGreen,
    onSecondary = PureWhite,
    secondaryContainer = MintGreenSoft,
    onSecondaryContainer = DeepNavy,
    tertiary = DeepNavy,
    onTertiary = PureWhite,
    background = WarmCream,
    onBackground = DeepNavy,
    surface = PureWhite,
    onSurface = DeepNavy,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = DeepNavyMuted,
    outline = WarmBorder,
    error = CoralRed,
    onError = PureWhite
)

@Composable
fun BiteBuddyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BiteBuddyLightColorScheme,
        typography = BiteBuddyTypography,
        content = content
    )
}
