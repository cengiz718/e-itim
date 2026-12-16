import { LessonModule, QuestionItem } from '../types/education';

const makeQuestion = (id:string, title:string, prompt:string, options:string[], correct:number, explanation:string):QuestionItem => ({
 id,title,questionText:prompt,spokenText:prompt,difficulty:'Kolay',ageGroups:['3-4','5-6','6-7','ileri'],reportSubject:'bilim',
 visual:{type:'word-cards',promptWord:title,accentColor:'#0D9488'},
 options:options.map((label,i)=>({id:String(i),label,visual:{kind:'text',text:label}})),
 correctIndex:correct,solutionSummary:explanation,solutionSteps:[explanation]
});
const makeModule=(id:string,title:string,subtitle:string,tag:string,questions:QuestionItem[]):LessonModule=>({
 id,category:'bilim-kesif',reportSubject:'bilim',ageGroups:['3-4','5-6','6-7','ileri'],title,subtitle,subjectTag:tag,accentColor:'emerald',iconName:'Sparkles',questions
});
export const DISCOVERY_MODULES:LessonModule[]=[
 makeModule('kesif-hayvanlari-tani','Hayvanları Tanıyalım','Evcil hayvanlar, çiftlik, orman, deniz canlıları, yavrular ve yaşam alanları','Hayvanlar · 12 Etkileşimli Soru',[
 makeQuestion('hay-1','Kedi','“Miyav” sesi çıkaran evcil hayvan hangisidir?',['Kedi','Koyun','At','Ördek'],0,'Kedi miyavlar.'),
 makeQuestion('hay-2','Fil','Uzun hortumu olan büyük hayvan hangisidir?',['Aslan','Fil','Tilki','Tavşan'],1,'Filin uzun bir hortumu vardır.'),
 makeQuestion('hay-3','Penguen','Uçamayan ve iyi yüzebilen kuş hangisidir?',['Kartal','Serçe','Penguen','Güvercin'],2,'Penguenler uçamaz ama çok iyi yüzer.'),
 makeQuestion('hay-4','Arı','Bal yapan canlı hangisidir?',['Arı','Kedi','Balık','At'],0,'Arılar çiçeklerden nektar toplar ve bal yapar.'),
 makeQuestion('hay-5','Yunus','Denizde yaşayan ve memeli olan canlı hangisidir?',['Köpek','Yunus','Tavuk','Keçi'],1,'Yunuslar denizde yaşar ve yavrularını sütle besler.'),
 makeQuestion('hay-6','Deve','Çölde yaşamaya uyum sağlamış hayvan hangisidir?',['Deve','Kurbağa','Penguen','Alabalık'],0,'Develer çölde yaşamaya uyumludur.'),
 makeQuestion('hay-7','Kurbağa','Hem suda hem karada yaşayabilen canlı hangisidir?',['Kelebek','Kurbağa','Kartal','Koyun'],1,'Kurbağalar yaşamlarının bir bölümünü suda geçirir.'),
 makeQuestion('hay-8','Tavuk','Yumurta veren çiftlik hayvanı hangisidir?',['Tavuk','Kedi','At','Tilki'],0,'Tavuklar yumurtlar.'),
 makeQuestion('hay-9','Baykuş','Genellikle gece aktif olan kuş hangisidir?',['Baykuş','Horoz','Papağan','Penguen'],0,'Baykuşlar çoğunlukla gece aktiftir.'),
 makeQuestion('hay-10','Otçul Hayvan','Ot ve yapraklarla beslenen hayvan hangisidir?',['Aslan','Kurt','İnek','Kartal'],2,'İnek otçul bir hayvandır.'),
 makeQuestion('hay-11','Hayvan Yuvası','Kuşlar yavruları için genellikle ne yapar?',['Yuva','Mağaza','Kule','Baraj'],0,'Kuşlar yumurtalarını korumak için yuva yapar.'),
 makeQuestion('hay-12','Canlılara Merhamet','Susamış bir sokak hayvanı görürsek ne yapmalıyız?',['Taş atmak','Su vermek ve bir büyüğe haber vermek','Korkutmak','Peşinden koşmak'],1,'Hayvanlara nazik davranmalı, güvenli biçimde su vermeli ve bir büyüğe haber vermeliyiz.')
 ]),
 makeModule('kesif-meslekleri-tani','Meslekleri Tanıyalım','Mesleklerin araçları, görevleri, çalışma alanları ve topluma katkıları','Meslekler · 12 Etkileşimli Soru',[
 makeQuestion('mes-1','Doktor','Hastaları muayene edip tedavi eden kişi kimdir?',['Doktor','Marangoz','Pilot','Aşçı'],0,'Doktorlar insanların sağlığı için çalışır.'),
 makeQuestion('mes-2','Öğretmen','Çocuklara bilgi ve beceri öğreten kişi kimdir?',['Çiftçi','Öğretmen','Şoför','Terzi'],1,'Öğretmenler öğrenmemize yardımcı olur.'),
 makeQuestion('mes-3','İtfaiyeci','Yangınları söndürüp insanları kurtaran kişi kimdir?',['Ressam','İtfaiyeci','Fırıncı','Diş hekimi'],1,'İtfaiyeciler yangın ve kurtarma çalışmalarında görev yapar.'),
 makeQuestion('mes-4','Çiftçi','Tarlada ürün yetiştiren kişi kimdir?',['Çiftçi','Pilot','Müzisyen','Berber'],0,'Çiftçiler toprağı işleyerek ürün yetiştirir.'),
 makeQuestion('mes-5','Pilot','Uçağı kullanan kişi kimdir?',['Kaptan','Pilot','Polis','Aşçı'],1,'Pilotlar uçak kullanır.'),
 makeQuestion('mes-6','Polis','Toplumun güvenliği için görev yapan kişi kimdir?',['Polis','Bahçıvan','Terzi','Veteriner'],0,'Polisler güvenliğin sağlanmasına yardımcı olur.'),
 makeQuestion('mes-7','Veteriner','Hayvanların sağlığını koruyan doktor kimdir?',['Diş hekimi','Veteriner','Mimar','Kasap'],1,'Veterinerler hayvanları muayene eder.'),
 makeQuestion('mes-8','Aşçı','Yemek hazırlayan kişi kimdir?',['Aşçı','Pilot','Öğretmen','Mühendis'],0,'Aşçılar yemek hazırlar.'),
 makeQuestion('mes-9','Mimar','Binaların tasarımını yapan meslek hangisidir?',['Mimar','Çiftçi','Hemşire','Şoför'],0,'Mimarlar yapıların tasarımını planlar.'),
 makeQuestion('mes-10','Marangoz','Ahşaptan masa ve sandalye yapan kişi kimdir?',['Marangoz','Doktor','Polis','Pilot'],0,'Marangozlar ahşap işleri yapar.'),
 makeQuestion('mes-11','Diş Hekimi','Dişlerimizi kontrol eden sağlık çalışanı kimdir?',['Diş hekimi','İtfaiyeci','Aşçı','Terzi'],0,'Diş hekimleri ağız ve diş sağlığıyla ilgilenir.'),
 makeQuestion('mes-12','Postacı','Mektup ve paketleri ulaştıran kişi kimdir?',['Postacı','Veteriner','Mimar','Çiftçi'],0,'Postacılar gönderileri alıcılara ulaştırır.')
 ]),
 makeModule('kesif-sekilleri-tani','Şekilleri Tanı ve Çiz','Daire, kare, üçgen, dikdörtgen, oval, yıldız ve günlük nesnelerde şekil avı','Şekiller · 12 Etkileşimli Soru',[
 makeQuestion('sek-1','Daire','Köşesi olmayan yuvarlak şekil hangisidir?',['Daire','Kare','Üçgen','Dikdörtgen'],0,'Dairenin köşesi yoktur.'),
 makeQuestion('sek-2','Üçgen','Üç kenarı ve üç köşesi olan şekil hangisidir?',['Kare','Üçgen','Daire','Oval'],1,'Üçgenin üç kenarı ve üç köşesi vardır.'),
 makeQuestion('sek-3','Kare','Dört eşit kenarı olan şekil hangisidir?',['Dikdörtgen','Yıldız','Kare','Daire'],2,'Karenin dört kenarı eşittir.'),
 makeQuestion('sek-4','Dikdörtgen','Karşılıklı kenarları eşit olan dört kenarlı şekil hangisidir?',['Dikdörtgen','Üçgen','Daire','Yıldız'],0,'Dikdörtgende karşılıklı kenarlar eşittir.'),
 makeQuestion('sek-5','Yıldız','Gökyüzündeki yıldızlara benzeyen şekil hangisidir?',['Oval','Yıldız','Kare','Daire'],1,'Bu şekil yıldızdır.'),
 makeQuestion('sek-6','Oval','Yumurta biçimine benzeyen şekil hangisidir?',['Üçgen','Kare','Oval','Altıgen'],2,'Oval, uzamış yuvarlak bir şekildir.'),
 makeQuestion('sek-7','Altıgen','Altı kenarı olan şekil hangisidir?',['Beşgen','Altıgen','Üçgen','Daire'],1,'Altıgenin altı kenarı vardır.'),
 makeQuestion('sek-8','Kalp','Sevgi kartlarında sıkça gördüğümüz şekil hangisidir?',['Kalp','Kare','Dikdörtgen','Altıgen'],0,'Kalp sevginin simgesidir.'),
 makeQuestion('sek-9','Şekil Avı','Saatin kadranı çoğunlukla hangi şekildedir?',['Üçgen','Daire','Yıldız','Altıgen'],1,'Saat kadranı genellikle daire şeklindedir.'),
 makeQuestion('sek-10','Şekil Avı','Kapı çoğunlukla hangi geometrik şekle benzer?',['Dikdörtgen','Daire','Yıldız','Oval'],0,'Kapılar çoğunlukla dikdörtgendir.'),
 makeQuestion('sek-11','Köşe Sayısı','Karenin kaç köşesi vardır?',['2','3','4','5'],2,'Karenin dört köşesi vardır.'),
 makeQuestion('sek-12','Şekilleri Eşleştir','Arı peteğinin hücreleri çoğunlukla hangi şekle benzer?',['Daire','Altıgen','Üçgen','Kalp'],1,'Arı petekleri altıgen hücrelerden oluşur.')
 ])
];
