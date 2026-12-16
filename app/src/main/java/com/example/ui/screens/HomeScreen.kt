package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
    val categories = listOf(
        CategoryCardItem("bilsem", "BİLSEM & Zekâ", "Karma mantık, matris, küp sayma", Icons.Default.EmojiEvents, Color(0xFF2563EB), Color(0xFF1D4ED8)),
        CategoryCardItem("birinci-sinif", "1. Sınıf İlkokul", "Okuma, yazma ve temel beceriler", Icons.Default.MenuBook, Color(0xFF059669), Color(0xFF047857)),
        CategoryCardItem("heceleme-sesli", "Renkli Heceleme", "Hece büyütme ve sesli okuma stüdyosu", Icons.Default.VolumeUp, Color(0xFFD97706), Color(0xFFB45309)),
        CategoryCardItem("matematik", "Eğlenceli Matematik", "Toplama, çıkarma ve sayılar", Icons.Default.Calculate, Color(0xFF7C3AED), Color(0xFF6D28D9)),
        CategoryCardItem("ingilizce", "İngilizce Kelimeler", "Renkler, hayvanlar ve temel diyaloglar", Icons.Default.Language, Color(0xFFDB2777), Color(0xFFBE185D)),
        CategoryCardItem("egitici-oyunlar", "Eğitici Oyunlar", "Hafıza, bulmaca ve etkileşimli oyunlar", Icons.Default.SportsEsports, Color(0xFF0284C7), Color(0xFF0369A1)),
        CategoryCardItem("islami-egitim", "Değerler Eğitimi", "Dualar, elifba ve güzel ahlak", Icons.Default.Favorite, Color(0xFF10B981), Color(0xFF059669)),
        CategoryCardItem("gelisim-raporlari", "Gelişim Raporları", "Çözülen sorular ve günlük ilerleme", Icons.Default.BarChart, Color(0xFFF59E0B), Color(0xFFD97706))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp)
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
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "Merhaba Minik Bilgin! 🌟",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Bugün hangi maceraya atılmak istersin? Eğlenerek öğrenelim!",
                    color = Color(0xFFE0F2FE),
                    fontSize = 14.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Eğitim Kategorileri",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color = Color(0xFF0F172A)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(categories) { cat ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp)
                        .clickable { onSelectCategory(cat.id) },
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(cat.colorStart, cat.colorEnd)
                                )
                            )
                            .padding(16.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color.White.copy(alpha = 0.25f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = cat.icon,
                                    contentDescription = cat.title,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = cat.title,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = cat.subtitle,
                                    color = Color.White.copy(alpha = 0.85f),
                                    fontSize = 11.sp,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
