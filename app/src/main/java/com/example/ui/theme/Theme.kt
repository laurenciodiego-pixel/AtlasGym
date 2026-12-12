package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AtlasDarkColorScheme = darkColorScheme(
    primary = VoltLime,
    onPrimary = OnVoltLime,
    primaryContainer = VoltContainer,
    onPrimaryContainer = VoltLime,
    secondary = KineticCyan,
    onSecondary = OnKineticCyan,
    secondaryContainer = KineticCyanContainer,
    onSecondaryContainer = KineticCyan,
    tertiary = MuscleCoral,
    onTertiary = OnMuscleCoral,
    tertiaryContainer = MuscleCoralContainer,
    onTertiaryContainer = MuscleCoral,
    background = ObsidianBg,
    onBackground = TextPrimaryDark,
    surface = SurfaceDark,
    onSurface = TextPrimaryDark,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondaryDark,
    surfaceContainerLow = SurfaceDark,
    surfaceContainer = SurfaceElevated,
    surfaceContainerHigh = SurfaceHighest,
    outline = OutlineSubtle,
    outlineVariant = OutlineSubtle,
    error = ErrorRed,
    onError = TextPrimaryDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorRed
)

private val AtlasLightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = TextPrimaryLight,
    secondary = LightSecondary,
    onSecondary = LightOnPrimary,
    tertiary = LightTertiary,
    onTertiary = LightOnPrimary,
    background = LightBg,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight
)

val AtlasShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun AtlasGymTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AtlasDarkColorScheme else AtlasLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AtlasTypography,
        shapes = AtlasShapes,
        content = content
    )
}
