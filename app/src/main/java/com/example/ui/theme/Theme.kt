package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme =
  lightColorScheme(
    primary = MedicalGreenPrimary,
    onPrimary = MedicalGreenOnPrimary,
    primaryContainer = MedicalGreenPrimaryContainer,
    onPrimaryContainer = MedicalGreenOnPrimaryContainer,
    secondary = MedicalTealSecondary,
    onSecondary = MedicalTealOnSecondary,
    secondaryContainer = MedicalTealSecondaryContainer,
    onSecondaryContainer = MedicalTealOnSecondaryContainer,
    tertiary = MedicalAccentTertiary,
    onTertiary = MedicalAccentOnTertiary,
    tertiaryContainer = MedicalAccentTertiaryContainer,
    onTertiaryContainer = MedicalAccentOnTertiaryContainer,
    background = MedicalBackgroundLight,
    onBackground = MedicalOnBackgroundLight,
    surface = MedicalSurfaceLight,
    onSurface = MedicalOnSurfaceLight,
    surfaceVariant = MedicalSurfaceVariantLight,
    onSurfaceVariant = MedicalOnSurfaceVariantLight,
    outline = MedicalOutlineLight,
  )

private val DarkColorScheme =
  darkColorScheme(
    primary = MedicalGreenPrimaryDark,
    onPrimary = MedicalGreenOnPrimaryDark,
    primaryContainer = MedicalGreenPrimaryContainerDark,
    onPrimaryContainer = MedicalGreenOnPrimaryContainerDark,
    secondary = MedicalTealSecondaryDark,
    onSecondary = MedicalTealOnSecondaryDark,
    secondaryContainer = MedicalTealSecondaryContainerDark,
    onSecondaryContainer = MedicalTealOnSecondaryContainerDark,
    tertiary = MedicalAccentTertiary,
    onTertiary = MedicalAccentOnTertiary,
    tertiaryContainer = MedicalAccentTertiaryContainer,
    onTertiaryContainer = MedicalAccentOnTertiaryContainer,
    background = MedicalBackgroundDark,
    onBackground = MedicalOnBackgroundDark,
    surface = MedicalSurfaceDark,
    onSurface = MedicalOnSurfaceDark,
    surfaceVariant = MedicalSurfaceVariantDark,
    onSurfaceVariant = MedicalOnSurfaceVariantDark,
    outline = MedicalOutlineDark,
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color so brand identity remains Medical Green and Teal
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }

      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}

