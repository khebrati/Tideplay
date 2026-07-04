/*
 * Copyright 2020 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ir.tideplay.ui.theme

import android.os.Build
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import ir.tideplay.designsystem.theme.TideplayShapes
import ir.tideplay.designsystem.theme.TideplayTypography
import ir.tideplay.designsystem.theme.backgroundDark
import ir.tideplay.designsystem.theme.backgroundDarkHighContrast
import ir.tideplay.designsystem.theme.backgroundDarkMediumContrast
import ir.tideplay.designsystem.theme.backgroundLight
import ir.tideplay.designsystem.theme.backgroundLightHighContrast
import ir.tideplay.designsystem.theme.backgroundLightMediumContrast
import ir.tideplay.designsystem.theme.errorContainerDark
import ir.tideplay.designsystem.theme.errorContainerDarkHighContrast
import ir.tideplay.designsystem.theme.errorContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.errorContainerLight
import ir.tideplay.designsystem.theme.errorContainerLightHighContrast
import ir.tideplay.designsystem.theme.errorContainerLightMediumContrast
import ir.tideplay.designsystem.theme.errorDark
import ir.tideplay.designsystem.theme.errorDarkHighContrast
import ir.tideplay.designsystem.theme.errorDarkMediumContrast
import ir.tideplay.designsystem.theme.errorLight
import ir.tideplay.designsystem.theme.errorLightHighContrast
import ir.tideplay.designsystem.theme.errorLightMediumContrast
import ir.tideplay.designsystem.theme.inverseOnSurfaceDark
import ir.tideplay.designsystem.theme.inverseOnSurfaceDarkHighContrast
import ir.tideplay.designsystem.theme.inverseOnSurfaceDarkMediumContrast
import ir.tideplay.designsystem.theme.inverseOnSurfaceLight
import ir.tideplay.designsystem.theme.inverseOnSurfaceLightHighContrast
import ir.tideplay.designsystem.theme.inverseOnSurfaceLightMediumContrast
import ir.tideplay.designsystem.theme.inversePrimaryDark
import ir.tideplay.designsystem.theme.inversePrimaryDarkHighContrast
import ir.tideplay.designsystem.theme.inversePrimaryDarkMediumContrast
import ir.tideplay.designsystem.theme.inversePrimaryLight
import ir.tideplay.designsystem.theme.inversePrimaryLightHighContrast
import ir.tideplay.designsystem.theme.inversePrimaryLightMediumContrast
import ir.tideplay.designsystem.theme.inverseSurfaceDark
import ir.tideplay.designsystem.theme.inverseSurfaceDarkHighContrast
import ir.tideplay.designsystem.theme.inverseSurfaceDarkMediumContrast
import ir.tideplay.designsystem.theme.inverseSurfaceLight
import ir.tideplay.designsystem.theme.inverseSurfaceLightHighContrast
import ir.tideplay.designsystem.theme.inverseSurfaceLightMediumContrast
import ir.tideplay.designsystem.theme.onBackgroundDark
import ir.tideplay.designsystem.theme.onBackgroundDarkHighContrast
import ir.tideplay.designsystem.theme.onBackgroundDarkMediumContrast
import ir.tideplay.designsystem.theme.onBackgroundLight
import ir.tideplay.designsystem.theme.onBackgroundLightHighContrast
import ir.tideplay.designsystem.theme.onBackgroundLightMediumContrast
import ir.tideplay.designsystem.theme.onErrorContainerDark
import ir.tideplay.designsystem.theme.onErrorContainerDarkHighContrast
import ir.tideplay.designsystem.theme.onErrorContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.onErrorContainerLight
import ir.tideplay.designsystem.theme.onErrorContainerLightHighContrast
import ir.tideplay.designsystem.theme.onErrorContainerLightMediumContrast
import ir.tideplay.designsystem.theme.onErrorDark
import ir.tideplay.designsystem.theme.onErrorDarkHighContrast
import ir.tideplay.designsystem.theme.onErrorDarkMediumContrast
import ir.tideplay.designsystem.theme.onErrorLight
import ir.tideplay.designsystem.theme.onErrorLightHighContrast
import ir.tideplay.designsystem.theme.onErrorLightMediumContrast
import ir.tideplay.designsystem.theme.onPrimaryContainerDark
import ir.tideplay.designsystem.theme.onPrimaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.onPrimaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.onPrimaryContainerLight
import ir.tideplay.designsystem.theme.onPrimaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.onPrimaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.onPrimaryDark
import ir.tideplay.designsystem.theme.onPrimaryDarkHighContrast
import ir.tideplay.designsystem.theme.onPrimaryDarkMediumContrast
import ir.tideplay.designsystem.theme.onPrimaryLight
import ir.tideplay.designsystem.theme.onPrimaryLightHighContrast
import ir.tideplay.designsystem.theme.onPrimaryLightMediumContrast
import ir.tideplay.designsystem.theme.onSecondaryContainerDark
import ir.tideplay.designsystem.theme.onSecondaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.onSecondaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.onSecondaryContainerLight
import ir.tideplay.designsystem.theme.onSecondaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.onSecondaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.onSecondaryDark
import ir.tideplay.designsystem.theme.onSecondaryDarkHighContrast
import ir.tideplay.designsystem.theme.onSecondaryDarkMediumContrast
import ir.tideplay.designsystem.theme.onSecondaryLight
import ir.tideplay.designsystem.theme.onSecondaryLightHighContrast
import ir.tideplay.designsystem.theme.onSecondaryLightMediumContrast
import ir.tideplay.designsystem.theme.onSurfaceDark
import ir.tideplay.designsystem.theme.onSurfaceDarkHighContrast
import ir.tideplay.designsystem.theme.onSurfaceDarkMediumContrast
import ir.tideplay.designsystem.theme.onSurfaceLight
import ir.tideplay.designsystem.theme.onSurfaceLightHighContrast
import ir.tideplay.designsystem.theme.onSurfaceLightMediumContrast
import ir.tideplay.designsystem.theme.onSurfaceVariantDark
import ir.tideplay.designsystem.theme.onSurfaceVariantDarkHighContrast
import ir.tideplay.designsystem.theme.onSurfaceVariantDarkMediumContrast
import ir.tideplay.designsystem.theme.onSurfaceVariantLight
import ir.tideplay.designsystem.theme.onSurfaceVariantLightHighContrast
import ir.tideplay.designsystem.theme.onSurfaceVariantLightMediumContrast
import ir.tideplay.designsystem.theme.onTertiaryContainerDark
import ir.tideplay.designsystem.theme.onTertiaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.onTertiaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.onTertiaryContainerLight
import ir.tideplay.designsystem.theme.onTertiaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.onTertiaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.onTertiaryDark
import ir.tideplay.designsystem.theme.onTertiaryDarkHighContrast
import ir.tideplay.designsystem.theme.onTertiaryDarkMediumContrast
import ir.tideplay.designsystem.theme.onTertiaryLight
import ir.tideplay.designsystem.theme.onTertiaryLightHighContrast
import ir.tideplay.designsystem.theme.onTertiaryLightMediumContrast
import ir.tideplay.designsystem.theme.outlineDark
import ir.tideplay.designsystem.theme.outlineDarkHighContrast
import ir.tideplay.designsystem.theme.outlineDarkMediumContrast
import ir.tideplay.designsystem.theme.outlineLight
import ir.tideplay.designsystem.theme.outlineLightHighContrast
import ir.tideplay.designsystem.theme.outlineLightMediumContrast
import ir.tideplay.designsystem.theme.outlineVariantDark
import ir.tideplay.designsystem.theme.outlineVariantDarkHighContrast
import ir.tideplay.designsystem.theme.outlineVariantDarkMediumContrast
import ir.tideplay.designsystem.theme.outlineVariantLight
import ir.tideplay.designsystem.theme.outlineVariantLightHighContrast
import ir.tideplay.designsystem.theme.outlineVariantLightMediumContrast
import ir.tideplay.designsystem.theme.primaryContainerDark
import ir.tideplay.designsystem.theme.primaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.primaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.primaryContainerLight
import ir.tideplay.designsystem.theme.primaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.primaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.primaryDark
import ir.tideplay.designsystem.theme.primaryDarkHighContrast
import ir.tideplay.designsystem.theme.primaryDarkMediumContrast
import ir.tideplay.designsystem.theme.primaryLight
import ir.tideplay.designsystem.theme.primaryLightHighContrast
import ir.tideplay.designsystem.theme.primaryLightMediumContrast
import ir.tideplay.designsystem.theme.scrimDark
import ir.tideplay.designsystem.theme.scrimDarkHighContrast
import ir.tideplay.designsystem.theme.scrimDarkMediumContrast
import ir.tideplay.designsystem.theme.scrimLight
import ir.tideplay.designsystem.theme.scrimLightHighContrast
import ir.tideplay.designsystem.theme.scrimLightMediumContrast
import ir.tideplay.designsystem.theme.secondaryContainerDark
import ir.tideplay.designsystem.theme.secondaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.secondaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.secondaryContainerLight
import ir.tideplay.designsystem.theme.secondaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.secondaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.secondaryDark
import ir.tideplay.designsystem.theme.secondaryDarkHighContrast
import ir.tideplay.designsystem.theme.secondaryDarkMediumContrast
import ir.tideplay.designsystem.theme.secondaryLight
import ir.tideplay.designsystem.theme.secondaryLightHighContrast
import ir.tideplay.designsystem.theme.secondaryLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceBrightDark
import ir.tideplay.designsystem.theme.surfaceBrightDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceBrightDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceBrightLight
import ir.tideplay.designsystem.theme.surfaceBrightLightHighContrast
import ir.tideplay.designsystem.theme.surfaceBrightLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerDark
import ir.tideplay.designsystem.theme.surfaceContainerDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighDark
import ir.tideplay.designsystem.theme.surfaceContainerHighDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighLight
import ir.tideplay.designsystem.theme.surfaceContainerHighLightHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighestDark
import ir.tideplay.designsystem.theme.surfaceContainerHighestDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighestDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighestLight
import ir.tideplay.designsystem.theme.surfaceContainerHighestLightHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighestLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLight
import ir.tideplay.designsystem.theme.surfaceContainerLightHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowDark
import ir.tideplay.designsystem.theme.surfaceContainerLowDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowLight
import ir.tideplay.designsystem.theme.surfaceContainerLowLightHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowestDark
import ir.tideplay.designsystem.theme.surfaceContainerLowestDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowestDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowestLight
import ir.tideplay.designsystem.theme.surfaceContainerLowestLightHighContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowestLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceDark
import ir.tideplay.designsystem.theme.surfaceDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceDimDark
import ir.tideplay.designsystem.theme.surfaceDimDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceDimDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceDimLight
import ir.tideplay.designsystem.theme.surfaceDimLightHighContrast
import ir.tideplay.designsystem.theme.surfaceDimLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceLight
import ir.tideplay.designsystem.theme.surfaceLightHighContrast
import ir.tideplay.designsystem.theme.surfaceLightMediumContrast
import ir.tideplay.designsystem.theme.surfaceVariantDark
import ir.tideplay.designsystem.theme.surfaceVariantDarkHighContrast
import ir.tideplay.designsystem.theme.surfaceVariantDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceVariantLight
import ir.tideplay.designsystem.theme.surfaceVariantLightHighContrast
import ir.tideplay.designsystem.theme.surfaceVariantLightMediumContrast
import ir.tideplay.designsystem.theme.tertiaryContainerDark
import ir.tideplay.designsystem.theme.tertiaryContainerDarkHighContrast
import ir.tideplay.designsystem.theme.tertiaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.tertiaryContainerLight
import ir.tideplay.designsystem.theme.tertiaryContainerLightHighContrast
import ir.tideplay.designsystem.theme.tertiaryContainerLightMediumContrast
import ir.tideplay.designsystem.theme.tertiaryDark
import ir.tideplay.designsystem.theme.tertiaryDarkHighContrast
import ir.tideplay.designsystem.theme.tertiaryDarkMediumContrast
import ir.tideplay.designsystem.theme.tertiaryLight
import ir.tideplay.designsystem.theme.tertiaryLightHighContrast
import ir.tideplay.designsystem.theme.tertiaryLightMediumContrast

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

private val mediumContrastLightColorScheme = lightColorScheme(
    primary = primaryLightMediumContrast,
    onPrimary = onPrimaryLightMediumContrast,
    primaryContainer = primaryContainerLightMediumContrast,
    onPrimaryContainer = onPrimaryContainerLightMediumContrast,
    secondary = secondaryLightMediumContrast,
    onSecondary = onSecondaryLightMediumContrast,
    secondaryContainer = secondaryContainerLightMediumContrast,
    onSecondaryContainer = onSecondaryContainerLightMediumContrast,
    tertiary = tertiaryLightMediumContrast,
    onTertiary = onTertiaryLightMediumContrast,
    tertiaryContainer = tertiaryContainerLightMediumContrast,
    onTertiaryContainer = onTertiaryContainerLightMediumContrast,
    error = errorLightMediumContrast,
    onError = onErrorLightMediumContrast,
    errorContainer = errorContainerLightMediumContrast,
    onErrorContainer = onErrorContainerLightMediumContrast,
    background = backgroundLightMediumContrast,
    onBackground = onBackgroundLightMediumContrast,
    surface = surfaceLightMediumContrast,
    onSurface = onSurfaceLightMediumContrast,
    surfaceVariant = surfaceVariantLightMediumContrast,
    onSurfaceVariant = onSurfaceVariantLightMediumContrast,
    outline = outlineLightMediumContrast,
    outlineVariant = outlineVariantLightMediumContrast,
    scrim = scrimLightMediumContrast,
    inverseSurface = inverseSurfaceLightMediumContrast,
    inverseOnSurface = inverseOnSurfaceLightMediumContrast,
    inversePrimary = inversePrimaryLightMediumContrast,
    surfaceDim = surfaceDimLightMediumContrast,
    surfaceBright = surfaceBrightLightMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestLightMediumContrast,
    surfaceContainerLow = surfaceContainerLowLightMediumContrast,
    surfaceContainer = surfaceContainerLightMediumContrast,
    surfaceContainerHigh = surfaceContainerHighLightMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestLightMediumContrast,
)

private val highContrastLightColorScheme = lightColorScheme(
    primary = primaryLightHighContrast,
    onPrimary = onPrimaryLightHighContrast,
    primaryContainer = primaryContainerLightHighContrast,
    onPrimaryContainer = onPrimaryContainerLightHighContrast,
    secondary = secondaryLightHighContrast,
    onSecondary = onSecondaryLightHighContrast,
    secondaryContainer = secondaryContainerLightHighContrast,
    onSecondaryContainer = onSecondaryContainerLightHighContrast,
    tertiary = tertiaryLightHighContrast,
    onTertiary = onTertiaryLightHighContrast,
    tertiaryContainer = tertiaryContainerLightHighContrast,
    onTertiaryContainer = onTertiaryContainerLightHighContrast,
    error = errorLightHighContrast,
    onError = onErrorLightHighContrast,
    errorContainer = errorContainerLightHighContrast,
    onErrorContainer = onErrorContainerLightHighContrast,
    background = backgroundLightHighContrast,
    onBackground = onBackgroundLightHighContrast,
    surface = surfaceLightHighContrast,
    onSurface = onSurfaceLightHighContrast,
    surfaceVariant = surfaceVariantLightHighContrast,
    onSurfaceVariant = onSurfaceVariantLightHighContrast,
    outline = outlineLightHighContrast,
    outlineVariant = outlineVariantLightHighContrast,
    scrim = scrimLightHighContrast,
    inverseSurface = inverseSurfaceLightHighContrast,
    inverseOnSurface = inverseOnSurfaceLightHighContrast,
    inversePrimary = inversePrimaryLightHighContrast,
    surfaceDim = surfaceDimLightHighContrast,
    surfaceBright = surfaceBrightLightHighContrast,
    surfaceContainerLowest = surfaceContainerLowestLightHighContrast,
    surfaceContainerLow = surfaceContainerLowLightHighContrast,
    surfaceContainer = surfaceContainerLightHighContrast,
    surfaceContainerHigh = surfaceContainerHighLightHighContrast,
    surfaceContainerHighest = surfaceContainerHighestLightHighContrast,
)

private val mediumContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkMediumContrast,
    onPrimary = onPrimaryDarkMediumContrast,
    primaryContainer = primaryContainerDarkMediumContrast,
    onPrimaryContainer = onPrimaryContainerDarkMediumContrast,
    secondary = secondaryDarkMediumContrast,
    onSecondary = onSecondaryDarkMediumContrast,
    secondaryContainer = secondaryContainerDarkMediumContrast,
    onSecondaryContainer = onSecondaryContainerDarkMediumContrast,
    tertiary = tertiaryDarkMediumContrast,
    onTertiary = onTertiaryDarkMediumContrast,
    tertiaryContainer = tertiaryContainerDarkMediumContrast,
    onTertiaryContainer = onTertiaryContainerDarkMediumContrast,
    error = errorDarkMediumContrast,
    onError = onErrorDarkMediumContrast,
    errorContainer = errorContainerDarkMediumContrast,
    onErrorContainer = onErrorContainerDarkMediumContrast,
    background = backgroundDarkMediumContrast,
    onBackground = onBackgroundDarkMediumContrast,
    surface = surfaceDarkMediumContrast,
    onSurface = onSurfaceDarkMediumContrast,
    surfaceVariant = surfaceVariantDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantDarkMediumContrast,
    outline = outlineDarkMediumContrast,
    outlineVariant = outlineVariantDarkMediumContrast,
    scrim = scrimDarkMediumContrast,
    inverseSurface = inverseSurfaceDarkMediumContrast,
    inverseOnSurface = inverseOnSurfaceDarkMediumContrast,
    inversePrimary = inversePrimaryDarkMediumContrast,
    surfaceDim = surfaceDimDarkMediumContrast,
    surfaceBright = surfaceBrightDarkMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowDarkMediumContrast,
    surfaceContainer = surfaceContainerDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighDarkMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkMediumContrast,
)

private val highContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkHighContrast,
    onPrimary = onPrimaryDarkHighContrast,
    primaryContainer = primaryContainerDarkHighContrast,
    onPrimaryContainer = onPrimaryContainerDarkHighContrast,
    secondary = secondaryDarkHighContrast,
    onSecondary = onSecondaryDarkHighContrast,
    secondaryContainer = secondaryContainerDarkHighContrast,
    onSecondaryContainer = onSecondaryContainerDarkHighContrast,
    tertiary = tertiaryDarkHighContrast,
    onTertiary = onTertiaryDarkHighContrast,
    tertiaryContainer = tertiaryContainerDarkHighContrast,
    onTertiaryContainer = onTertiaryContainerDarkHighContrast,
    error = errorDarkHighContrast,
    onError = onErrorDarkHighContrast,
    errorContainer = errorContainerDarkHighContrast,
    onErrorContainer = onErrorContainerDarkHighContrast,
    background = backgroundDarkHighContrast,
    onBackground = onBackgroundDarkHighContrast,
    surface = surfaceDarkHighContrast,
    onSurface = onSurfaceDarkHighContrast,
    surfaceVariant = surfaceVariantDarkHighContrast,
    onSurfaceVariant = onSurfaceVariantDarkHighContrast,
    outline = outlineDarkHighContrast,
    outlineVariant = outlineVariantDarkHighContrast,
    scrim = scrimDarkHighContrast,
    inverseSurface = inverseSurfaceDarkHighContrast,
    inverseOnSurface = inverseOnSurfaceDarkHighContrast,
    inversePrimary = inversePrimaryDarkHighContrast,
    surfaceDim = surfaceDimDarkHighContrast,
    surfaceBright = surfaceBrightDarkHighContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkHighContrast,
    surfaceContainerLow = surfaceContainerLowDarkHighContrast,
    surfaceContainer = surfaceContainerDarkHighContrast,
    surfaceContainerHigh = surfaceContainerHighDarkHighContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkHighContrast,
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TideplayTheme(dynamicColor: Boolean = false, content: @Composable () -> Unit) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            dynamicDarkColorScheme(context)
        }
        else -> darkScheme
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        motionScheme = MotionScheme.expressive(),
        shapes = TideplayShapes,
        typography = TideplayTypography,
        content = content,
    )
}
