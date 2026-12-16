package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utils.TextToSpeechHelper

data class ReadingPassageItem(
    val title: String,
    val sentences: List<String>,
    val syllables: List<List<String>> // word syllables with alternating colors
)

@Composable
fun ReadingStudioScreen(
    ttsHelper: TextToSpeechHelper,
    onBack: () -> Unit
) {
    var fontScale by remember { mutableFloatStateOf(1.0f) }
    var speechRate by remember { mutableFloatStateOf(0.9f) }

    val passages = listOf(
        ReadingPassageItem(
            title = "Minik Kedi Mırmır",
            sentences = listOf(
                "Minik kedi Mırmır, yeşil bahçede neşeyle koştu.",
                "Sütünü iştahla içti ve yumuşacık yatağında huzurla uyudu."
            ),
            syllables = listOf(
                listOf("Mi-nik", "ke-di", "Mır-mır"),
                listOf("ye-şil", "bah-çe-de", "ne-şey-le", "koş-tu")
            )
        ),
        ReadingPassageItem(
            title = "Güneş ve Bulut",
            sentences = listOf(
                "Gökyüzünde parlayan sarı güneş, neşeli bulutlara el salladı.",
                "Sevimli kuşlar neşeyle şarkı söylüyordu."
            ),
            syllables = listOf(
                listOf("Gök-yü-zün-de", "par-la-yan", "sa-rı", "gü-neş"),
                listOf("ne-şe-li", "bu-lut-la-ra", "el", "sal-la-dı")
            )
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .padding(16.dp)
    ) {
        // Top Navigation & Controls Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(vertical = 8.dp)
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Geri", tint = Color(0xFF0284C7))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Ana Sayfa", color = Color(0xFF0284C7), fontWeight = FontWeight.Bold)
            }

            // Font & Speed controls
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { if (fontScale > 0.8f) fontScale -= 0.1f }) {
                    Icon(imageVector = Icons.Default.TextDecrease, contentDescription = "Yazıyı Küçült", tint = Color(0xFF0284C7))
                }
                Text(text = "${(fontScale * 100).toInt()}%", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0284C7))
                IconButton(onClick = { if (fontScale < 1.5f) fontScale += 0.1f }) {
                    Icon(imageVector = Icons.Default.TextIncrease, contentDescription = "Yazıyı Büyüt", tint = Color(0xFF0284C7))
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Renkli Heceleme & Okuma Stüdyosu",
            fontSize = (20 * fontScale).sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Hecelere tıklayarak çevrimdışı sesli dinleyebilir, cümle cümle okuyabilirsiniz.",
            fontSize = (13 * fontScale).sp,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.weight(1f)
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
                            Text(
                                text = passage.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = (17 * fontScale).sp,
                                color = Color(0xFF0284C7)
                            )
                            IconButton(onClick = {
                                val fullText = passage.sentences.joinToString(" ")
                                ttsHelper.speak(fullText, speechRate)
                            }) {
                                Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Tamamını Dinle", tint = Color(0xFF0284C7))
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // Sentences with sentence-by-sentence reading
                        passage.sentences.forEach { sentence ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = sentence,
                                    fontSize = (15 * fontScale).sp,
                                    color = Color(0xFF334155),
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = { ttsHelper.speak(sentence, speechRate) }) {
                                    Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Cümleyi Dinle", tint = Color(0xFF059669))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Renkli Hece Analizi (Hece Hece Okuma):",
                            fontSize = (12 * fontScale).sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF64748B)
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Colored syllables with alternating colors (Blue & Green)
                        passage.syllables.forEach { wordGroup ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                wordGroup.forEachIndexed { idx, syl ->
                                    val sylColor = if (idx % 2 == 0) Color(0xFF0284C7) else Color(0xFF059669)
                                    Surface(
                                        color = sylColor.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier.clickable { ttsHelper.speak(syl, speechRate) }
                                    ) {
                                        Text(
                                            text = syl,
                                            color = sylColor,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = (14 * fontScale).sp,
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
}
