/*
 * Copyright 2024 The Android Open Source Project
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

package ir.tideplay.glancewidget

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import ir.tideplay.designsystem.theme.backgroundDark
import ir.tideplay.designsystem.theme.backgroundLight
import ir.tideplay.designsystem.theme.errorContainerDark
import ir.tideplay.designsystem.theme.errorContainerLight
import ir.tideplay.designsystem.theme.errorDark
import ir.tideplay.designsystem.theme.errorLight
import ir.tideplay.designsystem.theme.inverseOnSurfaceDark
import ir.tideplay.designsystem.theme.inverseOnSurfaceLight
import ir.tideplay.designsystem.theme.inversePrimaryDark
import ir.tideplay.designsystem.theme.inversePrimaryLight
import ir.tideplay.designsystem.theme.inverseSurfaceDark
import ir.tideplay.designsystem.theme.inverseSurfaceLight
import ir.tideplay.designsystem.theme.onBackgroundDark
import ir.tideplay.designsystem.theme.onBackgroundLight
import ir.tideplay.designsystem.theme.onErrorContainerDark
import ir.tideplay.designsystem.theme.onErrorContainerLight
import ir.tideplay.designsystem.theme.onErrorDark
import ir.tideplay.designsystem.theme.onErrorLight
import ir.tideplay.designsystem.theme.onPrimaryContainerDark
import ir.tideplay.designsystem.theme.onPrimaryContainerLight
import ir.tideplay.designsystem.theme.onPrimaryDark
import ir.tideplay.designsystem.theme.onPrimaryLight
import ir.tideplay.designsystem.theme.onSecondaryContainerDark
import ir.tideplay.designsystem.theme.onSecondaryContainerLight
import ir.tideplay.designsystem.theme.onSecondaryDark
import ir.tideplay.designsystem.theme.onSecondaryLight
import ir.tideplay.designsystem.theme.onSurfaceDark
import ir.tideplay.designsystem.theme.onSurfaceLight
import ir.tideplay.designsystem.theme.onSurfaceVariantDark
import ir.tideplay.designsystem.theme.onSurfaceVariantLight
import ir.tideplay.designsystem.theme.onTertiaryContainerDark
import ir.tideplay.designsystem.theme.onTertiaryContainerLight
import ir.tideplay.designsystem.theme.onTertiaryDark
import ir.tideplay.designsystem.theme.onTertiaryLight
import ir.tideplay.designsystem.theme.outlineDark
import ir.tideplay.designsystem.theme.outlineLight
import ir.tideplay.designsystem.theme.outlineVariantDark
import ir.tideplay.designsystem.theme.outlineVariantLight
import ir.tideplay.designsystem.theme.primaryContainerDark
import ir.tideplay.designsystem.theme.primaryContainerLight
import ir.tideplay.designsystem.theme.primaryDark
import ir.tideplay.designsystem.theme.primaryLight
import ir.tideplay.designsystem.theme.scrimDark
import ir.tideplay.designsystem.theme.scrimLight
import ir.tideplay.designsystem.theme.secondaryContainerDark
import ir.tideplay.designsystem.theme.secondaryContainerLight
import ir.tideplay.designsystem.theme.secondaryDark
import ir.tideplay.designsystem.theme.secondaryLight
import ir.tideplay.designsystem.theme.surfaceBrightDark
import ir.tideplay.designsystem.theme.surfaceBrightLight
import ir.tideplay.designsystem.theme.surfaceContainerDark
import ir.tideplay.designsystem.theme.surfaceContainerHighDark
import ir.tideplay.designsystem.theme.surfaceContainerHighLight
import ir.tideplay.designsystem.theme.surfaceContainerHighestDark
import ir.tideplay.designsystem.theme.surfaceContainerHighestLight
import ir.tideplay.designsystem.theme.surfaceContainerLight
import ir.tideplay.designsystem.theme.surfaceContainerLowDark
import ir.tideplay.designsystem.theme.surfaceContainerLowLight
import ir.tideplay.designsystem.theme.surfaceContainerLowestDark
import ir.tideplay.designsystem.theme.surfaceContainerLowestLight
import ir.tideplay.designsystem.theme.surfaceDark
import ir.tideplay.designsystem.theme.surfaceDimDark
import ir.tideplay.designsystem.theme.surfaceDimLight
import ir.tideplay.designsystem.theme.surfaceLight
import ir.tideplay.designsystem.theme.surfaceVariantDark
import ir.tideplay.designsystem.theme.surfaceVariantLight
import ir.tideplay.designsystem.theme.tertiaryContainerDark
import ir.tideplay.designsystem.theme.tertiaryContainerLight
import ir.tideplay.designsystem.theme.tertiaryDark
import ir.tideplay.designsystem.theme.tertiaryLight

/**
 * Todo, this is copied from the core module. Refactor colors out of that so we can reference them.
 */
private val lightTideplayColors = lightColorScheme(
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

/**
 * Todo, this is copied from the core module. Refactor colors out of that so we can reference them.
 */
internal val DarkTideplayColors = darkColorScheme(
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
