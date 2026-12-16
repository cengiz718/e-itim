package com.example.data

object ModulesPart3 {
    val list: List<LessonModule> = listOf(
        // 15. Trafik ve Güvenlik
        LessonModule(
            id = "mod-trafik",
            category = "trafik-saglik",
            title = "Trafik ve Güvenlik",
            subtitle = "Trafik ışıkları, yaya geçidi ve emniyet kemeri",
            subjectTag = "Trafik · 6 Soru",
            accentColor = "red",
            iconName = "LocalHospital",
            questions = listOf(
                Question(
                    id = "trf-1",
                    title = "Kırmızı Işık",
                    questionText = "Trafikte yaya ışığı kırmızı yanıyorsa ne yapmalıyız?",
                    spokenText = "Trafikte yaya ışığı kırmızı yanıyorsa ne yapmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Koşarak geçmeliyiz"),
                        QuestionOption("b", "B", "Durup yeşilin yanmasını beklemeliyiz"),
                        QuestionOption("c", "C", "Yolda oynamalıyız"),
                        QuestionOption("d", "D", "Gözlerimizi kapatmalıyız")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Durup yeşilin yanmasını beklemeliyiz.",
                    solutionSteps = listOf("Kırmızı ışık dur, yeşil ışık geç anlamına gelir.")
                ),
                Question(
                    id = "trf-2",
                    title = "Karşıdan Karşıya",
                    questionText = "Caddeyi karşıdan karşıya geçmek için en güvenli yer neresidir?",
                    spokenText = "Caddeyi karşıdan karşıya geçmek için en güvenli yer neresidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Yaya geçidi veya üst geçit"),
                        QuestionOption("b", "B", "Arabaların arasından"),
                        QuestionOption("c", "C", "Virajlı yol ortası"),
                        QuestionOption("d", "D", "Kaldırımsız yol")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Yaya geçidi veya üst geçit.",
                    solutionSteps = listOf("Karşıya geçerken önce sola, sonra sağa, tekrar sola bakmalıyız.")
                ),
                Question(
                    id = "trf-3",
                    title = "Emniyet Kemeri",
                    questionText = "Arabaya bindiğimizde güvenliğimiz için ilk ne yapmalıyız?",
                    spokenText = "Arabaya bindiğimizde güvenliğimiz için ilk ne yapmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Camı açıp sarkmalıyız"),
                        QuestionOption("b", "B", "Emniyet kemerimizi takmalıyız"),
                        QuestionOption("c", "C", "Ayakta durmalıyız"),
                        QuestionOption("d", "D", "Sürücünün dikkatini dağıtmalıyız")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Emniyet kemerimizi takmalıyız.",
                    solutionSteps = listOf("Emniyet kemeri bizi kazalara karşı korur.")
                ),
                Question(
                    id = "trf-4",
                    title = "Bisiklet Güvenliği",
                    questionText = "Bisiklet sürerken başımızı korumak için ne takmalıyız?",
                    spokenText = "Bisiklet sürerken başımızı korumak için ne takmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kask"),
                        QuestionOption("b", "B", "Güneş gözlüğü"),
                        QuestionOption("c", "C", "Şapka"),
                        QuestionOption("d", "D", "Atkı")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kask.",
                    solutionSteps = listOf("Kask, dizlik ve dirseklik bizi düşmelerde korur.")
                ),
                Question(
                    id = "trf-5",
                    title = "Acil Yardım Numarası",
                    questionText = "Türkiye'de tüm acil durumlar için aranan tek numara nedir?",
                    spokenText = "Türkiye'de tüm acil durumlar için hangi numarayı ararız?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "112"),
                        QuestionOption("b", "B", "999"),
                        QuestionOption("c", "C", "123"),
                        QuestionOption("d", "D", "555")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: 112.",
                    solutionSteps = listOf("112 Acil Çağrı Merkezi polis, ambulans ve itfaiyeye bağlar.")
                ),
                Question(
                    id = "trf-6",
                    title = "Sarı Işık",
                    questionText = "Trafikte sarı ışık sürücülere ne anlatır?",
                    spokenText = "Trafikte sarı ışık ne anlatır?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Hazır ol, dikkat et"),
                        QuestionOption("b", "B", "Çok hızlı git"),
                        QuestionOption("c", "C", "Korna çal"),
                        QuestionOption("d", "D", "Geri dön")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Hazır ol, dikkat et.",
                    solutionSteps = listOf("Sarı ışık geçiş için hazırlanma ve dikkat uyarısıdır.")
                )
            )
        ),

        // 16. Sağlık ve Hijyen
        LessonModule(
            id = "mod-saglik",
            category = "trafik-saglik",
            title = "Sağlık ve Hijyen",
            subtitle = "El yıkama, sağlıklı beslenme ve uyku düzeni",
            subjectTag = "Sağlık · 6 Soru",
            accentColor = "emerald",
            iconName = "LocalHospital",
            questions = listOf(
                Question(
                    id = "sag-1",
                    title = "El Yıkama",
                    questionText = "Yemek yemeden önce ve tuvaletten sonra ellerimizi neyle yıkamalıyız?",
                    spokenText = "Yemekten önce ellerimizi neyle yıkamalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Su ve sabunla"),
                        QuestionOption("b", "B", "Sadece suyla"),
                        QuestionOption("c", "C", "Hiç yıkamamalıyız"),
                        QuestionOption("d", "D", "Peçeteyle silmeliyiz")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Su ve sabunla.",
                    solutionSteps = listOf("En az 20 saniye sabunla yıkamak mikropları uzaklaştırır.")
                ),
                Question(
                    id = "sag-2",
                    title = "Diş Sağlığı",
                    questionText = "Dişlerimizi günde kaç kez fırçalamalıyız?",
                    spokenText = "Dişlerimizi günde kaç kez fırçalamalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Haftada bir"),
                        QuestionOption("b", "B", "En az 2 kez (sabah ve akşam)"),
                        QuestionOption("c", "C", "Ayda bir"),
                        QuestionOption("d", "D", "Sadece bayramlarda")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: En az 2 kez.",
                    solutionSteps = listOf("Düzenli fırçalamak diş çürümelerini önler.")
                ),
                Question(
                    id = "sag-3",
                    title = "Sağlıklı Kahvaltı",
                    questionText = "Aşağıdakilerden hangisi sağlıklı bir kahvaltı besinidir?",
                    spokenText = "Hangisi sağlıklı bir kahvaltı besinidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Yumurta, peynir ve süt"),
                        QuestionOption("b", "B", "Cips ve kola"),
                        QuestionOption("c", "C", "Şekerleme"),
                        QuestionOption("d", "D", "Jelibon")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Yumurta, peynir ve süt.",
                    solutionSteps = listOf("Sağlıklı kahvaltı güne enerjiyle başlamamızı sağlar.")
                ),
                Question(
                    id = "sag-4",
                    title = "Uyku Önemi",
                    questionText = "Çocukların sağlıklı büyüyebilmesi için akşamları ne yapması gerekir?",
                    spokenText = "Çocukların sağlıklı büyümesi için akşamları ne yapması gerekir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Gece yarısına kadar TV izlemeli"),
                        QuestionOption("b", "B", "Erken ve düzenli uyumalı"),
                        QuestionOption("c", "C", "Sabaha kadar oyun oynamalı"),
                        QuestionOption("d", "D", "Hiç uyumamalı")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Erken ve düzenli uyumalı.",
                    solutionSteps = listOf("Uyku vücudumuzu dinlendirir ve zihnimizi tazeler.")
                ),
                Question(
                    id = "sag-5",
                    title = "Öksürürken",
                    questionText = "Öksürürken veya hapşırırken ağzımızı neyle kapatmalıyız?",
                    spokenText = "Hapşırırken ağzımızı neyle kapatmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mendille veya dirsek içiyle"),
                        QuestionOption("b", "B", "Hiç kapatmamalıyız"),
                        QuestionOption("c", "C", "Arkadaşımıza doğru"),
                        QuestionOption("d", "D", "Oyuncağımızla")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Mendille veya dirsek içiyle.",
                    solutionSteps = listOf("Böylece mikropların yayılmasını engelleriz.")
                ),
                Question(
                    id = "sag-6",
                    title = "Meyve Yıkamak",
                    questionText = "Pazardan alınan elma veya çileği yemeden önce ne yapmalıyız?",
                    spokenText = "Meyveleri yemeden önce ne yapmalıyız?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Bol temiz suyla yıkamalıyız"),
                        QuestionOption("b", "B", "Hemen yemeliyiz"),
                        QuestionOption("c", "C", "Yere düşürüp üflemeliyiz"),
                        QuestionOption("d", "D", "Kâğıda sarmalıyız")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Bol temiz suyla yıkamalıyız.",
                    solutionSteps = listOf("Yıkanmayan meyvelerde mikrop ve toz bulunabilir.")
                )
            )
        ),

        // 17. Hayat ve Sosyal Bilgiler
        LessonModule(
            id = "mod-hayat-sosyal",
            category = "hayat-sosyal",
            title = "Hayat ve Sosyal Bilgiler",
            subtitle = "Okul kuralları, ailemiz, bayramlarımız ve ülkemiz",
            subjectTag = "Sosyal · 6 Soru",
            accentColor = "blue",
            iconName = "Public",
            questions = listOf(
                Question(
                    id = "hyt-1",
                    title = "Başkentimiz",
                    questionText = "Türkiye Cumhuriyeti'nin başkenti hangi şehirdir?",
                    spokenText = "Türkiye Cumhuriyeti'nin başkenti hangi şehirdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "İstanbul"),
                        QuestionOption("b", "B", "Ankara"),
                        QuestionOption("c", "C", "İzmir"),
                        QuestionOption("d", "D", "Bursa")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Ankara.",
                    solutionSteps = listOf("Ankara, Türkiye'nin başkentidir.")
                ),
                Question(
                    id = "hyt-2",
                    title = "23 Nisan",
                    questionText = "23 Nisan Ulusal Egemenlik ve Çocuk Bayramı'nı tüm dünya çocuklarına kim armağan etti?",
                    spokenText = "23 Nisan Çocuk Bayramını bize kim armağan etmiştir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mustafa Kemal Atatürk"),
                        QuestionOption("b", "B", "Mimar Sinan"),
                        QuestionOption("c", "C", "Nasreddin Hoca"),
                        QuestionOption("d", "D", "Yunus Emre")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Mustafa Kemal Atatürk.",
                    solutionSteps = listOf("23 Nisan dünyadaki tek çocuk bayramıdır.")
                ),
                Question(
                    id = "hyt-3",
                    title = "Sınıfta Söz Almak",
                    questionText = "Derste öğretmene bir şey sormak istediğinde ne yapmalısın?",
                    spokenText = "Derste konuşmak istediğinde ne yapmalısın?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Söz almadan bağırmalısın"),
                        QuestionOption("b", "B", "Parmak kaldırıp söz hakkı beklemelisin"),
                        QuestionOption("c", "C", "Sıraya vurmalısın"),
                        QuestionOption("d", "D", "Arkadaşını dürtmelisin")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Parmak kaldırıp söz hakkı beklemelisin.",
                    solutionSteps = listOf("Söz almak sınıfın düzenli ve sessiz olmasını sağlar.")
                ),
                Question(
                    id = "hyt-4",
                    title = "Bayrağımızın Rengi",
                    questionText = "Türk bayrağının renkleri nelerdir?",
                    spokenText = "Türk bayrağının renkleri nelerdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kırmızı ve Beyaz"),
                        QuestionOption("b", "B", "Mavi ve Sarı"),
                        QuestionOption("c", "C", "Yeşil ve Beyaz"),
                        QuestionOption("d", "D", "Siyah ve Kırmızı")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kırmızı ve Beyaz.",
                    solutionSteps = listOf("Bayrağımız kırmızı zemin üzerine beyaz ay ve yıldızdan oluşur.")
                ),
                Question(
                    id = "hyt-5",
                    title = "Tasarruf ve Kumbara",
                    questionText = "Harçlıklarımızın bir kısmını ilerisi için nerede biriktirebiliriz?",
                    spokenText = "Harçlıklarımızı nerede biriktirebiliriz?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kumbarada"),
                        QuestionOption("b", "B", "Çöpte"),
                        QuestionOption("c", "C", "Bahçede"),
                        QuestionOption("d", "D", "Balkonda")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kumbarada.",
                    solutionSteps = listOf("Tasarruf etmek ihtiyacımız olduğunda bize yardımcı olur.")
                ),
                Question(
                    id = "hyt-6",
                    title = "Komşuluk İlişkileri",
                    questionText = "Apartmanda yaşayan komşularımıza karşı nasıl davranmalıyız?",
                    spokenText = "Komşularımıza karşı nasıl davranmalıyız?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Gece geç saatte gürültü yapmalıyız"),
                        QuestionOption("b", "B", "Saygılı ve güler yüzlü olmalıyız"),
                        QuestionOption("c", "C", "Kapılarına çöp bırakmalıyız"),
                        QuestionOption("d", "D", "Hiç selam vermemeliyiz")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Saygılı ve güler yüzlü olmalıyız.",
                    solutionSteps = listOf("Güzel komşuluk toplumu mutlu eder.")
                )
            )
        ),

        // 18. Meslekler Dünyası
        LessonModule(
            id = "mod-meslekler",
            category = "hayat-sosyal",
            title = "Meslekler Dünyası",
            subtitle = "Doktor, öğretmen, itfaiyeci, mühendis ve çiftçi",
            subjectTag = "Meslekler · 6 Soru",
            accentColor = "amber",
            iconName = "Work",
            questions = listOf(
                Question(
                    id = "msl-1",
                    title = "Yangın Söndüren Kahraman",
                    questionText = "Yangınları söndürüp insanları kurtaran meslek grubu hangisidir?",
                    spokenText = "Yangınları söndüren kahramanlar kimlerdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "İtfaiyeci"),
                        QuestionOption("b", "B", "Aşçı"),
                        QuestionOption("c", "C", "Terzi"),
                        QuestionOption("d", "D", "Berber")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: İtfaiyeci.",
                    solutionSteps = listOf("İtfaiyeciler kırmızı araçlarıyla hızla yardıma koşar.")
                ),
                Question(
                    id = "msl-2",
                    title = "Hastaları İyileştiren",
                    questionText = "Hastalandığımızda bizi muayene edip iyileştiren kişi kimdir?",
                    spokenText = "Hastalandığımızda bizi muayene eden kişi kimdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kaptan"),
                        QuestionOption("b", "B", "Doktor"),
                        QuestionOption("c", "C", "Mimar"),
                        QuestionOption("d", "D", "Fırıncı")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Doktor.",
                    solutionSteps = listOf("Doktorlar ve hemşireler sağlığımız için çalışır.")
                ),
                Question(
                    id = "msl-3",
                    title = "Ekmek Yapan",
                    questionText = "Sabah erkenden taze ve sıcak ekmek yapan kişi kimdir?",
                    spokenText = "Sabah taze ekmek yapan kişi kimdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Fırıncı"),
                        QuestionOption("b", "B", "Pilot"),
                        QuestionOption("c", "C", "Dişçi"),
                        QuestionOption("d", "D", "Postacı")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Fırıncı.",
                    solutionSteps = listOf("Fırıncılar un, su ve mayayla nefis ekmekler yapar.")
                ),
                Question(
                    id = "msl-4",
                    title = "Bize Okumayı Öğreten",
                    questionText = "Okulda bize okuma, yazma ve yeni bilgiler öğreten kişi kimdir?",
                    spokenText = "Okulda bize okuma yazma öğreten kişi kimdir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Öğretmen"),
                        QuestionOption("b", "B", "Şoför"),
                        QuestionOption("c", "C", "Eczacı"),
                        QuestionOption("d", "D", "Çiftçi")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Öğretmen.",
                    solutionSteps = listOf("Öğretmenler geleceğimizi aydınlatır.")
                ),
                Question(
                    id = "msl-5",
                    title = "Hayvanların Doktoru",
                    questionText = "Sevimli kedi, köpek ve diğer hayvanlar hastalanınca hangi doktora götürülür?",
                    spokenText = "Hayvanlar hastalanınca hangi doktora götürülür?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Veteriner"),
                        QuestionOption("b", "B", "Göz doktoru"),
                        QuestionOption("c", "C", "Bahçıvan"),
                        QuestionOption("d", "D", "Avukat")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Veteriner.",
                    solutionSteps = listOf("Veterinerler hayvanların sağlığını korur.")
                ),
                Question(
                    id = "msl-6",
                    title = "Uçak Kullanan",
                    questionText = "Bizi uçakla uzak şehirlere ve ülkelere güvenle götüren kişi kimdir?",
                    spokenText = "Uçak kullanan kişiye ne denir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Pilot"),
                        QuestionOption("b", "B", "Ressam"),
                        QuestionOption("c", "C", "Aşçı"),
                        QuestionOption("d", "D", "Çiftçi")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Pilot.",
                    solutionSteps = listOf("Pilotlar uçağın kokpitinde görev yapar.")
                )
            )
        ),

        // 19. Bilmece, Bulmaca ve Yapboz
        LessonModule(
            id = "mod-bilmece",
            category = "bilmece-yapboz",
            title = "Bilmece ve Bulmaca",
            subtitle = "Geleneksel çocuk bilmeceleri ve zekâ soruları",
            subjectTag = "Bilmece · 6 Soru",
            accentColor = "amber",
            iconName = "Extension",
            questions = listOf(
                Question(
                    id = "blm-bil-1",
                    title = "Çarşıdan Aldım",
                    questionText = "Çarşıdan aldım bir tane, eve geldim bin tane! Bu nedir?",
                    spokenText = "Çarşıdan aldım bir tane, eve geldim bin tane. Bu nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Elma"),
                        QuestionOption("b", "B", "Nar"),
                        QuestionOption("c", "C", "Portakal"),
                        QuestionOption("d", "D", "Muz")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Nar.",
                    solutionSteps = listOf("Narın içi yüzlerce küçük kırmızı taneyle doludur.")
                ),
                Question(
                    id = "blm-bil-2",
                    title = "Sıra Sıra Odalar",
                    questionText = "Sıra sıra odalar, birbirini kovalar! Bu nedir?",
                    spokenText = "Sıra sıra odalar, birbirini kovalar. Bu nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Tren"),
                        QuestionOption("b", "B", "Ev"),
                        QuestionOption("c", "C", "Gemi"),
                        QuestionOption("d", "D", "Okul")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Tren.",
                    solutionSteps = listOf("Trenin vagonları birbirine bağlı olarak raylarda gider.")
                ),
                Question(
                    id = "blm-bil-3",
                    title = "Ben Giderim O Gider",
                    questionText = "Ben giderim o gider, üstümde gölge eder! Bu nedir?",
                    spokenText = "Ben giderim o gider, üstümde gölge eder. Bu nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Şemsiye"),
                        QuestionOption("b", "B", "Kedi"),
                        QuestionOption("c", "C", "Çanta"),
                        QuestionOption("d", "D", "Bisiklet")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Şemsiye.",
                    solutionSteps = listOf("Şemsiye bizi hem yağmurdan hem güneşten korur.")
                ),
                Question(
                    id = "blm-bil-4",
                    title = "Ağzı Var Dili Yok",
                    questionText = "Ağzı var dili yok, nefesi var canı yok, derisi var tüyü yok! Bu nedir?",
                    spokenText = "Ağzı var dili yok, nefesi var canı yok. Nedir bu?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Balon"),
                        QuestionOption("b", "B", "Balık"),
                        QuestionOption("c", "C", "Saat"),
                        QuestionOption("d", "D", "Kitap")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Balık.",
                    solutionSteps = listOf("Balıklar suda sessizce yüzerler.")
                ),
                Question(
                    id = "blm-bil-5",
                    title = "Bilgi Hazinesi",
                    questionText = "İçi yaprak dolu, ağacı yok; her şeyi bilir ama konuşmaz! Bu nedir?",
                    spokenText = "İçi yaprak dolu ama ağacı yok. Bu nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Kitap"),
                        QuestionOption("b", "B", "Televizyon"),
                        QuestionOption("c", "C", "Top"),
                        QuestionOption("d", "D", "Bardak")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Kitap.",
                    solutionSteps = listOf("Kitaplar en güzel bilgi ve hayal arkadaşlarımızdır.")
                ),
                Question(
                    id = "blm-bil-6",
                    title = "Yedi Renkli Köprü",
                    questionText = "Yağmur yağar, güneş açar; gökyüzünde yedi renkli bir köprü kurulur! Bu nedir?",
                    spokenText = "Gökyüzünde yedi renkli köprü nedir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Gökkuşağı"),
                        QuestionOption("b", "B", "Uçurtma"),
                        QuestionOption("c", "C", "Uçak"),
                        QuestionOption("d", "D", "Ay")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Gökkuşağı.",
                    solutionSteps = listOf("Gökkuşağı güneş ışığının yağmur damlalarından kırılmasıyla oluşur.")
                )
            )
        ),

        // 20. Duygular, Müzik ve Sanat
        LessonModule(
            id = "mod-duygu-sanat",
            category = "duygu-sanat",
            title = "Duygular, Müzik ve Sanat",
            subtitle = "Duyguları tanıma, müzik aletleri ve renk dünyası",
            subjectTag = "Sanat & Duygu · 6 Soru",
            accentColor = "pink",
            iconName = "Palette",
            questions = listOf(
                Question(
                    id = "ds-1",
                    title = "Duyguları Anlamak",
                    questionText = "En sevdiği arkadaşı hediye verdiğinde bir çocuk nasıl hisseder?",
                    spokenText = "Arkadaşı hediye verdiğinde bir çocuk nasıl hisseder?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Mutlu ve heyecanlı"),
                        QuestionOption("b", "B", "Kızgın"),
                        QuestionOption("c", "C", "Korkmuş"),
                        QuestionOption("d", "D", "Üzgün")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Mutlu ve heyecanlı.",
                    solutionSteps = listOf("Sevildiğimizi hissetmek bizi mutlu eder.")
                ),
                Question(
                    id = "ds-2",
                    title = "Sakinleşmek İçin",
                    questionText = "Çok kızdığında veya üzüldüğünde ne yapmak sana iyi gelir?",
                    spokenText = "Çok kızdığında ne yapmak sana iyi gelir?",
                    difficulty = "Orta",
                    options = listOf(
                        QuestionOption("a", "A", "Derin nefes alıp ona kadar saymak"),
                        QuestionOption("b", "B", "Eşyaları fırlatmak"),
                        QuestionOption("c", "C", "Bağırmak"),
                        QuestionOption("d", "D", "Vurmak")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Derin nefes alıp ona kadar saymak.",
                    solutionSteps = listOf("Derin nefes almak duygularımızı düzenlememize yardımcı olur.")
                ),
                Question(
                    id = "ds-3",
                    title = "Renk Karışımı: Turuncu",
                    questionText = "Kırmızı ve sarı renkleri karıştırırsak hangi renk oluşur?",
                    spokenText = "Kırmızı ve sarı renkleri karıştırırsak ne olur?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Turuncu"),
                        QuestionOption("b", "B", "Yeşil"),
                        QuestionOption("c", "C", "Mor"),
                        QuestionOption("d", "D", "Siyah")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Turuncu.",
                    solutionSteps = listOf("Kırmızı + Sarı = Turuncu!")
                ),
                Question(
                    id = "ds-4",
                    title = "Tuşlu Çalgı",
                    questionText = "Siyah ve beyaz tuşlara basılarak çalınan büyük müzik aleti hangisidir?",
                    spokenText = "Siyah ve beyaz tuşlara basılarak çalınan müzik aleti hangisidir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Piyano"),
                        QuestionOption("b", "B", "Davul"),
                        QuestionOption("c", "C", "Flüt"),
                        QuestionOption("d", "D", "Bağlama")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Piyano.",
                    solutionSteps = listOf("Piyano bir tuşlu çalgıdır.")
                ),
                Question(
                    id = "ds-5",
                    title = "Resim Yapan Sanatçı",
                    questionText = "Fırça ve boyalarla güzel tablolar yapan sanatçıya ne denir?",
                    spokenText = "Fırça ve boyalarla tablo yapan sanatçıya ne denir?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Ressam"),
                        QuestionOption("b", "B", "Şarkıcı"),
                        QuestionOption("c", "C", "Yazar"),
                        QuestionOption("d", "D", "Sporcu")
                    ),
                    correctIndex = 0,
                    solutionSummary = "Doğru cevap: Ressam.",
                    solutionSteps = listOf("Ressamlar hayal güçlerini renklerle tuvale aktarır.")
                ),
                Question(
                    id = "ds-6",
                    title = "Empati Yapmak",
                    questionText = "Bir arkadaşın yere düşüp ağlıyorsa ne yapmalısın?",
                    spokenText = "Bir arkadaşın yere düşüp ağlıyorsa ne yapmalısın?",
                    difficulty = "Kolay",
                    options = listOf(
                        QuestionOption("a", "A", "Ona gülmelisin"),
                        QuestionOption("b", "B", "Elinden tutup kaldırmalı ve iyi olup olmadığını sormalısın"),
                        QuestionOption("c", "C", "Uzaklaşıp gitmelisin"),
                        QuestionOption("d", "D", "Hiç bakmamalısın")
                    ),
                    correctIndex = 1,
                    solutionSummary = "Doğru cevap: Elinden tutup kaldırmalı ve iyi olup olmadığını sormalısın.",
                    solutionSteps = listOf("Başkalarının duygularını anlamak empatidir.")
                )
            )
        )
    )
}
