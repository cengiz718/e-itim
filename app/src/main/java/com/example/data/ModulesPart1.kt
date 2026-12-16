package com.example.data

object ModulesPart1 {
    val list: List<LessonModule> = listOf(
        // 1. Siyer & Peygamberimiz
        LessonModule(
            id = "mod-siyer",
            category = "siyer-kissalar",
            title = "Sevgili Peygamberimiz (Siyer)",
            subtitle = "Doğumu, çocukluğu, dürüstlüğü ve güzel örnekliği",
            subjectTag = "Siyer · 6 Soru",
            accentColor = "red",
            iconName = "MenuBook",
            questions = listOf(
                Question(
                    id = "siy-1",
                    title = "Doğduğu Şehir",
                    questionText = "Peygamber Efendimiz Hz. Muhammed (s.a.v.) hangi şehirde dünyaya gelmiştir?",
                    spokenText = "Peygamber Efendimiz Hazreti Muhammed hangi şehirde dünyaya gelmiştir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Medine"),
                        QuestionOption("b", "B", "Mekke"),
                        QuestionOption("c", "C", "Kudüs"),
                        QuestionOption("d", "D", "Şam")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Mekke.",
                    solutionSteps = listOf(
                        "Peygamber Efendimiz 571 yılında Mekke şehrinde doğmuştur.",
                        "Mekke, Kâbe'nin bulunduğu kutsal şehirdir."
                    )
                ),
                Question(
                    id = "siy-2",
                    title = "El-Emin Lakabı",
                    questionText = "İnsanlar Peygamber Efendimize neden 'El-Emin' derlerdi?",
                    spokenText = "İnsanlar Peygamber Efendimize neden El-Emin derlerdi?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Çok hızlı koştuğu için"),
                        QuestionOption("b", "B", "Çok zengin olduğu için"),
                        QuestionOption("c", "C", "Çok güvenilir ve dürüst olduğu için"),
                        QuestionOption("d", "D", "Çok uzun boylu olduğu için")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Çok güvenilir ve dürüst olduğu için.",
                    solutionSteps = listOf(
                        "El-Emin kelimesi 'güvenilir kişi' demektir.",
                        "Peygamberimiz hiç yalan söylemez, emanetlere sahip çıkardı."
                    )
                ),
                Question(
                    id = "siy-3",
                    title = "Annesinin İsmi",
                    questionText = "Peygamber Efendimizin annesinin ismi nedir?",
                    spokenText = "Peygamber Efendimizin annesinin ismi nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Hz. Âmine"),
                        QuestionOption("b", "B", "Hz. Hatice"),
                        QuestionOption("c", "C", "Hz. Fatıma"),
                        QuestionOption("d", "D", "Hz. Meryem")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Hz. Âmine.",
                    solutionSteps = listOf(
                        "Peygamber Efendimizin annesi Hz. Âmine, babası Hz. Abdullah'tır."
                    )
                ),
                Question(
                    id = "siy-4",
                    title = "Hicret Şehri",
                    questionText = "Peygamber Efendimiz Mekke'den hangi şehre hicret etmiştir?",
                    spokenText = "Peygamber Efendimiz Mekke'den hangi şehre hicret etmiştir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Taif"),
                        QuestionOption("b", "B", "Bağdat"),
                        QuestionOption("c", "C", "Medine"),
                        QuestionOption("d", "D", "Kahire")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Medine.",
                    solutionSteps = listOf(
                        "Hicret, 622 yılında Mekke'den Medine'ye yapılan kutlu yolculuktur."
                    )
                ),
                Question(
                    id = "siy-5",
                    title = "Sütannesi",
                    questionText = "Peygamber Efendimizi bebekliğinde büyüten sütannesi kimdir?",
                    spokenText = "Peygamber Efendimizi bebekliğinde büyüten sütannesi kimdir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Hz. Halime"),
                        QuestionOption("b", "B", "Hz. Ayşe"),
                        QuestionOption("c", "C", "Hz. Zeynep"),
                        QuestionOption("d", "D", "Hz. Sümeyye")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Hz. Halime.",
                    solutionSteps = listOf(
                        "Hz. Halime, Peygamberimize çocukluğunda çok güzel bakmıştır."
                    )
                ),
                Question(
                    id = "siy-6",
                    title = "En Sevdiği Davranış",
                    questionText = "Peygamber Efendimiz çocuklara karşı nasıl davranırdı?",
                    spokenText = "Peygamber Efendimiz çocuklara karşı nasıl davranırdı?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Onları hiç görmezden gelirdi"),
                        QuestionOption("b", "B", "Sevgiyle selam verir, şakalaşır ve başlarını okşardı"),
                        QuestionOption("c", "C", "Onlara hep kızardı"),
                        QuestionOption("d", "D", "Onlarla hiç konuşmazdı")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Sevgiyle selam verir, şakalaşır ve başlarını okşardı.",
                    solutionSteps = listOf(
                        "Peygamberimiz çocukları çok sever, onlara selam verirdi."
                    )
                )
            )
        ),

        // 2. Kur'an Kıssaları & Hadisler
        LessonModule(
            id = "mod-kissalar",
            category = "siyer-kissalar",
            title = "Kur'an Kıssaları ve Hadisler",
            subtitle = "Peygamber kıssaları ve çocuklara güzel öğütler",
            subjectTag = "Kıssa & Hadis · 6 Soru",
            accentColor = "red",
            iconName = "MenuBook",
            questions = listOf(
                Question(
                    id = "kis-1",
                    title = "Hz. Nuh ve Gemi",
                    questionText = "Büyük tufan öncesinde Allah'ın emriyle büyük bir gemi yapan peygamber kimdir?",
                    spokenText = "Büyük tufan öncesinde büyük bir gemi yapan peygamber kimdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Hz. Nuh (a.s.)"),
                        QuestionOption("b", "B", "Hz. Musa (a.s.)"),
                        QuestionOption("c", "C", "Hz. Süleyman (a.s.)"),
                        QuestionOption("d", "D", "Hz. İsa (a.s.)")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Hz. Nuh (a.s.).",
                    solutionSteps = listOf(
                        "Hz. Nuh inananları ve hayvanlardan çiftleri gemiye alarak kurtarmıştır."
                    )
                ),
                Question(
                    id = "kis-2",
                    title = "Hayvanların Dilini Bilen Peygamber",
                    questionText = "Karıncanın ve kuşların konuşmasını anlayan peygamber kimdir?",
                    spokenText = "Karıncanın ve kuşların konuşmasını anlayan peygamber kimdir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Hz. Yusuf (a.s.)"),
                        QuestionOption("b", "B", "Hz. Süleyman (a.s.)"),
                        QuestionOption("c", "C", "Hz. İbrahim (a.s.)"),
                        QuestionOption("d", "D", "Hz. Davud (a.s.)")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Hz. Süleyman (a.s.).",
                    solutionSteps = listOf(
                        "Kur'an'da Hz. Süleyman'ın bir karıncanın sesini duyup gülümsediği anlatılır."
                    )
                ),
                Question(
                    id = "kis-3",
                    title = "Karınca Vadisi Dersi",
                    questionText = "Hz. Süleyman'ın karıncanın sözünü duyduğunda ne yapmıştır?",
                    spokenText = "Hazreti Süleyman karıncanın sözünü duyduğunda ne yapmıştır?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Ordusunu durdurup şükretmiştir"),
                        QuestionOption("b", "B", "Hızlıca koşup geçmiştir"),
                        QuestionOption("c", "C", "Karıncaya kızmıştır"),
                        QuestionOption("d", "D", "Hiç duymamıştır")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Ordusunu durdurup şükretmiştir.",
                    solutionSteps = listOf(
                        "Küçücük bir canlıya bile zarar vermemek büyük bir inceliktir."
                    )
                ),
                Question(
                    id = "kis-4",
                    title = "Gülümsemek Sadakadır",
                    questionText = "Peygamberimizin hadisine göre kardeşinin yüzüne ne yapmak sadakadır?",
                    spokenText = "Peygamberimizin hadisine göre kardeşinin yüzüne ne yapmak sadakadır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Sırtını dönmek"),
                        QuestionOption("b", "B", "Gülümsemek"),
                        QuestionOption("c", "C", "Kızgın bakmak"),
                        QuestionOption("d", "D", "Küs durmak")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Gülümsemek.",
                    solutionSteps = listOf(
                        "Tebessüm etmek hem bizi hem karşımızdakini mutlu eder."
                    )
                ),
                Question(
                    id = "kis-5",
                    title = "Temizlik İmandandır",
                    questionText = "Hadis-i şerife göre 'Temizlik ... yarısıdır' sözündeki boşluğa ne gelir?",
                    spokenText = "Temizlik neyin yarısıdır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Oyunların"),
                        QuestionOption("b", "B", "Uykunun"),
                        QuestionOption("c", "C", "İmanın"),
                        QuestionOption("d", "D", "Yolculuğun")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: İmanın.",
                    solutionSteps = listOf(
                        "Temiz olmak hem sağlığımız hem güzel ahlakımız için çok önemlidir."
                    )
                ),
                Question(
                    id = "kis-6",
                    title = "Hz. Yunus ve Balık",
                    questionText = "Denizde büyük bir balığın karnında dua ederek kurtulan peygamber kimdir?",
                    spokenText = "Denizde büyük bir balığın karnında dua ederek kurtulan peygamber kimdir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Hz. Yunus (a.s.)"),
                        QuestionOption("b", "B", "Hz. Adem (a.s.)"),
                        QuestionOption("c", "C", "Hz. Eyüp (a.s.)"),
                        QuestionOption("d", "D", "Hz. Zekeriya (a.s.)")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Hz. Yunus (a.s.).",
                    solutionSteps = listOf(
                        "Zor anlarda sabretmek ve dua etmek bize güç verir."
                    )
                )
            )
        ),

        // 3. Güzel Ahlak ve Değerler
        LessonModule(
            id = "mod-ahlak",
            category = "ahlak-degerler",
            title = "Güzel Ahlak ve Değerler",
            subtitle = "Sevgi, saygı, dürüstlük ve paylaşma hikayeleri",
            subjectTag = "Değerler · 6 Soru",
            accentColor = "amber",
            iconName = "Favorite",
            questions = listOf(
                Question(
                    id = "ahl-1",
                    title = "Söz Vermek",
                    questionText = "Bir arkadaşına söz verdiğinde en doğru davranış hangisidir?",
                    spokenText = "Bir arkadaşına söz verdiğinde en doğru davranış hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Sözünü unutmak"),
                        QuestionOption("b", "B", "Sözünü tutmak"),
                        QuestionOption("c", "C", "Bahaneler üretmek"),
                        QuestionOption("d", "D", "Başkasını suçlamak")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Sözünü tutmak.",
                    solutionSteps = listOf("Sözünde durmak güvenilir insanların en güzel özelliğidir.")
                ),
                Question(
                    id = "ahl-2",
                    title = "Bulunan Eşya",
                    questionText = "Sınıfta yerde bir kalem bulursan ne yapmalısın?",
                    spokenText = "Sınıfta yerde bir kalem bulursan ne yapmalısın?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Çantana gizlice koymalısın"),
                        QuestionOption("b", "B", "Öğretmenine verip sahibini aramalısın"),
                        QuestionOption("c", "C", "Yere geri atmalısın"),
                        QuestionOption("d", "D", "Kırmalısın")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Öğretmenine verip sahibini aramalısın.",
                    solutionSteps = listOf("Başkasının eşyasını sahibine ulaştırmak dürüstlüktür.")
                ),
                Question(
                    id = "ahl-3",
                    title = "Teşekkür ve Özür",
                    questionText = "Bir arkadaşının elinden yanlışlıkla oyuncağını düşürürsen ne demelisin?",
                    spokenText = "Bir arkadaşının oyuncağını yanlışlıkla düşürürsen ne demelisin?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Özür dilerim, yardım edeyim"),
                        QuestionOption("b", "B", "Senin suçun"),
                        QuestionOption("c", "C", "Kaçıp gitmek"),
                        QuestionOption("d", "D", "Hiçbir şey dememek")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Özür dilerim, yardım edeyim.",
                    solutionSteps = listOf("Özür dilemek hatayı düzeltmenin en kibar yoludur.")
                ),
                Question(
                    id = "ahl-4",
                    title = "Paylaşmanın Güzelliği",
                    questionText = "Okulda iki arkadaşından birinin beslenmesi yoksa ne yapmalısın?",
                    spokenText = "Arkadaşının beslenmesi yoksa ne yapmalısın?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Yalnız başına yemelisin"),
                        QuestionOption("b", "B", "Yiyeceğini onunla paylaşmalısın"),
                        QuestionOption("c", "C", "Onunla dalga geçmelisin"),
                        QuestionOption("d", "D", "Saklamalısın")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Yiyeceğini onunla paylaşmalısın.",
                    solutionSteps = listOf("Paylaştıkça sevgi ve arkadaşlık büyür.")
                ),
                Question(
                    id = "ahl-5",
                    title = "Büyüklere Saygı",
                    questionText = "Otobüste ayakta duran yaşlı bir teyze görünce ne yapmak güzeldir?",
                    spokenText = "Otobüste ayakta duran yaşlı bir teyze görünce ne yapmak güzeldir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Camdan dışarı bakmak"),
                        QuestionOption("b", "B", "Ona yer vermek"),
                        QuestionOption("c", "C", "Uyumuş gibi yapmak"),
                        QuestionOption("d", "D", "Yüksek sesle konuşmak")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Ona yer vermek.",
                    solutionSteps = listOf("Yaşlılara yardım etmek güzel ahlakın bir göstergesidir.")
                ),
                Question(
                    id = "ahl-6",
                    title = "Sıra Beklemek",
                    questionText = "Parkta salıncakta arkadaşın sallanıyorsa ne yapmalısın?",
                    spokenText = "Parkta salıncakta arkadaşın sallanıyorsa ne yapmalısın?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Sabırla sıranı beklemelisin"),
                        QuestionOption("b", "B", "Onu itip oturmalısın"),
                        QuestionOption("c", "C", "Bağırıp çağırmalısın"),
                        QuestionOption("d", "D", "Salıncağı sallamayı bırakmalısın")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Sabırla sıranı beklemelisin.",
                    solutionSteps = listOf("Sıraya girmek ve sabretmek herkesin hakkına saygıdır.")
                )
            )
        ),

        // 4. BİLSEM Mantık ve Örüntü
        LessonModule(
            id = "mod-bilsem-mantik",
            category = "bilsem",
            title = "BİLSEM Mantık ve Örüntü",
            subtitle = "Sayı dizileri, şekil ilişkileri ve akıl yürütme",
            subjectTag = "BİLSEM · 6 Soru",
            accentColor = "blue",
            iconName = "Award",
            questions = listOf(
                Question(
                    id = "blm-1",
                    title = "Meyve Örüntüsü",
                    questionText = "Elma, Armut, Muz, Elma, Armut, ... Sıradaki meyve hangisidir?",
                    spokenText = "Elma, Armut, Muz, Elma, Armut, sıradaki meyve hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Elma"),
                        QuestionOption("b", "B", "Armut"),
                        QuestionOption("c", "C", "Muz"),
                        QuestionOption("d", "D", "Çilek")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Muz.",
                    solutionSteps = listOf("Örüntü her 3 meyvede bir başa dönüyor: Elma, Armut, Muz.")
                ),
                Question(
                    id = "blm-2",
                    title = "İkişer Artan Sayılar",
                    questionText = "2, 4, 6, 8, ? dizisinde soru işareti yerine kaç gelmelidir?",
                    spokenText = "2, 4, 6, 8, soru işaretine hangi sayı gelmelidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "9"),
                        QuestionOption("b", "B", "10"),
                        QuestionOption("c", "C", "11"),
                        QuestionOption("d", "D", "12")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 10.",
                    solutionSteps = listOf("Sayılar ikişer ikişer artmaktadır: 8 + 2 = 10.")
                ),
                Question(
                    id = "blm-3",
                    title = "İzometrik Küp Sayma",
                    questionText = "Alt katta 3 küp yan yana, ortadakinin üstünde 1 küp varsa toplam kaç küp vardır?",
                    spokenText = "Alt katta 3 küp yan yana, ortadakinin üstünde 1 küp varsa toplam kaç küp vardır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "3 küp"),
                        QuestionOption("b", "B", "4 küp"),
                        QuestionOption("c", "C", "5 küp"),
                        QuestionOption("d", "D", "6 küp")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 4 küp.",
                    solutionSteps = listOf("Alt katta 3 + üst katta 1 = 4 küp.")
                ),
                Question(
                    id = "blm-4",
                    title = "Analojik Düşünme",
                    questionText = "Kuş için yuva ne ise, arı için nedir?",
                    spokenText = "Kuş için yuva ne ise, arı için nedir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Deniz"),
                        QuestionOption("b", "B", "Kovan"),
                        QuestionOption("c", "C", "Bulut"),
                        QuestionOption("d", "D", "Taş")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kovan.",
                    solutionSteps = listOf("Kuş yuvada yaşar, arı ise kovanda yaşar.")
                ),
                Question(
                    id = "blm-5",
                    title = "Ters Örüntü",
                    questionText = "20, 17, 14, 11, ? dizisinde bir sonraki sayı kaçtır?",
                    spokenText = "20, 17, 14, 11, bir sonraki sayı kaçtır?",
                    difficulty = "Zor",
                    options = listOf(
                        QuestionOption("a", "A", "9"),
                        QuestionOption("b", "B", "8"),
                        QuestionOption("c", "C", "7"),
                        QuestionOption("d", "D", "6")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: 8.",
                    solutionSteps = listOf("Her adımda sayı 3 azalıyor: 11 - 3 = 8.")
                ),
                Question(
                    id = "blm-6",
                    title = "Farklı Olanı Bul",
                    questionText = "Aşağıdakilerden hangisi diğerlerinden farklıdır?",
                    spokenText = "Otobüs, Uçak, Tren ve Elma. Hangisi diğerlerinden farklıdır?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Otobüs"),
                        QuestionOption("b", "B", "Uçak"),
                        QuestionOption("c", "C", "Elma"),
                        QuestionOption("d", "D", "Tren")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Elma.",
                    solutionSteps = listOf("Diğer üçü ulaşım aracı, elma ise bir meyvedir.")
                )
            )
        ),

        // 5. Uzay ve Gezegenler
        LessonModule(
            id = "mod-uzay",
            category = "uzay-doga",
            title = "Uzay ve Gezegenler",
            subtitle = "Güneş sistemi, Ay, yıldızlar ve astronotlar",
            subjectTag = "Uzay · 6 Soru",
            accentColor = "blue",
            iconName = "Public",
            questions = listOf(
                Question(
                    id = "uzy-1",
                    title = "Kızıl Gezegen",
                    questionText = "Toprağı kırmızımsı renkte olduğu için 'Kızıl Gezegen' denen gezegen hangisidir?",
                    spokenText = "Kızıl Gezegen olarak bilinen gezegen hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Venüs"),
                        QuestionOption("b", "B", "Mars"),
                        QuestionOption("c", "C", "Jüpiter"),
                        QuestionOption("d", "D", "Merkür")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Mars.",
                    solutionSteps = listOf("Mars'ın yüzeyindeki demir oksit ona kırmızı renk verir.")
                ),
                Question(
                    id = "uzy-2",
                    title = "En Büyük Gezegen",
                    questionText = "Güneş sistemindeki en büyük gezegen hangisidir?",
                    spokenText = "Güneş sistemindeki en büyük gezegen hangisidir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Dünya"),
                        QuestionOption("b", "B", "Satürn"),
                        QuestionOption("c", "C", "Jüpiter"),
                        QuestionOption("d", "D", "Neptün")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Jüpiter.",
                    solutionSteps = listOf("Jüpiter diğer tüm gezegenlerden çok daha büyüktür.")
                ),
                Question(
                    id = "uzy-3",
                    title = "Halkalı Gezegen",
                    questionText = "Etrafındaki büyük ve parlak halkalarıyla tanınan gezegen hangisidir?",
                    spokenText = "Etrafındaki büyük ve parlak halkalarıyla tanınan gezegen hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Satürn"),
                        QuestionOption("b", "B", "Merkür"),
                        QuestionOption("c", "C", "Dünya"),
                        QuestionOption("d", "D", "Mars")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Satürn.",
                    solutionSteps = listOf("Satürn'ün halkaları buz ve kaya parçalarından oluşur.")
                ),
                Question(
                    id = "uzy-4",
                    title = "Dünyamızın Uydusu",
                    questionText = "Gece gökyüzünde parlayan, Dünyamızın doğal uydusu nedir?",
                    spokenText = "Dünyamızın doğal uydusu nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Güneş"),
                        QuestionOption("b", "B", "Ay"),
                        QuestionOption("c", "C", "Kuyruklu yıldız"),
                        QuestionOption("d", "D", "Bulut")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Ay.",
                    solutionSteps = listOf("Ay ışığını Güneş'ten alarak parlar ve Dünya çevresinde döner.")
                ),
                Question(
                    id = "uzy-5",
                    title = "Güneş Nedir?",
                    questionText = "Bize ısı ve ışık veren Güneş aslında nedir?",
                    spokenText = "Bize ısı ve ışık veren Güneş aslında nedir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Bir gezegen"),
                        QuestionOption("b", "B", "Bir yıldız"),
                        QuestionOption("c", "C", "Bir bulut"),
                        QuestionOption("d", "D", "Bir uydu")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Bir yıldız.",
                    solutionSteps = listOf("Güneş, Dünyamıza en yakın yıldızdır.")
                ),
                Question(
                    id = "uzy-6",
                    title = "Uzay Yolcusu",
                    questionText = "Uzay araçlarıyla uzaya gidip araştırma yapan kişilere ne denir?",
                    spokenText = "Uzaya gidip araştırma yapan kişilere ne denir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kaptan"),
                        QuestionOption("b", "B", "Astronot"),
                        QuestionOption("c", "C", "Şoför"),
                        QuestionOption("d", "D", "Pilot")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Astronot.",
                    solutionSteps = listOf("Astronotlar özel uzay kıyafetleri giyerek görev yaparlar.")
                )
            )
        ),

        // 6. Doğa ve Mevsimler
        LessonModule(
            id = "mod-doga",
            category = "uzay-doga",
            title = "Doğa ve Dört Mevsim",
            subtitle = "Hava olayları, su döngüsü ve geri dönüşüm",
            subjectTag = "Doğa · 6 Soru",
            accentColor = "emerald",
            iconName = "Eco",
            questions = listOf(
                Question(
                    id = "dog-1",
                    title = "Çiçeklerin Açtığı Mevsim",
                    questionText = "Ağaçların çiçek açtığı, kelebeklerin uçuştuğu ılık mevsim hangisidir?",
                    spokenText = "Ağaçların çiçek açtığı ılık mevsim hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kış"),
                        QuestionOption("b", "B", "İlkbahar"),
                        QuestionOption("c", "C", "Sonbahar"),
                        QuestionOption("d", "D", "Yaz")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: İlkbahar.",
                    solutionSteps = listOf("İlkbaharda doğa uyanır ve her yer yeşerir.")
                ),
                Question(
                    id = "dog-2",
                    title = "Gökkuşağı Renkleri",
                    questionText = "Yağmurdan sonra güneş açınca gökyüzünde beliren renkli yay nedir?",
                    spokenText = "Yağmurdan sonra güneş açınca gökyüzünde beliren renkli yay nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Gökkuşağı"),
                        QuestionOption("b", "B", "Şimşek"),
                        QuestionOption("c", "C", "Rüzgâr"),
                        QuestionOption("d", "D", "Sis")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Gökkuşağı.",
                    solutionSteps = listOf("Gökkuşağı 7 güzel renkten oluşur.")
                ),
                Question(
                    id = "dog-3",
                    title = "Yaprakların Sararması",
                    questionText = "Ağaçların yapraklarının sararıp döküldüğü mevsim hangisidir?",
                    spokenText = "Ağaçların yapraklarının sararıp döküldüğü mevsim hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Yaz"),
                        QuestionOption("b", "B", "İlkbahar"),
                        QuestionOption("c", "C", "Sonbahar"),
                        QuestionOption("d", "D", "Kış")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Sonbahar.",
                    solutionSteps = listOf("Sonbaharda havalar serinler ve okullar açılır.")
                ),
                Question(
                    id = "dog-4",
                    title = "Geri Dönüşüm",
                    questionText = "Boş plastik şişeyi nereye atmak doğayı korur?",
                    spokenText = "Boş plastik şişeyi nereye atmak doğayı korur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Sokağa"),
                        QuestionOption("b", "B", "Denize"),
                        QuestionOption("c", "C", "Geri dönüşüm kutusuna"),
                        QuestionOption("d", "D", "Parktaki çimenlere")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Geri dönüşüm kutusuna.",
                    solutionSteps = listOf("Plastik, kâğıt ve cam geri dönüştürülerek yeniden kullanılır.")
                ),
                Question(
                    id = "dog-5",
                    title = "Su Tasarrufu",
                    questionText = "Dişlerimizi fırçalarken suyu açık bırakmak yerine ne yapmalıyız?",
                    spokenText = "Dişlerimizi fırçalarken musluğu ne yapmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Sonuna kadar açmalıyız"),
                        QuestionOption("b", "B", "Kapatıp sadece durulanırken açmalıyız"),
                        QuestionOption("c", "C", "Sıcak suyu akıtmalıyız"),
                        QuestionOption("d", "D", "Boşuna doldurmalıyız")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kapatıp sadece durulanırken açmalıyız.",
                    solutionSteps = listOf("Böylece her gün litrelerce temiz su tasarruf ederiz.")
                ),
                Question(
                    id = "dog-6",
                    title = "En Soğuk Mevsim",
                    questionText = "Kar yağdığında atkı, bere ve mont giydiğimiz mevsim hangisidir?",
                    spokenText = "Kar yağdığında atkı ve mont giydiğimiz mevsim hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kış"),
                        QuestionOption("b", "B", "Yaz"),
                        QuestionOption("c", "C", "İlkbahar"),
                        QuestionOption("d", "D", "Sonbahar")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kış.",
                    solutionSteps = listOf("Kış yılın en soğuk mevsimidir.")
                )
            )
        ),

        // 7. Hayvanlar Alemi
        LessonModule(
            id = "mod-hayvanlar",
            category = "hayvanlar-bitkiler",
            title = "Hayvanlar Alemi",
            subtitle = "Çiftlik, orman ve deniz dostlarını tanıyalım",
            subjectTag = "Hayvanlar · 6 Soru",
            accentColor = "emerald",
            iconName = "Eco",
            questions = listOf(
                Question(
                    id = "hyv-1",
                    title = "Bal Yapan Çalışkan Dost",
                    questionText = "Çiçeklerden nektar toplayıp bizim için bal yapan hayvan hangisidir?",
                    spokenText = "Çiçeklerden nektar toplayıp bal yapan hayvan hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kelebek"),
                        QuestionOption("b", "B", "Arı"),
                        QuestionOption("c", "C", "Uğur böceği"),
                        QuestionOption("d", "D", "Karınca")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Arı.",
                    solutionSteps = listOf("Arılar çok çalışkandır ve çiçeklerin çoğalmasına da yardım eder.")
                ),
                Question(
                    id = "hyv-2",
                    title = "En Uzun Boyunlu Hayvan",
                    questionText = "Yüksek ağaçların yapraklarını yiyen en uzun boyunlu kara hayvanı hangisidir?",
                    spokenText = "En uzun boyunlu kara hayvanı hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Fil"),
                        QuestionOption("b", "B", "Zürafa"),
                        QuestionOption("c", "C", "Aslan"),
                        QuestionOption("d", "D", "Zebra")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Zürafa.",
                    solutionSteps = listOf("Zürafalar uzun boyunları sayesinde yüksek dallara ulaşabilir.")
                ),
                Question(
                    id = "hyv-3",
                    title = "Kış Uykusu",
                    questionText = "Aşağıdaki hayvanlardan hangisi kışın soğuklarda uzun bir kış uykusuna yatar?",
                    spokenText = "Aşağıdaki hayvanlardan hangisi kış uykusuna yatar?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Boz ayı"),
                        QuestionOption("b", "B", "At"),
                        QuestionOption("c", "C", "Koyun"),
                        QuestionOption("d", "D", "Köpek")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Boz ayı.",
                    solutionSteps = listOf("Ayılar ve kirpiler kışın enerji korumak için kış uykusuna yatar.")
                ),
                Question(
                    id = "hyv-4",
                    title = "Denizdeki Akıllı Dost",
                    questionText = "Okyanusta yaşayan, insanlarla oyun oynamayı seven zeki memeli hangisidir?",
                    spokenText = "Denizlerde yaşayan çok zeki dostumuz hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Yunus"),
                        QuestionOption("b", "B", "Yengeç"),
                        QuestionOption("c", "C", "Ahtapot"),
                        QuestionOption("d", "D", "Deniz yıldızı")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Yunus.",
                    solutionSteps = listOf("Yunuslar nefes almak için su yüzeyine çıkarlar.")
                ),
                Question(
                    id = "hyv-5",
                    title = "Keseli Zıplayıcı",
                    questionText = "Yavrusunu karnındaki kesesinde taşıyıp zıplayarak ilerleyen hayvan hangisidir?",
                    spokenText = "Yavrusunu kesesinde taşıyan hayvan hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Tavşan"),
                        QuestionOption("b", "B", "Kanguru"),
                        QuestionOption("c", "C", "Sincap"),
                        QuestionOption("d", "D", "Geyik")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Kanguru.",
                    solutionSteps = listOf("Kangurular güçlü arka bacaklarıyla çok uzağa zıplayabilir.")
                ),
                Question(
                    id = "hyv-6",
                    title = "Uçamayan Kuş",
                    questionText = "Kanatları olduğu halde uçamayan ama buzullarda çok iyi yüzen kuş hangisidir?",
                    spokenText = "Uçamayan ama çok iyi yüzen sevimli kuş hangisidir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Kartal"),
                        QuestionOption("b", "B", "Güvercin"),
                        QuestionOption("c", "C", "Penguen"),
                        QuestionOption("d", "D", "Serçe")
                    ),
                    correctIndex = 2,
                    solutionSummary = "Doğru cevap: Penguen.",
                    solutionSteps = listOf("Penguenler kanatlarını yüzgeç gibi kullanarak hızla yüzerler.")
                )
            )
        )
    )
}
