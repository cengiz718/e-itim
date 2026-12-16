package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun WiseOwlMascot(
    isCelebrating: Boolean,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mascot")
    
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )

    val scaleAnim by animateFloatAsState(
        targetValue = if (isCelebrating) 1.25f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "celebrate_scale"
    )

    Box(
        modifier = modifier
            .size(90.dp)
            .scale(scaleAnim),
        contentAlignment = Alignment.Center
    ) {
        // Particle effects when celebrating
        if (isCelebrating) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val particleCount = 12
                for (i in 0 until particleCount) {
                    val angle = (i * 30f) * (Math.PI / 180f)
                    val distance = 45f + (i % 3) * 8f
                    val x = center.x + (distance * kotlin.math.cos(angle)).toFloat()
                    val y = center.y + (distance * kotlin.math.sin(angle)).toFloat()
                    val color = listOf(Color(0xFFF59E0B), Color(0xFF38BDF8), Color(0xFF4ADE80), Color(0xFFEC4899))[i % 4]
                    drawCircle(color = color, radius = 5.dp.toPx(), center = androidx.compose.ui.geometry.Offset(x, y))
                }
            }
        }

        // Owl Body & Head
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(Color(0xFFD97706)),
            contentAlignment = Alignment.Center
        ) {
            // Big Happy Eyes
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F172A))
                    )
                }
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F172A))
                    )
                }
            }
        }
    }
}
