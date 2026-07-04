/*
 * Copyright 2021 The Android Open Source Project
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

package ir.tideplay.theme

import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material3.ColorScheme
import ir.tideplay.designsystem.theme.backgroundDark
import ir.tideplay.designsystem.theme.errorContainerDark
import ir.tideplay.designsystem.theme.errorDark
import ir.tideplay.designsystem.theme.onBackgroundDarkMediumContrast
import ir.tideplay.designsystem.theme.onErrorContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.onErrorDark
import ir.tideplay.designsystem.theme.onPrimaryContainerDark
import ir.tideplay.designsystem.theme.onSecondaryContainerDark
import ir.tideplay.designsystem.theme.onSecondaryDark
import ir.tideplay.designsystem.theme.onSurfaceVariantDark
import ir.tideplay.designsystem.theme.onSurfaceVariantDarkMediumContrast
import ir.tideplay.designsystem.theme.onTertiaryDark
import ir.tideplay.designsystem.theme.outlineDark
import ir.tideplay.designsystem.theme.outlineVariantDark
import ir.tideplay.designsystem.theme.primaryContainerDark
import ir.tideplay.designsystem.theme.primaryDark
import ir.tideplay.designsystem.theme.secondaryContainerDark
import ir.tideplay.designsystem.theme.secondaryDark
import ir.tideplay.designsystem.theme.surfaceContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerHighDarkMediumContrast
import ir.tideplay.designsystem.theme.surfaceContainerLowDarkMediumContrast
import ir.tideplay.designsystem.theme.tertiaryContainerDarkMediumContrast
import ir.tideplay.designsystem.theme.tertiaryDark

internal val wearColorPalette: ColorScheme = ColorScheme(
    primary = primaryDark,
    primaryDim = primaryDark,
    onPrimary = Color(0xFF542104),
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    secondaryDim = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDarkMediumContrast,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDarkMediumContrast,
    background = backgroundDark,
    onBackground = onBackgroundDarkMediumContrast,
    onSurface = onSurfaceVariantDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantDark,
    surfaceContainer = surfaceContainerDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighDarkMediumContrast,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
)
