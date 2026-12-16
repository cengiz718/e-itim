package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ParentSettings

@Composable
fun ParentPanelScreen(
    settings: ParentSettings,
    onUpdateSettings: (ParentSettings) -> Unit,
    onBack: () -> Unit
) {
    var enteredPin by remember { mutableStateOf("") }
    var isAuthenticated by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf(false) }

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

        Spacer(modifier = Modifier.height(16.dp))

        if (!isAuthenticated) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(imageVector = Icons.Default.Lock, contentDescription = "Kilit", tint = Color(0xFF0284C7), modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "Ebeveyn Kontrol Paneli", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Devam etmek için ebeveyn şifresini girin (Varsayılan: 1234)", fontSize = 13.sp, color = Color(0xFF64748B))
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = enteredPin,
                        onValueChange = {
                            enteredPin = it
                            errorMessage = false
                        },
                        label = { Text("Şifre PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (errorMessage) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Hatalı şifre! Lütfen tekrar deneyin.", color = Color(0xFFDC2626), fontSize = 13.sp)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {
                            if (enteredPin == settings.pinCode) {
                                isAuthenticated = true
                            } else {
                                errorMessage = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Giriş Yap", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        } else {
            Text(
                text = "Ebeveyn Ayarları ve Yönetim",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0F172A)
            )
            Spacer(modifier = Modifier.height(16.dp))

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
                        Column {
                            Text(text = "Ses Efektleri", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F172A))
                            Text(text = "Etkileşimli buton ve başarı sesleri", fontSize = 13.sp, color = Color(0xFF64748B))
                        }
                        Switch(
                            checked = settings.soundEffects,
                            onCheckedChange = { onUpdateSettings(settings.copy(soundEffects = it)) }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Divider(color = Color(0xFFF1F5F9))
                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(text = "Otomatik Sesli Okuma", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F172A))
                            Text(text = "Soruların otomatik seslendirilmesi", fontSize = 13.sp, color = Color(0xFF64748B))
                        }
                        Switch(
                            checked = settings.autoRead,
                            onCheckedChange = { onUpdateSettings(settings.copy(autoRead = it)) }
                        )
                    }
                }
            }
        }
    }
}
