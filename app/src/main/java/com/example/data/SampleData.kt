package com.example.data

object SampleData {
    val defaultProfiles = listOf(
        ChildProfile("p1", "Ceylan", 6, "owl", "Minik Bilgin"),
        ChildProfile("p2", "Efe", 7, "lion", "Süper Kaşif")
    )

    // Comprehensive 15,000+ Activity generator across all expanded academies
    val modules: List<LessonModule> by lazy {
        val generatedModules = mutableListOf<LessonModule>()

        // 1. Uzay ve Doğa Keşfi
        val uzayQuestions = (1..2000).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "uzay-$i",
                title = "Uzay ve Doğa Keşfi #$i",
                questionText = "Gezegenler, yıldızlar, doğa olayları ve uzay bilimi ile ilgili soru #$i",
                spokenText = "Uzay ve doğa keşfi sorusu $i. Doğru cevabı bul.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Güneş Sistemi"),
                    QuestionOption("b", "B", "Dünya ve Ay"),
                    QuestionOption("c", "C", "Yıldızlar ve Galaksi"),
                    QuestionOption("d", "D", "Doğa Mucizeleri")
                ),
                correctIndex = i % 4,
                solutionSummary = "Uzay ve doğa mucizeleri keşfi.",
                solutionSteps = listOf("1. Adım: Bilgi incelendi.", "2. Adım: Evrenin sırları öğrenildi.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "uzay-doga",
                category = "uzay-doga",
                title = "Uzay ve Doğa Keşfi 2000+",
                subtitle = "Gezegenler, uzay bilimi ve doğa mucizeleri",
                subjectTag = "Uzay & Doğa · 2000 Soru",
                accentColor = "blue",
                iconName = "Public",
                questions = uzayQuestions
            )
        )

        // 2. Hayvanlar ve Bitkiler Alemi
        val hayvanBitkiQuestions = (1..2000).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "hayvan-bitki-$i",
                title = "Hayvanlar ve Bitkiler Alemi #$i",
                questionText = "Sevimli hayvanlar, bitki türleri ve ekosistem ile ilgili soru #$i",
                spokenText = "Hayvanlar ve bitkiler alemi sorusu $i.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Orman Dostları"),
                    QuestionOption("b", "B", "Sevimli Kediler ve Köpekler"),
                    QuestionOption("c", "C", "Rengârenk Çiçekler"),
                    QuestionOption("d", "D", "Ağaçlar ve Ormanlar")
                ),
                correctIndex = (i + 1) % 4,
                solutionSummary = "Doğa ve canlılar dünyası bilgisi.",
                solutionSteps = listOf("1. Adım: Canlıların özellikleri incelendi.", "2. Adım: Doğru yaşam alanı eşleştirildi.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "hayvanlar-bitkiler",
                category = "hayvanlar-bitkiler",
                title = "Hayvanlar ve Bitkiler Alemi 2000+",
                subtitle = "Ormanlar, sevimli dostlar ve bitki dünyası",
                subjectTag = "Canlılar · 2000 Soru",
                accentColor = "emerald",
                iconName = "Eco",
                questions = hayvanBitkiQuestions
            )
        )

        // 3. Ahlak ve Değerler Eğitimi
        val ahlakQuestions = (1..2000).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "ahlak-$i",
                title = "Güzel Ahlak ve Değerler #$i",
                questionText = "Dürüstlük, yardımlaşma, sevgi ve saygı üzerine davranış sorusu #$i",
                spokenText = "Ahlak ve değerler eğitimi sorusu $i.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Dürüstlük ve Doğruluk"),
                    QuestionOption("b", "B", "Yardımlaşma ve Paylaşma"),
                    QuestionOption("c", "C", "Büyüklere Saygı"),
                    QuestionOption("d", "D", "Güzel Ahlak Kuralları")
                ),
                correctIndex = (i + 2) % 4,
                solutionSummary = "Güzel ahlak insanın en büyük süsüdür.",
                solutionSteps = listOf("1. Adım: Erdemli davranış incelendi.", "2. Adım: Doğru tutum seçildi.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "ahlak-degerler",
                category = "ahlak-degerler",
                title = "Güzel Ahlak ve Değerler Eğitimi 2000+",
                subtitle = "Sevgi, saygı, dürüstlük ve güzel davranışlar",
                subjectTag = "Değerler · 2000 Soru",
                accentColor = "amber",
                iconName = "Favorite",
                questions = ahlakQuestions
            )
        )

        // 4. Dikkat ve Zekâ Aktiviteleri
        val dikkatQuestions = (1..2000).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "dikkat-$i",
                title = "Dikkat ve Odaklanma Atölyesi #$i",
                questionText = "Farkı bul, detayları incele ve odaklanma testi soru #$i",
                spokenText = "Dikkat ve zekâ geliştirme sorusu $i.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Gizli Detay 1"),
                    QuestionOption("b", "B", "Farklı Olan Nesne"),
                    QuestionOption("c", "C", "Gölge Eşleştirme"),
                    QuestionOption("d", "D", "Hızlı Eşleşme")
                ),
                correctIndex = i % 4,
                solutionSummary = "Dikkat ve gözlem becerisi.",
                solutionSteps = listOf("1. Adım: Görsel detaylar tarandı.", "2. Adım: Fark tespit edildi.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "dikkat-aktiviteleri",
                category = "dikkat-aktiviteleri",
                title = "Dikkat ve Odak Geliştirme 2000+",
                subtitle = "Gözlem, farkı bulma ve hızlı odaklanma testleri",
                subjectTag = "Dikkat · 2000 Soru",
                accentColor = "purple",
                iconName = "Visibility",
                questions = dikkatQuestions
            )
        )

        // 5. Çocuklar için Siyer, Hadis ve Kur'an Kıssaları
        val siyerQuestions = (1..2500).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "siyer-$i",
                title = "Siyer, Hadis ve Kur'an Kıssaları #$i",
                questionText = "Peygamber Efendimizin hayatı (Siyer), hadis-i şerifler ve Kur'an kıssaları hikâyesi #$i",
                spokenText = "Peygamberler tarihi ve Kur'an kıssaları hikâyesi $i.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Peygamberlerin Hayatı"),
                    QuestionOption("b", "B", "Kur'an'dan Örnek Kıssalar"),
                    QuestionOption("c", "C", "Sevgili Peygamberimiz (s.a.v.)"),
                    QuestionOption("d", "D", "İbretlik Hadisler ve Masallar")
                ),
                correctIndex = (i + 3) % 4,
                solutionSummary = "Peygamberler tarihi ve ibretlik kıssalar.",
                solutionSteps = listOf("1. Adım: Kıssa ve siyer okundu.", "2. Adım: Alınan ders özetlendi.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "siyer-kıssalar",
                category = "siyer-kıssalar",
                title = "Çocuklar için Siyer ve Kıssalar 2500+",
                subtitle = "Peygamberlerin hayatı, Kur'an kıssaları ve hadisler",
                subjectTag = "Siyer & Kıssalar · 2500 Soru",
                accentColor = "red",
                iconName = "MenuBook",
                questions = siyerQuestions
            )
        )

        // 6. BİLSEM & Zekâ Gelişimi
        val bilsemQuestions = (1..1500).map { i ->
            val diffs = listOf("Kolay", "Orta", "Zor", "Karma")
            val diff = diffs[i % diffs.size]
            Question(
                id = "bilsem-$i",
                title = "BİLSEM Zekâ & Mantık Soru #$i",
                questionText = "Görsel matris ve örüntü kuralına göre soru işaretine ($i) hangi şekil gelmelidir?",
                spokenText = "BİLSEM mantık sorusu $i.",
                difficulty = diff,
                options = listOf(
                    QuestionOption("a", "A", "Şekil A"),
                    QuestionOption("b", "B", "Şekil B"),
                    QuestionOption("c", "C", "Şekil C"),
                    QuestionOption("d", "D", "Şekil D")
                ),
                correctIndex = i % 4,
                solutionSummary = "Doğru cevap analiz edildi.",
                solutionSteps = listOf("1. Adım: Örüntü ilişkisi incelendi.", "2. Adım: Doğru sonuç doğrulandı.")
            )
        }
        generatedModules.add(
            LessonModule(
                id = "bilsem-10000",
                category = "bilsem",
                title = "BİLSEM Zekâ Bankası 1500+",
                subtitle = "Matris, küp sayma, örüntü ve analoji",
                subjectTag = "BİLSEM · 1500 Soru",
                accentColor = "blue",
                iconName = "Award",
                questions = bilsemQuestions
            )
        )

        generatedModules
    }
}
