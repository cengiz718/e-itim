import { EducationalGameDef } from './educationalGames';
export const ADDITIONAL_EDUCATIONAL_GAMES:EducationalGameDef[]=[
  {
    "id": "game-141-arabic-trace",
    "num": 141,
    "title": "Renkli Kur'an Harflerini İzle",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Arapça harfleri büyük ve renkli örnek üzerinden parmağınla izle; her harfi dinle ve çalışmanı kaydet.",
    "difficulty": "Kolay",
    "reportSubject": "islami",
    "engine": "canvas-draw",
    "accent": "bg-emerald-50 text-emerald-800 border-emerald-200",
    "canvasMode": "arabic"
  },
  {
    "id": "game-142-arabic-letter-memory",
    "num": 142,
    "title": "Arapça Harf Hafıza Kartları",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Arapça harfleri isimleriyle eşleştir.",
    "difficulty": "Kolay",
    "reportSubject": "islami",
    "engine": "memory-pairs",
    "accent": "bg-emerald-50 text-emerald-800 border-emerald-200",
    "memoryPairs": [
      {
        "id": "ar0",
        "a": "ا",
        "b": "Elif"
      },
      {
        "id": "ar1",
        "a": "ب",
        "b": "Be"
      },
      {
        "id": "ar2",
        "a": "ت",
        "b": "Te"
      },
      {
        "id": "ar3",
        "a": "ث",
        "b": "Se"
      },
      {
        "id": "ar4",
        "a": "ج",
        "b": "Cim"
      },
      {
        "id": "ar5",
        "a": "ح",
        "b": "Ha"
      }
    ]
  },
  {
    "id": "game-143-arabic-vowels",
    "num": 143,
    "title": "Hareke ve Sesleri Öğren",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Üstün, esre ve ötre işaretlerini tanı; temel seslerini dinle.",
    "difficulty": "Kolay",
    "reportSubject": "islami",
    "engine": "timed-quiz",
    "accent": "bg-emerald-50 text-emerald-800 border-emerald-200",
    "quizItems": [
      {
        "prompt": "Üstün işareti harfin neresine konur?",
        "choices": [
          "Üstüne",
          "Altına",
          "Yanına",
          "Alt satıra"
        ],
        "correct": 0
      },
      {
        "prompt": "Esre işareti harfin neresine konur?",
        "choices": [
          "Üstüne",
          "Altına",
          "Yanına",
          "Başına"
        ],
        "correct": 1
      },
      {
        "prompt": "Ötre işareti hangi sesi verir?",
        "choices": [
          "A/E",
          "İ",
          "U/Ü",
          "O"
        ],
        "correct": 2
      },
      {
        "prompt": "Harfleri öğrenirken önce ne yapmalıyız?",
        "choices": [
          "Şekline bakıp sesini dinlemeliyiz",
          "Hızlıca geçmeliyiz",
          "Ezberlemeden atlamalıyız",
          "Rastgele seçmeliyiz"
        ],
        "correct": 0
      }
    ]
  },
  {
    "id": "game-144-extra",
    "num": 144,
    "title": "Hayvan Sesleri ve Yavruları",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Hayvanları sesleri ve yavru adlarıyla tanı.",
    "difficulty": "Kolay",
    "reportSubject": "oyunlar",
    "engine": "timed-quiz",
    "accent": "bg-sky-50 text-sky-800 border-sky-200",
    "quizItems": [
      {
        "prompt": "Koyunun yavrusuna ne denir?",
        "choices": [
          "Kuzu",
          "Tay",
          "Buzağı",
          "Civciv"
        ],
        "correct": 0
      },
      {
        "prompt": "Atın yavrusuna ne denir?",
        "choices": [
          "Civciv",
          "Tay",
          "Kuzu",
          "Enik"
        ],
        "correct": 1
      },
      {
        "prompt": "İnek nasıl ses çıkarır?",
        "choices": [
          "Miyav",
          "Möö",
          "Hav hav",
          "Vak vak"
        ],
        "correct": 1
      },
      {
        "prompt": "Köpek nasıl ses çıkarır?",
        "choices": [
          "Hav hav",
          "Miyav",
          "Möö",
          "Cik cik"
        ],
        "correct": 0
      }
    ]
  },
  {
    "id": "game-145-extra",
    "num": 145,
    "title": "Meslek ve Araç Eşleştirme",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Meslekleri kullandıkları araçlarla tanı.",
    "difficulty": "Kolay",
    "reportSubject": "oyunlar",
    "engine": "timed-quiz",
    "accent": "bg-sky-50 text-sky-800 border-sky-200",
    "quizItems": [
      {
        "prompt": "Doktorun kullandığı araç hangisidir?",
        "choices": [
          "Stetoskop",
          "Çekiç",
          "Fırça",
          "Direksiyon"
        ],
        "correct": 0
      },
      {
        "prompt": "Marangoz hangi aracı kullanır?",
        "choices": [
          "Testere",
          "Tencere",
          "Mikrofon",
          "Termometre"
        ],
        "correct": 0
      },
      {
        "prompt": "Ressam ne kullanır?",
        "choices": [
          "Fırça",
          "Stetoskop",
          "Direksiyon",
          "Makas"
        ],
        "correct": 0
      },
      {
        "prompt": "İtfaiyeci hangi aracı kullanır?",
        "choices": [
          "Yangın hortumu",
          "Tarak",
          "Cetvel",
          "Kaşık"
        ],
        "correct": 0
      }
    ]
  },
  {
    "id": "game-146-extra",
    "num": 146,
    "title": "Şekiller ve Günlük Eşyalar",
    "category": "Kur'an Harfleri & Hat",
    "desc": "Şekilleri çevrendeki nesnelerde bul.",
    "difficulty": "Kolay",
    "reportSubject": "oyunlar",
    "engine": "timed-quiz",
    "accent": "bg-sky-50 text-sky-800 border-sky-200",
    "quizItems": [
      {
        "prompt": "Top hangi şekle benzer?",
        "choices": [
          "Küre",
          "Küp",
          "Üçgen",
          "Kare"
        ],
        "correct": 0
      },
      {
        "prompt": "Zar hangi cisme benzer?",
        "choices": [
          "Küre",
          "Küp",
          "Silindir",
          "Koni"
        ],
        "correct": 1
      },
      {
        "prompt": "Dondurma külahı hangi cisme benzer?",
        "choices": [
          "Koni",
          "Küp",
          "Küre",
          "Silindir"
        ],
        "correct": 0
      },
      {
        "prompt": "Konserve kutusu hangi cisme benzer?",
        "choices": [
          "Silindir",
          "Küp",
          "Koni",
          "Piramit"
        ],
        "correct": 0
      }
    ]
  },
  {
    "id": "game-147-jigsaw",
    "num": 147,
    "title": "Hayvan Resmi Yapbozu",
    "category": "Gölge & Dikkat",
    "desc": "Parçaları doğru sırayla yerleştirerek hayvan sahnesini tamamla.",
    "difficulty": "Kolay",
    "reportSubject": "dikkat-hafiza",
    "engine": "jigsaw-puzzle",
    "accent": "bg-amber-50 text-amber-800 border-amber-200",
    "puzzleConfig": {
      "pieces": [
        "🦁",
        "🐾",
        "🌳",
        "☀️"
      ],
      "solution": [
        0,
        1,
        2,
        3
      ],
      "image": "🦁"
    }
  },
  {
    "id": "game-148-jigsaw",
    "num": 148,
    "title": "Çiftlik Yapbozu",
    "category": "Gölge & Dikkat",
    "desc": "Çiftlik sahnesinin parçalarını tamamla.",
    "difficulty": "Kolay",
    "reportSubject": "dikkat-hafiza",
    "engine": "jigsaw-puzzle",
    "accent": "bg-amber-50 text-amber-800 border-amber-200",
    "puzzleConfig": {
      "pieces": [
        "🐮",
        "🐔",
        "🚜",
        "🌾"
      ],
      "solution": [
        0,
        1,
        2,
        3
      ],
      "image": "🐮"
    }
  },
  {
    "id": "game-149-jigsaw",
    "num": 149,
    "title": "Deniz Dünyası Yapbozu",
    "category": "Gölge & Dikkat",
    "desc": "Deniz canlıları sahnesini tamamla.",
    "difficulty": "Orta",
    "reportSubject": "dikkat-hafiza",
    "engine": "jigsaw-puzzle",
    "accent": "bg-amber-50 text-amber-800 border-amber-200",
    "puzzleConfig": {
      "pieces": [
        "🐬",
        "🐠",
        "🐚",
        "🌊"
      ],
      "solution": [
        0,
        1,
        2,
        3
      ],
      "image": "🐬"
    }
  },
  {
    "id": "game-150-jigsaw",
    "num": 150,
    "title": "Uzay Yapbozu",
    "category": "Gölge & Dikkat",
    "desc": "Uzay sahnesinin parçalarını tamamla.",
    "difficulty": "Orta",
    "reportSubject": "dikkat-hafiza",
    "engine": "jigsaw-puzzle",
    "accent": "bg-amber-50 text-amber-800 border-amber-200",
    "puzzleConfig": {
      "pieces": [
        "🚀",
        "🌙",
        "⭐",
        "🪐"
      ],
      "solution": [
        0,
        1,
        2,
        3
      ],
      "image": "🚀"
    }
  },
  {
    "id": "game-151-jigsaw",
    "num": 151,
    "title": "Doğa Yapbozu",
    "category": "Gölge & Dikkat",
    "desc": "Doğa sahnesini parçaları yerleştirerek tamamla.",
    "difficulty": "Orta",
    "reportSubject": "dikkat-hafiza",
    "engine": "jigsaw-puzzle",
    "accent": "bg-amber-50 text-amber-800 border-amber-200",
    "puzzleConfig": {
      "pieces": [
        "🌻",
        "🦋",
        "🌳",
        "☁️"
      ],
      "solution": [
        0,
        1,
        2,
        3
      ],
      "image": "🌻"
    }
  },
  {
    "id": "game-152-animal-memory",
    "num": 152,
    "title": "Hayvanlar Resimli Hafıza",
    "category": "Zeka & Hafıza",
    "desc": "Hayvan resimlerini isimleriyle eşleştir.",
    "difficulty": "Kolay",
    "reportSubject": "dikkat-hafiza",
    "engine": "memory-pairs",
    "accent": "bg-emerald-50 text-emerald-800 border-emerald-200",
    "memoryPairs": [
      {
        "id": "an0",
        "a": "🐱",
        "b": "Kedi"
      },
      {
        "id": "an1",
        "a": "🐶",
        "b": "Köpek"
      },
      {
        "id": "an2",
        "a": "🐘",
        "b": "Fil"
      },
      {
        "id": "an3",
        "a": "🦁",
        "b": "Aslan"
      },
      {
        "id": "an4",
        "a": "🐬",
        "b": "Yunus"
      },
      {
        "id": "an5",
        "a": "🦋",
        "b": "Kelebek"
      }
    ]
  },
  {
    "id": "game-153-profession-memory",
    "num": 153,
    "title": "Meslekler Resimli Hafıza",
    "category": "Zeka & Hafıza",
    "desc": "Meslek resimlerini görev adlarıyla eşleştir.",
    "difficulty": "Kolay",
    "reportSubject": "oyunlar",
    "engine": "memory-pairs",
    "accent": "bg-violet-50 text-violet-800 border-violet-200",
    "memoryPairs": [
      {
        "id": "pr0",
        "a": "👩‍⚕️",
        "b": "Doktor"
      },
      {
        "id": "pr1",
        "a": "👨‍🏫",
        "b": "Öğretmen"
      },
      {
        "id": "pr2",
        "a": "👨‍🚒",
        "b": "İtfaiyeci"
      },
      {
        "id": "pr3",
        "a": "👩‍🍳",
        "b": "Aşçı"
      },
      {
        "id": "pr4",
        "a": "👨‍🌾",
        "b": "Çiftçi"
      },
      {
        "id": "pr5",
        "a": "👮",
        "b": "Polis"
      }
    ]
  }
];
