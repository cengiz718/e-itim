package com.example.data

object ModulesPart2 {
    val list: List<LessonModule> = listOf(
        // 8. Bitkiler ve Ağaçlar
        LessonModule(
            id = "mod-bitkiler",
            category = "hayvanlar-bitkiler",
            title = "Bitkiler ve Ağaçlar",
            subtitle = "Tohum, kök, yaprak ve sağlıklı meyveler",
            subjectTag = "Bitkiler · 6 Soru",
            accentColor = "emerald",
            iconName = "Eco",
            questions = listOf(
                Question(
                    id = "btk-1",
                    title = "Toprağın Altındaki Kısım",
                    questionText = "Bitkiyi toprağa bağlayan ve su emen bölümü hangisidir?",
                    spokenText = "Bitkiyi toprağa bağlayan ve su emen bölümü hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Çiçek"),
                        QuestionOption("b", "B", "Kök"),
                        QuestionOption("c", "C", "Meyve"),
                        QuestionOption("d", "D", "Yaprak")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kök.",
                    solutionSteps = listOf("Kökler toprağın altındadır ve bitkiye su taşır.")
                ),
                Question(
                    id = "btk-2",
                    title = "Bitkinin Büyümesi İçin",
                    questionText = "Bir tohumun büyüyüp çiçek açması için aşağıdakilerden hangisine ihtiyacı yoktur?",
                    spokenText = "Bir tohumun büyümesi için hangisine ihtiyacı yoktur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Su"),
                        QuestionOption("b", "B", "Güneş ışığı"),
                        QuestionOption("c", "C", "Toprak"),
                        QuestionOption("d", "D", "Çikolata")
                    ),
                    correctIndex = 3,
                    solutionSummary = "Doğru cevap: Çikolata.",
                    solutionSteps = listOf("Bitkiler su, hava, toprak ve güneş ışığıyla büyür.")
                ),
                Question(
                    id = "btk-3",
                    title = "Temiz Hava Üreticisi",
                    questionText = "Ormanlardaki ağaçlar bizim nefes almamız için havaya ne verir?",
                    spokenText = "Ağaçlar nefes almamız için havaya ne verir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Oksijen"),
                        QuestionOption("b", "B", "Duman"),
                        QuestionOption("c", "C", "Toz"),
                        QuestionOption("d", "D", "Plastik")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Oksijen.",
                    solutionSteps = listOf("Ağaçlar temiz hava kaynağımızdır, onları korumalıyız.")
                ),
                Question(
                    id = "btk-4",
                    title = "Güneşe Dönen Çiçek",
                    questionText = "Gün boyunca başını Güneş'e doğru çeviren sarı çiçek hangisidir?",
                    spokenText = "Başını Güneş'e doğru çeviren sarı çiçek hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Papatya"),
                        QuestionOption("b", "B", "Ayçiçeği"),
                        QuestionOption("c", "C", "Lale"),
                        QuestionOption("d", "D", "Gül")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Ayçiçeği.",
                    solutionSteps = listOf("Ayçiçeği güneşe doğru döndüğü için 'günebakan' olarak da bilinir.")
                ),
                Question(
                    id = "btk-5",
                    title = "Çölde Yaşayan Bitki",
                    questionText = "Çok az suyla çölde yaşayabilen dikenli bitki hangisidir?",
                    spokenText = "Çölde yaşayabilen dikenli bitki hangisidir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Kaktüs"),
                        QuestionOption("b", "B", "Çilek"),
                        QuestionOption("c", "C", "Nane"),
                        QuestionOption("d", "D", "Çam")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kaktüs.",
                    solutionSteps = listOf("Kaktüsler gövdelerinde su depolarlar.")
                ),
                Question(
                    id = "btk-6",
                    title = "Dört Mevsim Yeşil Ağaç",
                    questionText = "Kışın bile yapraklarını dökmeyen iğne yapraklı ağaç hangisidir?",
                    spokenText = "Kışın yapraklarını dökmeyen ağaç hangisidir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Çam ağacı"),
                        QuestionOption("b", "B", "Elma ağacı"),
                        QuestionOption("c", "C", "Çınar ağacı"),
                        QuestionOption("d", "D", "Kiraz ağacı")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Çam ağacı.",
                    solutionSteps = listOf("Çam ağaçları dört mevsim yeşil kalır.")
                )
            )
        ),

        // 9. Eğlenceli Matematik
        LessonModule(
            id = "mod-matematik",
            category = "matematik",
            title = "Eğlenceli Matematik",
            subtitle = "Toplama, çıkarma, ritmik sayma ve problemler",
            subjectTag = "Matematik · 6 Soru",
            accentColor = "pink",
            iconName = "Calculate",
            questions = listOf(
                Question(
                    id = "mat-1",
                    title = "Sepetteki Elmalar",
                    questionText = "Sepette 4 kırmızı elma ve 3 yeşil elma var. Toplam kaç elma var?",
                    spokenText = "Sepette 4 kırmızı ve 3 yeşil elma var. Toplam kaç elma eder?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "6"),
                        QuestionOption("b", "B", "7"),
                        QuestionOption("c", "C", "8"),
                        QuestionOption("d", "D", "5")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 7.",
                    solutionSteps = listOf("4 + 3 = 7 elma eder.")
                ),
                Question(
                    id = "mat-2",
                    title = "Uçan Balonlar",
                    questionText = "Efe'nin 9 balonu vardı. 4 tanesi gökyüzüne uçtu. Kaç balonu kaldı?",
                    spokenText = "Efe'nin 9 balonu vardı, 4 tanesi uçtu. Kaç balonu kaldı?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "4"),
                        QuestionOption("b", "B", "6"),
                        QuestionOption("c", "C", "5"),
                        QuestionOption("d", "D", "3")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: 5.",
                    solutionSteps = listOf("9 - 4 = 5 balon kaldı.")
                ),
                Question(
                    id = "mat-3",
                    title = "Beşer Ritmik Sayma",
                    questionText = "5, 10, 15, ?, 25 saymasında eksik olan sayı kaçtır?",
                    spokenText = "5, 10, 15, soru işareti, 25. Eksik sayı kaçtır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "18"),
                        QuestionOption("b", "B", "20"),
                        QuestionOption("c", "C", "22"),
                        QuestionOption("d", "D", "19")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 20.",
                    solutionSteps = listOf("Beşer beşer sayarken 15'ten sonra 20 gelir.")
                ),
                Question(
                    id = "mat-4",
                    title = "Onluk ve Birlik",
                    questionText = "1 onluk ve 4 birlikten oluşan sayı kaçtır?",
                    spokenText = "Bir onluk ve dört birlikten oluşan sayı kaçtır?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "41"),
                        QuestionOption("b", "B", "14"),
                        QuestionOption("c", "C", "15"),
                        QuestionOption("d", "D", "5")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 14.",
                    solutionSteps = listOf("10 + 4 = 14 eder.")
                ),
                Question(
                    id = "mat-5",
                    title = "Çift Sayı",
                    questionText = "Aşağıdakilerden hangisi 2 eşit gruba ayrılabilen bir çift sayıdır?",
                    spokenText = "Aşağıdaki sayılardan hangisi çift sayıdır?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "3"),
                        QuestionOption("b", "B", "5"),
                        QuestionOption("c", "C", "8"),
                        QuestionOption("d", "D", "7")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: 8.",
                    solutionSteps = listOf("8'i 4 ve 4 olarak iki eşit gruba ayırabiliriz.")
                ),
                Question(
                    id = "mat-6",
                    title = "Haftanın Günleri",
                    questionText = "Bir haftada toplam kaç gün vardır?",
                    spokenText = "Bir haftada toplam kaç gün vardır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "5"),
                        QuestionOption("b", "B", "6"),
                        QuestionOption("c", "C", "7"),
                        QuestionOption("d", "D", "10")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: 7.",
                    solutionSteps = listOf("Pazartesi'den Pazar'a kadar bir hafta 7 gündür.")
                )
            )
        ),

        // 10. Geometri Dünyası
        LessonModule(
            id = "mod-geometri",
            category = "geometri",
            title = "Geometri Dünyası",
            subtitle = "Şekiller, kenar sayıları, cisimler ve simetri",
            subjectTag = "Geometri · 6 Soru",
            accentColor = "purple",
            iconName = "ChangeHistory",
            questions = listOf(
                Question(
                    id = "geo-1",
                    title = "Üç Kenarlı Şekil",
                    questionText = "3 kenarı ve 3 köşesi olan geometrik şekil hangisidir?",
                    spokenText = "Üç kenarı ve üç köşesi olan şekil hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kare"),
                        QuestionOption("b", "B", "Üçgen"),
                        QuestionOption("c", "C", "Daire"),
                        QuestionOption("d", "D", "Dikdörtgen")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Üçgen.",
                    solutionSteps = listOf("Üçgen adı üzerinde 3 kenarlı şekildir.")
                ),
                Question(
                    id = "geo-2",
                    title = "Eşit Kenarlı Dörtgen",
                    questionText = "Bütün 4 kenarı birbirine eşit olan şekil hangisidir?",
                    spokenText = "Dört kenarı birbirine eşit olan şekil hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kare"),
                        QuestionOption("b", "B", "Üçgen"),
                        QuestionOption("c", "C", "Çember"),
                        QuestionOption("d", "D", "Oval")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kare.",
                    solutionSteps = listOf("Karenin 4 kenar uzunluğu da aynıdır.")
                ),
                Question(
                    id = "geo-3",
                    title = "Köşesi Olmayan Şekil",
                    questionText = "Aşağıdaki şekillerden hangisinin hiç kenarı ve köşesi yoktur?",
                    spokenText = "Hangi şeklin hiç kenarı ve köşesi yoktur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Dikdörtgen"),
                        QuestionOption("b", "B", "Daire"),
                        QuestionOption("c", "C", "Üçgen"),
                        QuestionOption("d", "D", "Kare")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Daire.",
                    solutionSteps = listOf("Daire yuvarlaktır, köşesi yoktur.")
                ),
                Question(
                    id = "geo-4",
                    title = "Top Hangi Cisimdir?",
                    questionText = "Oynadığımız futbol topu hangi geometrik cisme benzer?",
                    spokenText = "Futbol topu hangi geometrik cisme benzer?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Küp"),
                        QuestionOption("b", "B", "Silindir"),
                        QuestionOption("c", "C", "Küre"),
                        QuestionOption("d", "D", "Koni")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Küre.",
                    solutionSteps = listOf("Top, portakal ve bilye birer küre örneğidir.")
                ),
                Question(
                    id = "geo-5",
                    title = "Oyun Zarı",
                    questionText = "Altı yüzü de kare olan oyun zarı hangi geometrik cisimdir?",
                    spokenText = "Altı yüzü de kare olan oyun zarı hangi cisimdir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Küp"),
                        QuestionOption("b", "B", "Küre"),
                        QuestionOption("c", "C", "Koni"),
                        QuestionOption("d", "D", "Piramit")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Küp.",
                    solutionSteps = listOf("Küpün 6 eşit karesel yüzeyi ve 8 köşesi vardır.")
                ),
                Question(
                    id = "geo-6",
                    title = "Dondurma Külahı",
                    questionText = "Dondurma külahı ve doğum günü şapkası hangi cisme benzer?",
                    spokenText = "Dondurma külahı hangi geometrik cisme benzer?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Küp"),
                        QuestionOption("b", "B", "Koni"),
                        QuestionOption("c", "C", "Küre"),
                        QuestionOption("d", "D", "Dikdörtgen")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Koni.",
                    solutionSteps = listOf("Koninin alt kısmı yuvarlak, üst ucu sivridir.")
                )
            )
        ),

        // 11. 1. Sınıf Türkçe & Heceleme
        LessonModule(
            id = "mod-turkce",
            category = "birinci-sinif",
            title = "1. Sınıf Türkçe & Heceleme",
            subtitle = "Harf bilgisi, hece sayma ve zıt anlamlı kelimeler",
            subjectTag = "Türkçe · 6 Soru",
            accentColor = "emerald",
            iconName = "BookOpen",
            questions = listOf(
                Question(
                    id = "trk-1",
                    title = "Hece Birleştirme",
                    questionText = "'La - le' heceleri birleşince hangi kelime oluşur?",
                    spokenText = "La ve le heceleri birleşince hangi kelime oluşur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Lale"),
                        QuestionOption("b", "B", "Elma"),
                        QuestionOption("c", "C", "Kelek"),
                        QuestionOption("d", "D", "Lila")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Lale.",
                    solutionSteps = listOf("La + le = Lale.")
                ),
                Question(
                    id = "trk-2",
                    title = "Zıt Anlam",
                    questionText = "'Büyük' kelimesinin zıt anlamlısı hangisidir?",
                    spokenText = "Büyük kelimesinin zıt anlamlısı hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Uzun"),
                        QuestionOption("b", "B", "Küçük"),
                        QuestionOption("c", "C", "Geniş"),
                        QuestionOption("d", "D", "Güzel")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Küçük.",
                    solutionSteps = listOf("Büyük ve küçük birbirinin tersi anlamdadır.")
                ),
                Question(
                    id = "trk-3",
                    title = "Hece Sayısı",
                    questionText = "'Kelebek' kelimesi kaç heceden oluşur?",
                    spokenText = "Kelebek kelimesi kaç heceden oluşur?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "2"),
                        QuestionOption("b", "B", "3"),
                        QuestionOption("c", "C", "4"),
                        QuestionOption("d", "D", "5")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 3.",
                    solutionSteps = listOf("Ke - le - bek şeklinde 3 hecedir.")
                ),
                Question(
                    id = "trk-4",
                    title = "Eş Anlam",
                    questionText = "'Okul' kelimesinin eş anlamlısı nedir?",
                    spokenText = "Okul kelimesinin eş anlamlısı nedir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Mektep"),
                        QuestionOption("b", "B", "Park"),
                        QuestionOption("c", "C", "Ev"),
                        QuestionOption("d", "D", "Pazar")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Mektep.",
                    solutionSteps = listOf("Okul ve mektep aynı anlama gelir.")
                ),
                Question(
                    id = "trk-5",
                    title = "Soru İşareti",
                    questionText = "'Bugün hava nasıl...' cümlesinin sonuna hangi işaret konur?",
                    spokenText = "Bugün hava nasıl cümlesinin sonuna hangi işaret konur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Nokta (.)"),
                        QuestionOption("b", "B", "Soru işareti (?)"),
                        QuestionOption("c", "C", "Virgül (,)"),
                        QuestionOption("d", "D", "Tire (-)")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Soru işareti (?).",
                    solutionSteps = listOf("Soru soran cümlelerin sonuna soru işareti konur.")
                ),
                Question(
                    id = "trk-6",
                    title = "Alfabemizin İlk Harfi",
                    questionText = "Türk alfabemizin ilk ve son harfi hangileridir?",
                    spokenText = "Türk alfabemizin ilk ve son harfi hangileridir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "A ve Z"),
                        QuestionOption("b", "B", "B ve Y"),
                        QuestionOption("c", "C", "A ve K"),
                        QuestionOption("d", "D", "E ve Z")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: A ve Z.",
                    solutionSteps = listOf("Alfabemiz A ile başlar, Z ile biter.")
                )
            )
        ),

        // 12. İngilizce Kelime Hazinesi
        LessonModule(
            id = "mod-ingilizce",
            category = "ingilizce",
            title = "İngilizce Kelime Hazinesi",
            subtitle = "Renkler, hayvanlar, sayılar ve selamlaşma",
            subjectTag = "İngilizce · 6 Soru",
            accentColor = "purple",
            iconName = "Language",
            questions = listOf(
                Question(
                    id = "ing-1",
                    title = "Renkler: Red",
                    questionText = "'Red' kelimesinin Türkçe anlamı nedir?",
                    spokenText = "Red ne demektir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mavi"),
                        QuestionOption("b", "B", "Kırmızı"),
                        QuestionOption("c", "C", "Sarı"),
                        QuestionOption("d", "D", "Yeşil")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kırmızı.",
                    solutionSteps = listOf("Red = Kırmızı demektir.")
                ),
                Question(
                    id = "ing-2",
                    title = "Hayvanlar: Cat",
                    questionText = "'Cat' kelimesi hangi hayvanı ifade eder?",
                    spokenText = "Cat hangi hayvan demektir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kedi"),
                        QuestionOption("b", "B", "Köpek"),
                        QuestionOption("c", "C", "Balık"),
                        QuestionOption("d", "D", "Kuş")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kedi.",
                    solutionSteps = listOf("Cat = Kedi, Dog = Köpek demektir.")
                ),
                Question(
                    id = "ing-3",
                    title = "Selamlaşma",
                    questionText = "İngilizce 'Good morning' ne zaman söylenir?",
                    spokenText = "Good morning ne demektir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "İyi geceler"),
                        QuestionOption("b", "B", "Günaydın"),
                        QuestionOption("c", "C", "Hoşça kal"),
                        QuestionOption("d", "D", "Teşekkürler")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Günaydın.",
                    solutionSteps = listOf("Sabah uyandığımızda 'Good morning' deriz.")
                ),
                Question(
                    id = "ing-4",
                    title = "Meyveler: Apple",
                    questionText = "'Apple' hangi meyvedir?",
                    spokenText = "Apple hangi meyvedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Muz"),
                        QuestionOption("b", "B", "Portakal"),
                        QuestionOption("c", "C", "Elma"),
                        QuestionOption("d", "D", "Üzüm")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Elma.",
                    solutionSteps = listOf("Apple = Elma demektir.")
                ),
                Question(
                    id = "ing-5",
                    title = "Sayılar: Five",
                    questionText = "'Five' hangi sayıdır?",
                    spokenText = "Five hangi sayıdır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "3"),
                        QuestionOption("b", "B", "4"),
                        QuestionOption("c", "C", "5"),
                        QuestionOption("d", "D", "6")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: 5.",
                    solutionSteps = listOf("One, two, three, four, five = 1, 2, 3, 4, 5.")
                ),
                Question(
                    id = "ing-6",
                    title = "Teşekkür Etmek",
                    questionText = "İngilizce 'Thank you' ne demektir?",
                    spokenText = "Thank you ne demektir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Teşekkür ederim"),
                        QuestionOption("b", "B", "Özür dilerim"),
                        QuestionOption("c", "C", "Lütfen"),
                        QuestionOption("d", "D", "Merhaba")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Teşekkür ederim.",
                    solutionSteps = listOf("Kibar olmak için 'Thank you' deriz.")
                )
            )
        ),

        // 13. Fen ve Basit Deneyler
        LessonModule(
            id = "mod-fen",
            category = "bilim-kesif",
            title = "Fen ve Basit Deneyler",
            subtitle = "Mıknatıs, duyu organları ve maddenin hâlleri",
            subjectTag = "Fen · 6 Soru",
            accentColor = "blue",
            iconName = "Science",
            questions = listOf(
                Question(
                    id = "fen-1",
                    title = "Mıknatısın Çektiği",
                    questionText = "Aşağıdakilerden hangisini mıknatıs çeker?",
                    spokenText = "Hangisini mıknatıs çeker?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Tahta kaşık"),
                        QuestionOption("b", "B", "Demir çivi"),
                        QuestionOption("c", "C", "Plastik top"),
                        QuestionOption("d", "D", "Silgi")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Demir çivi.",
                    solutionSteps = listOf("Mıknatıs demir içeren nesneleri çeker.")
                ),
                Question(
                    id = "fen-2",
                    title = "Suyun Donması",
                    questionText = "Suyu buzlukta dondurursak neye dönüşür?",
                    spokenText = "Suyu dondurursak neye dönüşür?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Buhara"),
                        QuestionOption("b", "B", "Buza"),
                        QuestionOption("c", "C", "Rüzgâra"),
                        QuestionOption("d", "D", "Kuma")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Buza.",
                    solutionSteps = listOf("Su 0 derecede donarak katı hâle yani buza dönüşür.")
                ),
                Question(
                    id = "fen-3",
                    title = "Duyu Organları",
                    questionText = "Çiçeğin güzel kokusunu hangi duyu organımızla alırız?",
                    spokenText = "Çiçeğin kokusunu hangi organımızla alırız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kulak"),
                        QuestionOption("b", "B", "Burun"),
                        QuestionOption("c", "C", "Göz"),
                        QuestionOption("d", "D", "El")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Burun.",
                    solutionSteps = listOf("Burnumuz koku alma duyu organımızdır.")
                ),
                Question(
                    id = "fen-4",
                    title = "Suda Yüzen",
                    questionText = "Aşağıdaki nesnelerden hangisi suyun üstünde yüzer?",
                    spokenText = "Hangisi suyun üstünde yüzer?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Tahta gemi"),
                        QuestionOption("b", "B", "Ağır taş"),
                        QuestionOption("c", "C", "Demir anahtar"),
                        QuestionOption("d", "D", "Cam bilye")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Tahta gemi.",
                    solutionSteps = listOf("Tahta sudan hafiftir, bu yüzden yüzer.")
                ),
                Question(
                    id = "fen-5",
                    title = "Sesin Kaynağı",
                    questionText = "Müzik sesini hangi duyu organımızla duyarız?",
                    spokenText = "Müzik sesini hangi organımızla duyarız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Göz"),
                        QuestionOption("b", "B", "Kulak"),
                        QuestionOption("c", "C", "Dil"),
                        QuestionOption("d", "D", "Burun")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kulak.",
                    solutionSteps = listOf("Kulağımız işitme organımızdır.")
                ),
                Question(
                    id = "fen-6",
                    title = "Gölge Nasıl Oluşur?",
                    questionText = "Işık bir nesneye çarptığında arkada oluşan karanlık bölgeye ne denir?",
                    spokenText = "Işık bir nesneye çarptığında arkada oluşan karanlık yere ne denir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Yıldız"),
                        QuestionOption("b", "B", "Gölge"),
                        QuestionOption("c", "C", "Bulut"),
                        QuestionOption("d", "D", "Ayna")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Gölge.",
                    solutionSteps = listOf("Opak nesneler ışığı geçirmediğinde gölge oluşur.")
                )
            )
        ),

        // 14. Dikkat ve Hafıza
        LessonModule(
            id = "mod-dikkat",
            category = "dikkat-aktiviteleri",
            title = "Dikkat ve Hafıza",
            subtitle = "Gözlem gücü, hızlı eşleştirme ve odaklanma",
            subjectTag = "Dikkat · 6 Soru",
            accentColor = "purple",
            iconName = "Visibility",
            questions = listOf(
                Question(
                    id = "dkt-1",
                    title = "Kelime Avı",
                    questionText = "'K-A-L-E-M' harflerinin arasında hangisi YOKTUR?",
                    spokenText = "Kalem kelimesinin harfleri arasında hangisi yoktur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "K"),
                        QuestionOption("b", "B", "E"),
                        QuestionOption("c", "C", "T"),
                        QuestionOption("d", "D", "M")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: T.",
                    solutionSteps = listOf("Kalem kelimesinde K, A, L, E, M harfleri vardır.")
                ),
                Question(
                    id = "dkt-2",
                    title = "Hafıza Sırası",
                    questionText = "Sıra: Kedi, Kuş, Balık. İkinci sıradaki hayvan hangisiydi?",
                    spokenText = "Kedi, Kuş, Balık. İkinci sıradaki hayvan hangisiydi?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kedi"),
                        QuestionOption("b", "B", "Kuş"),
                        QuestionOption("c", "C", "Balık"),
                        QuestionOption("d", "D", "Köpek")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kuş.",
                    solutionSteps = listOf("1. Kedi, 2. Kuş, 3. Balık.")
                ),
                Question(
                    id = "dkt-3",
                    title = "Tersinden Söyleme",
                    questionText = "'EL' kelimesini tersten okursak hangi sayı olur?",
                    spokenText = "El kelimesini tersten okursak ne olur?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "LE"),
                        QuestionOption("b", "B", "AL"),
                        QuestionOption("c", "C", "OL"),
                        QuestionOption("d", "D", "İL")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: LE.",
                    solutionSteps = listOf("E ve L yer değiştirince LE olur.")
                ),
                Question(
                    id = "dkt-4",
                    title = "Sayı Dikkat Testi",
                    questionText = "3 - 7 - 3 - 5 - 3 - 9 dizisinde kaç tane 3 sayısı vardır?",
                    spokenText = "3, 7, 3, 5, 3, 9 dizisinde kaç tane üç vardır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "2"),
                        QuestionOption("b", "B", "3"),
                        QuestionOption("c", "C", "4"),
                        QuestionOption("d", "D", "1")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 3.",
                    solutionSteps = listOf("1., 3. ve 5. sıralarda toplam 3 tane '3' vardır.")
                ),
                Question(
                    id = "dkt-5",
                    title = "Renk Karışımı",
                    questionText = "Mavi ve sarı boyayı karıştırırsak hangi renk oluşur?",
                    spokenText = "Mavi ve sarı boyayı karıştırırsak hangi renk oluşur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mor"),
                        QuestionOption("b", "B", "Yeşil"),
                        QuestionOption("c", "C", "Turuncu"),
                        QuestionOption("d", "D", "Pembe")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Yeşil.",
                    solutionSteps = listOf("Mavi + Sarı = Yeşil!")
                ),
                Question(
                    id = "dkt-6",
                    title = "Eşleştirme",
                    questionText = "Eldiven el içinse, çorap ne içindir?",
                    spokenText = "Eldiven el içinse çorap ne içindir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Baş"),
                        QuestionOption("b", "B", "Ayak"),
                        QuestionOption("c", "C", "Kulak"),
                        QuestionOption("d", "D", "Boyun")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Ayak.",
                    solutionSteps = listOf("Çorap ayaklarımızı sıcak tutar.")
                )
            )
        )
    )
}
