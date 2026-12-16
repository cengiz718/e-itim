package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlinx.coroutines.delay
import kotlin.random.Random

data class Particle(
    var x: Float,
    var y: Float,
    var vx: Float,
    var vy: Float,
    var size: Float,
    var color: Color,
    var rotation: Float,
    var vRot: Float,
    var alpha: Float
)

@Composable
fun AntigravityConfettiOverlay(
    trigger: Int,
    modifier: Modifier = Modifier
) {
    var particles by remember { mutableStateOf<List<Particle>>(emptyList()) }
    var active by remember { mutableStateOf(false) }

    LaunchedEffect(trigger) {
        if (trigger > 0) {
            val list = mutableListOf<Particle>()
            val colors = listOf(
                Color(0xFF38BDF8),
                Color(0xFFF59E0B),
                Color(0xFF4ADE80),
                Color(0xFFEC4899),
                Color(0xFF8B5CF6)
            )
            // Spawn from center-bottom or center
            for (i in 0 until 45) {
                val angle = Random.nextFloat() * kotlin.math.PI.toFloat() * 2f
                val speed = Random.nextFloat() * 12f + 4f
                list.add(
                    Particle(
                        x = 500f, // will be centered relative to canvas width
                        y = 800f,
                        vx = kotlin.math.cos(angle) * speed,
                        vy = kotlin.math.sin(angle) * speed - 6f, // initial upward burst
                        size = Random.nextFloat() * 16f + 8f,
                        color = colors[Random.nextInt(colors.size)],
                        rotation = Random.nextFloat() * 360f,
                        vRot = Random.nextFloat() * 10f - 5f,
                        alpha = 1.0f
                    )
                )
            }
            particles = list
            active = true

            // Animation loop for antigravity physics
            val startTime = System.currentTimeMillis()
            while (System.currentTimeMillis() - startTime < 2000) {
                particles = particles.map { p ->
                    p.copy(
                        x = p.x + p.vx,
                        y = p.y + p.vy,
                        vy = p.vy - 0.25f, // antigravity upward float force
                        vx = p.vx * 0.96f, // friction
                        rotation = p.rotation + p.vRot,
                        alpha = (1.0f - (System.currentTimeMillis() - startTime) / 2000f).coerceIn(0f, 1f)
                    )
                }
                delay(16)
            }
            active = false
        }
    }

    if (active) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            particles.forEach { p ->
                val drawX = cx + (p.x - 500f) * (size.width / 1000f)
                val drawY = cy + (p.y - 800f) * (size.height / 1600f)
                rotate(p.rotation, pivot = Offset(drawX, drawY)) {
                    drawRect(
                        color = p.color.copy(alpha = p.alpha),
                        topLeft = Offset(drawX - p.size / 2f, drawY - p.size / 2f),
                        size = androidx.compose.ui.geometry.Size(p.size, p.size * 1.5f)
                    )
                }
            }
        }
    }
}
