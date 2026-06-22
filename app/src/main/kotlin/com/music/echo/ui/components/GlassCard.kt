package com.sonara.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.hazeChild
import dev.chrisbanes.haze.HazeStyle
import com.sonara.music.LocalHazeState

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(28.dp),
    intensity: Float = 0.6f, // Premium Glass default
    content: @Composable BoxScope.() -> Unit
) {
    val hazeState = LocalHazeState.current
    val blurRadius = 18.dp * intensity
    val alpha = 0.08f + (0.1f * intensity)
    
    Box(
        modifier = modifier
            .shadow(
                elevation = 16.dp, 
                shape = shape, 
                ambientColor = Color.Black.copy(alpha = 0.05f), 
                spotColor = Color.Black.copy(alpha = 0.1f)
            )
            .clip(shape)
            .hazeChild(
                state = hazeState,
                style = HazeStyle(
                    tint = dev.chrisbanes.haze.HazeTint(Color.White.copy(alpha = 0.08f)),
                    blurRadius = blurRadius,
                    noiseFactor = 0.05f
                )
            )
            .background(Color.White.copy(alpha = 0.08f))
            .border(0.5.dp, Color.White.copy(alpha = 0.1f), shape)
    ) {
        content()
    }
}
