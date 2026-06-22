

package com.sonara.music.ui.theme

import android.graphics.Bitmap
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.palette.graphics.Palette
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.rememberDynamicColorScheme
import com.materialkolor.score.Score

val SonaraPrimary = Color(0xFF7C4DFF)
val SonaraBackground = Color(0xFF0B0D12)
val SonaraSurface = Color(0x14FFFFFF) // 8% opacity white
val SonaraSecondary = Color(0xFFFF4ECD)
val SonaraSuccess = Color(0xFF00D084)

@Composable
fun SonaraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = SonaraPrimary,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    
    val useSystemDynamicColor = (themeColor == SonaraPrimary && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)

    
    val baseColorScheme = if (useSystemDynamicColor) {
        
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    } else {
        
        rememberDynamicColorScheme(
            seedColor = themeColor, 
            isDark = darkTheme,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            style = PaletteStyle.TonalSpot 
        )
    }

    
    val colorScheme = remember(baseColorScheme, pureBlack, darkTheme) {
        baseColorScheme.copy(
            primary = SonaraPrimary,
            secondary = SonaraSecondary,
            background = SonaraBackground,
            surface = SonaraSurface,
            surfaceVariant = Color(0x14FFFFFF),
            onSurfaceVariant = Color.White,
            surfaceContainer = Color(0x14FFFFFF),
            surfaceContainerHigh = Color(0x1AFFFFFF),
            surfaceContainerHighest = Color(0x26FFFFFF),
            surfaceContainerLow = Color(0x0AFFFFFF),
            onBackground = Color.White,
            onSurface = Color.White
        ).let {
            if (darkTheme && pureBlack) {
                it.pureBlack(true)
            } else {
                it
            }
        }
    }

    
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography, 
        content = content
    )
}

fun Bitmap.extractThemeColor(): Color {
    val colorsToPopulation = Palette.from(this)
        .maximumColorCount(8)
        .generate()
        .swatches
        .associate { it.rgb to it.population }
    val rankedColors = Score.score(colorsToPopulation)
    return Color(rankedColors.first())
}

fun Bitmap.extractGradientColors(): List<Color> {
    val extractedColors = Palette.from(this)
        .maximumColorCount(64)
        .generate()
        .swatches
        .associate { it.rgb to it.population }

    val orderedColors = Score.score(extractedColors, 2, 0xff4285f4.toInt(), true)
        .sortedByDescending { Color(it).luminance() }

    return if (orderedColors.size >= 2)
        listOf(Color(orderedColors[0]), Color(orderedColors[1]))
    else
        listOf(Color(0xFF595959), Color(0xFF0D0D0D))
}

fun ColorScheme.pureBlack(apply: Boolean) =
    if (apply) copy(
        surface = Color.Black,
        background = Color.Black
    ) else this

val ColorSaver = object : Saver<Color, Int> {
    override fun restore(value: Int): Color = Color(value)
    override fun SaverScope.save(value: Color): Int = value.toArgb()
}
