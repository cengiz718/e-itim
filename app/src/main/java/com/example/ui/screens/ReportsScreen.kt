package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ChildProfile

@Composable
fun ReportsScreen(
    activeProfile: ChildProfile,
    totalStars: Int,
    completedModulesCount: Int,
    onBack: () -> Unit
) {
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
            text = "${activeProfile.name} — Gelişim Raporu",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Akademi başarıları, kazanılan yıldızlar ve çalışma istatistikleri.",
            fontSize = 13.sp,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Toplam Yıldız", fontSize = 13.sp, color = Color(0xFF64748B))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "⭐ $totalStars", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFFF59E0B))
                }
            }

            Card(
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Tamamlanan Modül", fontSize = 13.sp, color = Color(0xFF64748B))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "🎯 $completedModulesCount", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF059669))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.BarChart, contentDescription = "Grafik", tint = Color(0xFF0284C7))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Akademi Bazlı Başarı", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F172A))
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(text = "• BİLSEM ve Zekâ Gelişimi: %85", fontSize = 14.sp, color = Color(0xFF334155))
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "• İlkokul 1. Sınıf Okuma: %90", fontSize = 14.sp, color = Color(0xFF334155))
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "• Eğlenceli Matematik: %80", fontSize = 14.sp, color = Color(0xFF334155))
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "• İngilizce Kelimeler: %75", fontSize = 14.sp, color = Color(0xFF334155))
            }
        }
    }
}
