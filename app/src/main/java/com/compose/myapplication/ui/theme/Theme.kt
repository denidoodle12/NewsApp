package com.compose.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// ─── The Chronicle Light Color Scheme ─────────────────────────────────────────
// Dynamic color intentionally disabled to ensure consistent brand identity
// across all Android versions and devices.
private val ChronicleColorScheme = lightColorScheme(
    primary = ChronicleBlue,
    onPrimary = ChronicleWhite,
    primaryContainer = ChronicleGray100,
    onPrimaryContainer = ChronicleDarkNavy,

    secondary = ChronicleGray700,
    onSecondary = ChronicleWhite,
    secondaryContainer = ChronicleGray100,
    onSecondaryContainer = ChronicleDarkNavy,

    tertiary = ChronicleLime,
    onTertiary = ChronicleDarkNavy,
    tertiaryContainer = ChronicleLime,
    onTertiaryContainer = ChronicleDarkNavy,

    background = ChronicleWhite,
    onBackground = ChronicleDarkNavy,

    surface = ChronicleWhite,
    onSurface = ChronicleDarkNavy,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = ChronicleGray700,

    outline = ChronicleGray100,
    outlineVariant = DividerColor,

    error = DeleteRed,
    onError = ChronicleWhite,
)

@Composable
fun NewsappTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ChronicleColorScheme,
        typography = ChronicleTypography,
        content = content
    )
}