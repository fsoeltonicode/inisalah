package com.agasmus.quranfirst.presentation
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.agasmus.quranfirst.application.QuranFirstContainer
import com.agasmus.quranfirst.presentation.home.FoundationScreen
import com.agasmus.quranfirst.presentation.theme.QuranFirstTheme
@Composable
fun QuranFirstRoot(container: QuranFirstContainer, modifier: Modifier = Modifier) {
    // Dependencies enter the UI only through this composition root.
    @Suppress("UNUSED_VARIABLE") val appDependencies = container
    Surface(modifier = modifier.fillMaxSize(), color = QuranFirstTheme.colors.canvas) {
        FoundationScreen()
    }
}
