package com.example.data

object SampleData {
    val defaultProfiles = listOf(
        ChildProfile("p1", "Ceylan", 6, "owl", "Minik Bilgin"),
        ChildProfile("p2", "Efe", 7, "lion", "Süper Kaşif")
    )

    // 20 distinct, rich, handcrafted educational modules (120 unique Turkish questions)
    val modules: List<LessonModule> = buildList {
        addAll(ModulesPart1.list) // 7 modules
        addAll(ModulesPart2.list) // 7 modules
        addAll(ModulesPart3.list) // 6 modules
    }
}
