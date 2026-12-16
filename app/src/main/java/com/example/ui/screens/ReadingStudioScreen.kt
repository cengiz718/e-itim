package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utils.TextToSpeechHelper

data class ReadingPassageItem(
    val title: String,
    val text: String,
    val syllables: List<String>
)

@Composable
fun ReadingStudioScreen(
    ttsHelper: TextToSpeechHelper,
    onBack: () -> Unit
) {
    val passages = listOf(
        ReadingPassageItem(
            "Minik Kedi Mırmır",
            "Minik kedi Mırmır, yeşil bahçede neşeyle koştu. Sütünü içti ve yumuşacık yatağında uyudu.",
            listOf("Mi-nik", "ke-di", "Mır-mır", "ye-şil", "bah-çe-de", "ne-şey-le", "koş-tu")
        ),
        ReadingPassageItem(
            "Güneş ve Bulut",
            "Gökyüzünde parlayan sarı güneş, neşeli bulutlara el salladı. Kuşlar şarkı söylüyordu.",
            listOf("Gü-neş", "pa-rla-yan", "sa-rı", "ne-şe-li", "bu-lut-lar", "kuş-lar")
        ),
        ReadingPassageItem(
            "Okul Heyecanı",
            "Sabah erken kalktık. Çantamızı hazırladık ve öğretmenimize gülümseyerek merhaba dedik.",
            listOf("Sa-bah", "er-ken", "çal-tık", "çan-ta-mız", "öğ-ret-men", "mer-ha-ba")
        )
    )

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
            text = "Renkli Heceleme ve Sesli Okuma Stüdyosu",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Hecelere tıklayarak sesli dinleyebilir, okumanı geliştirebilirsin.",
            fontSize = 13.sp,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(passages) { passage ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = passage.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0284C7))
                            IconButton(onClick = { ttsHelper.speak(passage.text) }) {
                                Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Parçayı Dinle", tint = Color(0xFF0284C7))
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = passage.text, fontSize = 15.sp, color = Color(0xFF334155), lineHeight = 22.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(text = "Örnek Heceler:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF64748B))
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            passage.syllables.take(5).forEach { syl ->
                                Surface(
                                    color = Color(0xFFE0F2FE),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.clickable { ttsHelper.speak(syl) }
                                ) {
                                    Text(
                                        text = syl,
                                        color = Color(0xFF0284C7),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
