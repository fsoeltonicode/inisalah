package com.agasmus.quranfirst.presentation.theme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
private val LocalQuranFirstColors = staticCompositionLocalOf { QuranFirstColors() }
private val LightScheme = lightColorScheme(
    primary = Color(0xFF426B50),
    onPrimary = Color.White,
    background = Color(0xFFF8FAF7),
    onBackground = Color(0xFF1E2A22),
    surface = Color.White,
    onSurface = Color(0xFF1E2A22),
    outline = Color(0xFFE2E9E1)
)
object QuranFirstTheme {
    val colors: QuranFirstColors
        @Composable get() = LocalQuranFirstColors.current
}
@Composable
fun QuranFirstTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalQuranFirstColors provides QuranFirstColors()) {
        MaterialTheme(colorScheme = LightScheme, content = content)
    }
}
