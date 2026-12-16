package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonModule
import com.example.ui.components.AntigravityConfettiOverlay
import com.example.ui.components.WiseOwlMascot
import com.example.utils.TextToSpeechHelper

@Composable
fun LessonPlayerScreen(
    module: LessonModule,
    ttsHelper: TextToSpeechHelper,
    onBack: () -> Unit,
    onCompleteModule: (Int) -> Unit
) {
    var currentIndex by remember { mutableStateOf(0) }
    var selectedOptionIndex by remember { mutableStateOf<Int?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var isCorrectAnswer by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var confettiTrigger by remember { mutableIntStateOf(0) }

    val currentQuestion = if (currentIndex < module.questions.size) module.questions[currentIndex] else null

    LaunchedEffect(currentIndex) {
        currentQuestion?.let {
            ttsHelper.speak(it.spokenText)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
                Text(text = "Modüllere Dön", color = Color(0xFF0284C7), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Animated Wise Owl Mascot with celebratory physics & particle effects
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                WiseOwlMascot(isCelebrating = isAnswered && isCorrectAnswer)
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (isFinished || currentQuestion == null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🎉 Tebrikler!", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF059669))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "${module.title} modülünü başarıyla tamamladın.", fontSize = 16.sp, color = Color(0xFF64748B))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(text = "Kazanılan Puan: $score / ${module.questions.size}", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0284C7))
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = {
                                onCompleteModule(score)
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(text = "Ana Sayfaya Dön", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${currentIndex + 1} / ${module.questions.size}. Soru",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF64748B)
                    )
                    IconButton(
                        onClick = { ttsHelper.speak(currentQuestion.spokenText) }
                    ) {
                        Icon(imageVector = Icons.Default.VolumeUp, contentDescription = "Seslendir", tint = Color(0xFF0284C7))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / module.questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = Color(0xFF0284C7),
                    trackColor = Color(0xFFE0F2FE)
                )

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = currentQuestion.title,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0xFF0F172A)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = currentQuestion.questionText,
                                    fontSize = 15.sp,
                                    color = Color(0xFF334155)
                                )
                            }
                        }
                    }

                    items(currentQuestion.options.size) { optIdx ->
                        val option = currentQuestion.options[optIdx]
                        val isSelected = selectedOptionIndex == optIdx
                        val isCorrect = optIdx == currentQuestion.correctIndex

                        val cardBg = when {
                            isAnswered && isCorrect -> Color(0xFFDCFCE7)
                            isAnswered && isSelected && !isCorrect -> Color(0xFFFEE2E2)
                            isSelected -> Color(0xFFE0F2FE)
                            else -> Color.White
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(!isAnswered) {
                                    selectedOptionIndex = optIdx
                                    isAnswered = true
                                    val correct = optIdx == currentQuestion.correctIndex
                                    isCorrectAnswer = correct
                                    if (correct) {
                                        score++
                                        confettiTrigger++
                                        ttsHelper.speak("Harika! Doğru cevap.")
                                    } else {
                                        ttsHelper.speak("Yanlış cevap. Doğru olanı inceleyelim.")
                                    }
                                },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFF0284C7)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = option.label, color = Color.White, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(text = option.text, fontSize = 15.sp, color = Color(0xFF0F172A), fontWeight = FontWeight.Medium)
                            }
                        }
                    }

                    if (isAnswered) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = currentQuestion.solutionSummary,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF92400E)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    currentQuestion.solutionSteps.forEach { step ->
                                        Text(text = step, fontSize = 13.sp, color = Color(0xFF78350F))
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (isAnswered) {
                    Button(
                        onClick = {
                            selectedOptionIndex = null
                            isAnswered = false
                            isCorrectAnswer = false
                            if (currentIndex + 1 < module.questions.size) {
                                currentIndex++
                            } else {
                                isFinished = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF059669)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (currentIndex + 1 < module.questions.size) "Sonraki Soru 👉" else "Sonuçları Gör 🏆",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }

        // Antigravity Confetti Explosion Overlay
        AntigravityConfettiOverlay(trigger = confettiTrigger, modifier = Modifier.fillMaxSize())
    }
}
