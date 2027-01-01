package com.agasmus.quranfirst.presentation.home
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.agasmus.quranfirst.presentation.theme.QuranFirstTheme
@Composable
fun FoundationScreen() {
    val colors = QuranFirstTheme.colors
    Box(
        modifier = Modifier.fillMaxSize().background(colors.canvas).padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.Start, verticalArrangement = Arrangement.Center) {
            Box(
                modifier = Modifier.clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(colors.surfaceSoft, colors.accent.copy(alpha = 0.24f), colors.canvas)))
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                Text("QF", color = colors.primaryDeep, style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.height(28.dp))
            Text("Quran First", color = colors.textPrimary, fontSize = 34.sp, lineHeight = 40.sp)
            Spacer(Modifier.height(10.dp))
            Text("A calmer space to stay close to the Quran.", color = colors.textSecondary, fontSize = 16.sp, lineHeight = 24.sp)
            Spacer(Modifier.height(24.dp))
            Text("Project foundation ready", color = colors.primary, style = MaterialTheme.typography.labelLarge)
        }
    }
}
