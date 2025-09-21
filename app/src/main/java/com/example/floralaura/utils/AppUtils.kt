package com.example.floralaura.utils

import androidx.compose.runtime.compositionLocalOf
import com.example.floralaura.ui.theme.freeFlavourColors
import com.example.floralaura.utils.allScreenResponsiveness.mediumDimensions

val LocalAppDimens = compositionLocalOf { mediumDimensions }

val LocalOrientationMode = compositionLocalOf { Orientation.Potrait }

val LocalAppColors = compositionLocalOf { freeFlavourColors }