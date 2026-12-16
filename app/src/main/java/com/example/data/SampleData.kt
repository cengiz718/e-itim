package com.example.data

object SampleData {
    val defaultProfiles = listOf(
        ChildProfile("p1", "Ceylan", 6, "owl", "Minik Bilgin"),
        ChildProfile("p2", "Efe", 7, "lion", "Süper Kaşif")
    )

    val modules = listOf(
        LessonModule(
            id = "bilsem-cikmis",
            category = "bilsem",
            title = "BİLSEM Karma Mantık & Zekâ",
            subtitle = "Görsel matris, örüntü, küp sayma ve şekil ilişkileri",
            subjectTag = "BİLSEM · 10 Soru",
            accentColor = "blue",
            iconName = "Award",
            questions = listOf(
                Question(
                    id = "b1",
                    title = "3×3 Şekil Matrisi",
                    questionText = "Tablodaki kurala göre soru işareti (?) yerine hangi şekil gelmelidir?",
                    spokenText = "Tablodaki kurala göre soru işareti yerine hangi şekil gelmelidir? Satırlara dikkat et.",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Mavi Üçgen"),
                        QuestionOption("b", "B", "Turuncu Kare"),
                        QuestionOption("c", "C", "Yeşil Daire"),
                        QuestionOption("d", "D", "Kırmızı Yıldız")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap B şıkkı: Turuncu Kare.",
                    solutionSteps = listOf(
                        "1. Adım: Her satırda sırasıyla daire, üçgen ve kare bulunuyor.",
                        "2. Adım: Üçüncü satırda eksik olan şekil turuncu renklidir."
                    )
                ),
                Question(
                    id = "b2",
                    title = "İzometrik Küp Sayma",
                    questionText = "Bu yapıda toplam kaç tane birim küp vardır?",
                    spokenText = "Bu yapıda toplam kaç tane birim küp vardır? Alttakileri de unutma.",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "3 Küp"),
                        QuestionOption("b", "B", "4 Küp"),
                        QuestionOption("c", "C", "5 Küp"),
                        QuestionOption("d", "D", "6 Küp")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap B şıkkı: 4 Küp.",
                    solutionSteps = listOf(
                        "1. Adım: Alt katta 3 yan yana küp var.",
                        "2. Adım: Üste 1 küp daha konulmuştur, toplam 4 küptür."
                    )
                )
            )
        ),
        LessonModule(
            id = "birinci-sinif-turkce",
            category = "birinci-sinif",
            title = "İlkokul 1. Sınıf Okuma & Yazma",
            subtitle = "Harf grupları, sesli heceleme ve kelime türetme",
            subjectTag = "Türkçe · 1. Sınıf",
            accentColor = "emerald",
            iconName = "BookOpen",
            questions = listOf(
                Question(
                    id = "t1",
                    title = "Hece Birleştirme",
                    questionText = "\"La-le\" heceleri birleştiğinde hangi kelime oluşur?",
                    spokenText = "La ve le heceleri birleşince hangi kelime oluşur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Lale"),
                        QuestionOption("b", "B", "Lela"),
                        QuestionOption("c", "C", "Elma"),
                        QuestionOption("d", "D", "Lila")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap A şıkkı: Lale.",
                    solutionSteps = listOf(
                        "1. Adım: La hecesi ile le hecesi yan yana gelir.",
                        "2. Adım: Lale kelimesi oluşur."
                    )
                )
            )
        ),
        LessonModule(
            id = "matematik-temel",
            category = "matematik",
            title = "Eğlenceli Matematik & Toplama",
            subtitle = "Nesnelerle toplama, çıkarma ve sayı sayma",
            subjectTag = "Matematik · 1. Sınıf",
            accentColor = "amber",
            iconName = "Hash",
            questions = listOf(
                Question(
                    id = "m1",
                    title = "Elma Toplama",
                    questionText = "Ağaçta 3 elma vardı, 2 elma daha düştü. Toplam kaç elma oldu?",
                    spokenText = "Ağaçta 3 elma vardı, 2 elma daha düştü. Toplam kaç elma oldu?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "4 Elma"),
                        QuestionOption("b", "B", "5 Elma"),
                        QuestionOption("c", "C", "6 Elma"),
                        QuestionOption("d", "D", "7 Elma")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap B şıkkı: 5 Elma.",
                    solutionSteps = listOf(
                        "1. Adım: 3 elma ile 2 elma toplanır.",
                        "2. Adım: 3 + 2 = 5 eder."
                    )
                )
            )
        ),
        LessonModule(
            id = "ingilizce-temel",
            category = "ingilizce",
            title = "İlk İngilizce Kelimeler",
            subtitle = "Renkler, hayvanlar ve günlük ifadeler",
            subjectTag = "İngilizce · Kelime Hazinesi",
            accentColor = "purple",
            iconName = "Globe",
            questions = listOf(
                Question(
                    id = "e1",
                    title = "Renkler (Colors)",
                    questionText = "\"Red\" kelimesi hangi Türkçe renk anlamına gelir?",
                    spokenText = "Red kelimesi hangi Türkçe renk anlamına gelir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mavi"),
                        QuestionOption("b", "B", "Kırmızı"),
                        QuestionOption("c", "C", "Yeşil"),
                        QuestionOption("d", "D", "Sarı")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap B şıkkı: Kırmızı.",
                    solutionSteps = listOf(
                        "1. Adım: Red İngilizce kırmızı demektir."
                    )
                )
            )
        )
    )
}
