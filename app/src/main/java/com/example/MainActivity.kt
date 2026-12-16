package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.LessonModule
import com.example.data.ParentSettings
import com.example.data.SampleData
import com.example.ui.components.TopBar
import com.example.ui.screens.*
import com.example.ui.theme.MinikCeylanTheme
import com.example.utils.TextToSpeechHelper

class MainActivity : ComponentActivity() {
    private lateinit var ttsHelper: TextToSpeechHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ttsHelper = TextToSpeechHelper(this)

        setContent {
            MinikCeylanTheme {
                var currentScreen by remember { mutableStateOf("home") } // home, category, lesson, reading, games, parent, reports
                var selectedCategoryId by remember { mutableStateOf("") }
                var activeModule by remember { mutableStateOf<LessonModule?>(null) }
                
                var activeProfile = SampleData.defaultProfiles[0]
                var totalStars by remember { mutableIntStateOf(12) }
                var completedModulesCount by remember { mutableIntStateOf(3) }
                var settings by remember { mutableStateOf(ParentSettings()) }

                BackHandler(enabled = currentScreen != "home") {
                    ttsHelper.stop()
                    currentScreen = if (currentScreen == "lesson" && selectedCategoryId.isNotEmpty()) {
                        "category"
                    } else {
                        "home"
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        TopBar(
                            activeProfile = activeProfile,
                            totalStars = totalStars,
                            onNavigateHome = { currentScreen = "home" },
                            onOpenParentPanel = { currentScreen = "parent" },
                            onOpenReports = { currentScreen = "reports" }
                        )

                        Box(modifier = Modifier.weight(1f)) {
                            when (currentScreen) {
                                "home" -> {
                                    HomeScreen(
                                        onSelectCategory = { catId ->
                                            if (catId == "heceleme-sesli") {
                                                currentScreen = "reading"
                                            } else if (catId == "egitici-oyunlar") {
                                                currentScreen = "games"
                                            } else if (catId == "gelisim-raporlari") {
                                                currentScreen = "reports"
                                            } else {
                                                selectedCategoryId = catId
                                                currentScreen = "category"
                                            }
                                        },
                                        onOpenModule = { mod ->
                                            activeModule = mod
                                            currentScreen = "lesson"
                                        },
                                        modules = emptyList()
                                    )
                                }
                                "category" -> {
                                    CategoryScreen(
                                        categoryId = selectedCategoryId,
                                        modules = SampleData.modules,
                                        onBack = { currentScreen = "home" },
                                        onOpenModule = { mod ->
                                            activeModule = mod
                                            currentScreen = "lesson"
                                        }
                                    )
                                }
                                "lesson" -> {
                                    if (activeModule != null) {
                                        LessonPlayerScreen(
                                            module = activeModule!!,
                                            ttsHelper = ttsHelper,
                                            onBack = { currentScreen = "home" },
                                            onCompleteModule = { score ->
                                                totalStars += score
                                                completedModulesCount++
                                            }
                                        )
                                    }
                                }
                                "reading" -> {
                                    ReadingStudioScreen(
                                        ttsHelper = ttsHelper,
                                        onBack = { currentScreen = "home" }
                                    )
                                }
                                "games" -> {
                                    GamesScreen(
                                        ttsHelper = ttsHelper,
                                        onBack = { currentScreen = "home" },
                                        onAddStars = { stars -> totalStars += stars }
                                    )
                                }
                                "parent" -> {
                                    ParentPanelScreen(
                                        settings = settings,
                                        onUpdateSettings = { settings = it },
                                        onBack = { currentScreen = "home" }
                                    )
                                }
                                "reports" -> {
                                    ReportsScreen(
                                        activeProfile = activeProfile,
                                        totalStars = totalStars,
                                        completedModulesCount = completedModulesCount,
                                        onBack = { currentScreen = "home" }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        ttsHelper.shutdown()
    }
}
