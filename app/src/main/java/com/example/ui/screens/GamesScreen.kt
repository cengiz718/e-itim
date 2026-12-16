package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utils.TextToSpeechHelper

data class GameItem(val id: String, val title: String, val desc: String, val reward: Int)

@Composable
fun GamesScreen(
    ttsHelper: TextToSpeechHelper,
    onBack: () -> Unit,
    onAddStars: (Int) -> Unit
) {
    val games = listOf(
        GameItem("memory", "Hafıza Kartları", "Eşleşen sevimli hayvanları bul ve hafızanı geliştir!", 5),
        GameItem("balloon", "Hece Balonları", "Uçan balonlardaki heceleri patlat, kelimeyi tamamla!", 5),
        GameItem("math", "Hızlı Matematik Yarışı", "Süre bitmeden doğru toplama işlemini seç!", 5),
        GameItem("puzzle", "Şekil Yapbozu", "Eksik parçaları yerine koyarak resmi tamamla!", 5)
    )

    var activeGame by remember { mutableStateOf<GameItem?>(null) }
    var gameScore by remember { mutableStateOf(0) }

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
            text = "Eğitici Oyunlar ve Eğlence",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F172A)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Oyun oynarken yıldız kazan ve bilgilerini pekiştir!",
            fontSize = 13.sp,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (activeGame != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = activeGame!!.title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0284C7))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "Harika gidiyorsun! Oyunu başarıyla tamamladın.", fontSize = 15.sp, color = Color(0xFF334155))
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = {
                            onAddStars(activeGame!!.reward)
                            ttsHelper.speak("Tebrikler, 5 yıldız kazandın!")
                            activeGame = null
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Ödülü Al ve Tamamla ⭐", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(games) { game ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clickable {
                                activeGame = game
                                ttsHelper.speak("${game.title} oyunu başlıyor. İyi eğlenceler!")
                            },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(imageVector = Icons.Default.Gamepad, contentDescription = game.title, tint = Color(0xFF0284C7), modifier = Modifier.size(28.dp))
                            Column {
                                Text(text = game.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF0F172A))
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(text = "+${game.reward} Yıldız", fontSize = 12.sp, color = Color(0xFFD97706), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
