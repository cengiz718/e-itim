package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonModule

@Composable
fun CategoryScreen(
    categoryId: String,
    modules: List<LessonModule>,
    onBack: () -> Unit,
    onOpenModule: (LessonModule) -> Unit
) {
    val filteredModules = modules.filter { it.category == categoryId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clickable { onBack() }
                .padding(vertical = 8.dp)
        ) {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Geri", tint = Color(0xFF0284C7))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Ana Sayfaya Dön", color = Color(0xFF0284C7), fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = when(categoryId) {
                "bilsem" -> "BİLSEM & Zekâ Gelişimi"
                "birinci-sinif" -> "İlkokul 1. Sınıf Dersleri"
                "matematik" -> "Eğlenceli Matematik"
                "ingilizce" -> "İngilizce Kelimeler"
                "siyer-kissalar" -> "Siyer, Kur'an Kıssaları ve Hadisler"
                "ahlak-degerler" -> "Güzel Ahlak ve Değerler"
                "uzay-doga" -> "Uzay ve Doğa Keşfi"
                "hayvanlar-bitkiler" -> "Hayvanlar ve Bitkiler"
                "geometri" -> "Geometri Dünyası"
                "bilim-kesif" -> "Fen ve Basit Deneyler"
                "dikkat-aktiviteleri" -> "Dikkat ve Hafıza"
                "trafik-saglik" -> "Trafik, Güvenlik ve Sağlık"
                "hayat-sosyal" -> "Hayat Bilgisi ve Meslekler"
                "bilmece-yapboz" -> "Bilmece, Bulmaca ve Yapboz"
                "duygu-sanat" -> "Duygular, Müzik ve Sanat"
                else -> "Eğitim Modülleri"
            },
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredModules.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Bu kategoride henüz modül bulunmuyor.", color = Color(0xFF64748B))
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredModules) { mod ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenModule(mod) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Surface(
                                    color = Color(0xFFE0F2FE),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = mod.subjectTag,
                                        color = Color(0xFF0284C7),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = mod.title,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F172A)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = mod.subtitle,
                                    fontSize = 13.sp,
                                    color = Color(0xFF64748B)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(Color(0xFF0284C7)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Başla",
                                    tint = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
