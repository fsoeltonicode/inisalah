package com.agasmus.quranfirst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.agasmus.quranfirst.presentation.QuranFirstRoot
import com.agasmus.quranfirst.presentation.theme.QuranFirstTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as QuranFirstApplication).container
        setContent { QuranFirstTheme { QuranFirstRoot(container = container) } }
    }
}
