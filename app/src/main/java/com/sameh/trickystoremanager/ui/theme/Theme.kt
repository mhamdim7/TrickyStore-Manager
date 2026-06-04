package com.sameh.trickystoremanager.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    primary = EmeraldGreen,
    onPrimary = OnEmeraldGreen,
    primaryContainer = EmeraldGreenContainer,
    onPrimaryContainer = OnEmeraldGreenContainer,
    secondary = IndigoLight,
    onSecondary = OnIndigo,
    secondaryContainer = IndigoContainer,
    onSecondaryContainer = OnIndigoContainer,
    error = DangerRed,
    onError = OnDangerRed,
    errorContainer = DangerRedContainer,
    onErrorContainer = OnDangerRedContainer,
    background = BackgroundDark,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = TextSecondary,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
)

@Composable
fun TrickyStoreManagerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
