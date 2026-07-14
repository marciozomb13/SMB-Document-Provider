package com.wa2c.android.cifsdocumentsprovider.presentation.ui.common

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wa2c.android.cifsdocumentsprovider.presentation.R

object Theme {

    private val OutfitFontFamily = FontFamily(
        Font(R.font.outfit_regular, FontWeight.Normal),
        Font(R.font.outfit_medium, FontWeight.Medium),
        Font(R.font.outfit_bold, FontWeight.Bold),
    )

    private val DarkColors = darkColorScheme(
        primary = Color(0xFFFFB85E),
        onPrimary = Color(0xFF482900),
        primaryContainer = Color(0xFF673D00),
        onPrimaryContainer = Color(0xFFFFDDB8),
        secondary = Color(0xFFE1C19F),
        onSecondary = Color(0xFF402C14),
        secondaryContainer = Color(0xFF594229),
        onSecondaryContainer = Color(0xFFFEDDBE),
        tertiary = Color(0xFFBDCBB0),
        onTertiary = Color(0xFF283421),
        tertiaryContainer = Color(0xFF3E4B36),
        onTertiaryContainer = Color(0xFFD9E7CB),
        error = Color(0xFFFFB4AB),
        errorContainer = Color(0xFF93000A),
        onError = Color(0xFF690005),
        onErrorContainer = Color(0xFFFFDAD6),
        background = Color(0xFF201B16),
        onBackground = Color(0xFFECE0D5),
        surface = Color(0xFF201B16),
        onSurface = Color(0xFFECE0D5),
        surfaceVariant = Color(0xFF51453A),
        onSurfaceVariant = Color(0xFFD5C4B5),
        outline = Color(0xFF9E8E81),
        inverseOnSurface = Color(0xFF201B16),
        inverseSurface = Color(0xFFECE0D5),
        inversePrimary = Color(0xFF885200),
        surfaceTint = Color(0xFFFFB85E),
        outlineVariant = Color(0xFF51453A),
        scrim = Color(0xFF000000),
    )

    private val LightColors = lightColorScheme(
        primary = Color(0xFF885200),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFDDB8),
        onPrimaryContainer = Color(0xFF2B1700),
        secondary = Color(0xFF725A41),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFEDDBE),
        onSecondaryContainer = Color(0xFF291805),
        tertiary = Color(0xFF55634C),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFD9E7CB),
        onTertiaryContainer = Color(0xFF131F0D),
        error = Color(0xFFBA1A1A),
        errorContainer = Color(0xFFFFDAD6),
        onError = Color(0xFFFFFFFF),
        onErrorContainer = Color(0xFF410002),
        background = Color(0xFFFFFBFF),
        onBackground = Color(0xFF201B16),
        surface = Color(0xFFFFFBFF),
        onSurface = Color(0xFF201B16),
        surfaceVariant = Color(0xFFF1E0D0),
        onSurfaceVariant = Color(0xFF51453A),
        outline = Color(0xFF837569),
        inverseOnSurface = Color(0xFFF9EFE7),
        inverseSurface = Color(0xFF362F2A),
        inversePrimary = Color(0xFFFFB85E),
        surfaceTint = Color(0xFF885200),
        outlineVariant = Color(0xFFD5C4B5),
        scrim = Color(0xFF000000),
    )

    object Colors {
        /** Uncheck */
        val CheckUc = Color(0xFF909090)
        /** Check result OK */
        val CheckOk = Color(0xFF30C030)
        /** Check result Warning */
        val CheckWn = Color(0xFFC0C030)
        /** Check result Ng */
        val CheckNg = Color(0xFFC03030)

        /** Loading backgrouind */
        val LoadingBackground = Color(0x80000000)
    }

    object Sizes {
        val SS = 4.dp
        val S = 8.dp
        val M = 16.dp

        val ScreenMargin = M
        val Button = 48.dp
    }

    private val Typography = Typography(
        bodyLarge = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.25.sp
        ),
        bodySmall = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.4.sp
        ),
        titleLarge = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp
        ),
        titleMedium = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.15.sp
        ),
        titleSmall = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp
        ),
        labelLarge = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            letterSpacing = 0.1.sp
        ),
        labelMedium = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        ),
        labelSmall = TextStyle(
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        )
    )

    private val Shapes = Shapes(
        extraSmall = RoundedCornerShape(4.dp),
        small = RoundedCornerShape(8.dp),
        medium = RoundedCornerShape(12.dp),
        large = RoundedCornerShape(16.dp),
        extraLarge = RoundedCornerShape(28.dp)
    )

    @Composable
    fun AppTheme(
        darkTheme: Boolean = isSystemInDarkTheme(),
        dynamicColor: Boolean = true,
        content: @Composable () -> Unit
    ) {
        val colorScheme = when {
            (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) -> {
                val context = LocalContext.current
                if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
            }
            darkTheme -> DarkColors
            else -> LightColors
        }

        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = {
                Surface(content = content)
            }
        )
    }
}
