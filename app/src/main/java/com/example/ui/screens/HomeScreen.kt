package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonModule

data class CategoryCardItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val colorStart: Color,
    val colorEnd: Color
)

@Composable
fun HomeScreen(
    onSelectCategory: (String) -> Unit,
    onOpenModule: (LessonModule) -> Unit,
    modules: List<LessonModule>
) {
    val quickTools = listOf(
        CategoryCardItem("heceleme-sesli", "Renkli Heceleme", "Sesli okuma stüdyosu", Icons.Default.VolumeUp, Color(0xFF0EA5E9), Color(0xFF0284C7)),
        CategoryCardItem("egitici-oyunlar", "Eğitici Oyunlar", "Hafıza & bulmaca", Icons.Default.SportsEsports, Color(0xFFF59E0B), Color(0xFFD97706)),
        CategoryCardItem("gelisim-raporlari", "Gelişim Raporları", "Yıldızlar & ilerleme", Icons.Default.BarChart, Color(0xFF3B82F6), Color(0xFF1D4ED8)),
        CategoryCardItem("siyer-kissalar", "Siyer & Kıssalar", "2 modül · 12 soru", Icons.Default.MenuBook, Color(0xFFDC2626), Color(0xFF991B1B))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        // Welcome Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF38BDF8), Color(0xFF0284C7))
                    )
                )
                .padding(18.dp)
        ) {
            Column {
                Text(
                    text = "Merhaba Minik Ceylan! 🌟",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${modules.size} çeşit eğitim modülü, sesli okuma stüdyosu ve eğlenceli oyunlar!",
                    color = Color(0xFFE0F2FE),
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            // Quick tools section (Reading studio, Games, Reports, Siyer category)
            items(quickTools) { tool ->
                HomeCard(
                    title = tool.title,
                    subtitle = tool.subtitle,
                    badge = "Öne Çıkan",
                    icon = tool.icon,
                    colorStart = tool.colorStart,
                    colorEnd = tool.colorEnd,
                    onClick = { onSelectCategory(tool.id) }
                )
            }

            // All 20 distinct rich modules
            items(modules, key = { it.id }) { mod ->
                val colors = moduleAccentGradient(mod.accentColor)
                HomeCard(
                    title = mod.title,
                    subtitle = mod.subtitle,
                    badge = mod.subjectTag,
                    icon = moduleIcon(mod.iconName),
                    colorStart = colors.first,
                    colorEnd = colors.second,
                    onClick = { onOpenModule(mod) }
                )
            }
        }
    }
}

@Composable
private fun HomeCard(
    title: String,
    subtitle: String,
    badge: String,
    icon: ImageVector,
    colorStart: Color,
    colorEnd: Color,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val scale by animateFloatAsState(targetValue = if (isFocused) 1.04f else 1.0f, label = "card_scale")

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(142.dp)
            .scale(scale)
            .focusable(interactionSource = interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .border(
                width = if (isFocused) 4.dp else 0.dp,
                color = if (isFocused) Color(0xFFF59E0B) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isFocused) 8.dp else 4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(colors = listOf(colorStart, colorEnd)))
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.25f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Surface(
                        color = Color.White.copy(alpha = 0.22f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = badge,
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            maxLines = 1
                        )
                    }
                }
                Column {
                    Text(
                        text = title,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        maxLines = 2,
                        lineHeight = 17.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 11.sp,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

private fun moduleAccentGradient(accent: String): Pair<Color, Color> = when (accent) {
    "red" -> Color(0xFFEF4444) to Color(0xFF991B1B)
    "blue" -> Color(0xFF2563EB) to Color(0xFF1D4ED8)
    "emerald" -> Color(0xFF10B981) to Color(0xFF047857)
    "amber" -> Color(0xFFF59E0B) to Color(0xFFB45309)
    "purple" -> Color(0xFF8B5CF6) to Color(0xFF6D28D9)
    "pink" -> Color(0xFFEC4899) to Color(0xFFBE185D)
    else -> Color(0xFF0EA5E9) to Color(0xFF0369A1)
}

private fun moduleIcon(name: String): ImageVector = when (name) {
    "MenuBook" -> Icons.Default.MenuBook
    "Favorite" -> Icons.Default.Favorite
    "Award" -> Icons.Default.EmojiEvents
    "Public" -> Icons.Default.Public
    "Eco" -> Icons.Default.Eco
    "Calculate" -> Icons.Default.Calculate
    "ChangeHistory" -> Icons.Default.ChangeHistory
    "BookOpen" -> Icons.Default.AutoStories
    "Language" -> Icons.Default.Language
    "Science" -> Icons.Default.Science
    "Visibility" -> Icons.Default.Visibility
    "LocalHospital" -> Icons.Default.LocalHospital
    "Work" -> Icons.Default.Work
    "Extension" -> Icons.Default.Extension
    "Palette" -> Icons.Default.Palette
    else -> Icons.Default.School
}
