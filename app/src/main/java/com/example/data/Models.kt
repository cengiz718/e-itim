package com.example.data

data class ChildProfile(
    val id: String,
    val name: String,
    val age: Int,
    val avatar: String,
    val badge: String
)

data class ParentSettings(
    val soundEffects: Boolean = true,
    val autoRead: Boolean = true,
    val speechRate: Float = 0.9f,
    val fontScale: Float = 1.0f,
    val pinCode: String = "1234",
    val dailyLimitMinutes: Int = 45
)

data class QuestionOption(
    val id: String,
    val label: String,
    val text: String
)

data class Question(
    val id: String,
    val title: String,
    val questionText: String,
    val spokenText: String,
    val difficulty: String = "Kolay",
    val options: List<QuestionOption>,
    val correctIndex: Int,
    val solutionSummary: String,
    val solutionSteps: List<String>
)

data class LessonModule(
    val id: String,
    val category: String,
    val title: String,
    val subtitle: String,
    val subjectTag: String,
    val accentColor: String,
    val iconName: String,
    val questions: List<Question>
)

data class OkulumStore(
    val profiles: List<ChildProfile>,
    val activeProfileId: String,
    val settings: ParentSettings,
    val completedModuleIds: List<String>,
    val solvedQuestionIds: List<String>,
    val totalStars: Int,
    val studySecondsToday: Int
)
