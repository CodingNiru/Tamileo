package com.example.data

data class GrammarLesson(
    val id: Int,
    val title: String,
    val tamilTitle: String,
    val summary: String,
    val contentEnglish: String,
    val contentTamil: String,
    val examples: List<ExamplePair>,
    val xpReward: Int = 50
)

data class ExamplePair(
    val english: String,
    val tamil: String,
    val pronunciationTip: String = ""
)

data class VocabWord(
    val english: String,
    val tamil: String,
    val phonetic: String,
    val definition: String,
    val exampleEng: String,
    val exampleTam: String,
    val category: String = "Essential"
)

data class QuizQuestion(
    val questionTamil: String,
    val questionEnglish: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class Quiz(
    val id: String,
    val title: String,
    val tamilTitle: String,
    val description: String,
    val questions: List<QuizQuestion>,
    val xpReward: Int = 100
)

object LessonAndQuizData {

    val vocabWords = listOf(
        // Essentials (Level 1 words)
        VocabWord("Hello / Greetings", "வணக்கம்", "Va-nak-kam", "The universal respectful greeting in Tamil.", "Hello teacher!", "வணக்கம் ஆசிரியர் அவர்களே!", "Essential"),
        VocabWord("Thank You", "நன்றி", "Nan-dri", "Expresses polite gratitude and appreciation.", "Thank you for the delicious food.", "சுவையான உணவிற்கு நன்றி.", "Essential"),
        VocabWord("Please", "தயவுசெய்து", "Tha-ya-vu-sei-thu", "Polite additive used to request action.", "Please give me some water.", "தயவுசெய்து எனக்கு கொஞ்சம் தண்ணீர் கொடுங்கள்.", "Essential"),
        VocabWord("Sorry", "மன்னிக்கவும்", "Man-nik-ka-vum", "Used to apologize or express regret.", "Sorry for making you wait.", "உங்களை காத்திருக்க வைத்ததற்கு மன்னிக்கவும்.", "Essential"),
        VocabWord("Love", "அன்பு", "An-bu", "The primary emotion of kindness and affection.", "Live with love in your heart.", "மனதில் அன்புடன் வாழுங்கள்.", "Essential"),
        VocabWord("House", "வீடு", "Vee-du", "The place where a family lives.", "This is my beautiful home.", "இது என் அழகான வீடு.", "Essential"),
        VocabWord("Water", "தண்ணீர்", "Than-neer", "Essential liquid required for drinking.", "May I drink some water?", "நான் கொஞ்சம் தண்ணீர் குடிக்கலாமா?", "Essential"),
        VocabWord("Food", "சாப்பாடு", "Saa-paa-du", "Meal prepared for consumption.", "Is the food ready?", "சாப்பாடு தயாராகிவிட்டதா?", "Essential"),
        VocabWord("Friend", "நண்பன்", "Nan-ban", "A close companion.", "Kumar is my best friend.", "குமார் என் சிறந்த நண்பன்.", "Essential"),
        VocabWord("Mother", "அம்மா", "Am-ma", "Term of respect for one's mother.", "My mother cooks delicious food.", "என் அம்மா சுவையாக சமைக்கிறார்கள்.", "Essential"),
        VocabWord("Father", "அப்பா", "Ap-pa", "Term of respect for one's father.", "My father walks every evening.", "என் அப்பா தினமும் மாலை நடக்கிறார்.", "Essential"),
        VocabWord("Yes", "ஆம்", "Aam", "Expression of agreement.", "Yes, I will study Tamil.", "ஆம், நான் தமிழ் படிப்பேன்.", "Essential"),
        VocabWord("No", "இல்லை", "Il-lai", "Expression of negation.", "No, she is not here.", "இல்லை, அவள் இங்கே இல்லை.", "Essential"),
        VocabWord("Today", "இன்று", "In-dru", "On this current calendar day.", "Today is a beautiful day.", "இன்று ஒரு அழகான நாள்.", "Essential"),
        
        // Intermediate (Level 2/3 words)
        VocabWord("Tomorrow", "நாளை", "Naa-lai", "The day after today.", "Let's meet tomorrow.", "நாளை சந்திப்போம்.", "Intermediate"),
        VocabWord("Yesterday", "நேற்று", "Naet-ru", "The day before today.", "I came yesterday.", "நான் நேற்று வந்தேன்.", "Intermediate"),
        VocabWord("School", "பள்ளி", "Pal-li", "An educational institution.", "Go to school on time.", "நேரத்திற்கு பள்ளிக்கு போங்கள்.", "Intermediate"),
        VocabWord("Book", "புத்தகம்", "Puth-tha-gam", "Document containing printed pages.", "Read this interesting book.", "இந்த சுவாரஸ்யமான புத்தகத்தை படியுங்கள்.", "Intermediate"),
        VocabWord("Milk", "பால்", "Paal", "A nutrient-rich liquid food.", "Drink some warm milk.", "தூங்குவதற்கு முன் பால் குடியுங்கள்.", "Intermediate"),
        VocabWord("Tree", "மரம்", "Ma-ram", "A woody perennial plant.", "The tree gives good shade.", "இந்த மரம் நல்ல நிழல் தருகிறது.", "Intermediate"),
        VocabWord("Flower", "பூ", "Poo", "The seed-bearing part of a plant.", "This is a red flower.", "இது ஒரு சிவப்பு பூ.", "Intermediate"),
        VocabWord("Wind / Air", "காற்று", "Kaat-ru", "Natural movement of the air.", "Cool wind is blowing.", "குளிர்ந்த காற்று வீசுகிறது.", "Intermediate"),
        VocabWord("Sun", "சூரியன்", "Soo-ri-yan", "The star around which the earth orbits.", "The sun is hot today.", "இன்று சூரியன் கதிர்களால் சுடுகிறது.", "Intermediate"),
        VocabWord("Moon", "நிலா", "Ni-laa", "The natural satellite of the earth.", "The moon looks beautiful.", "இரவில் நிலா அழகாகத் தெரிகிறது.", "Intermediate"),
        VocabWord("Fruit", "பழம்", "Pa-lam", "Sweet and fleshy product of a tree.", "I like mango fruit.", "எனக்கு மாம்பழம் பிடிக்கும்.", "Intermediate"),
        VocabWord("Vegetable", "காய்கறி", "Kaai-ga-ri", "Plant used as food.", "Eat fresh vegetables daily.", "தினமும் புதிய காய்கறிகளைச் சாப்பிடுங்கள்.", "Intermediate"),
        VocabWord("Sky", "வானம்", "Vaa-nam", "The upper atmosphere seen from earth.", "The sky is blue.", "வானம் நீல நிறத்தில் உள்ளது.", "Intermediate"),
        VocabWord("Path / Way", "வழி", "Va-li", "A track or course for traveling.", "Show me the path.", "எனக்கு வழி காட்டுங்கள்.", "Intermediate"),
        
        // Advanced (Level 4/5 words)
        VocabWord("Family", "குடும்பம்", "Ku-dum-bam", "A group of parents and children.", "My family lives in Madurai.", "என் குடும்பம் மதுரையில் வாழ்கிறது.", "Advanced"),
        VocabWord("Knowledge", "அறிவு", "A-ri-vu", "Skills and facts acquired through experience.", "Knowledge is power.", "அறிவே ஆற்றல்.", "Advanced"),
        VocabWord("Happiness", "மகிழ்ச்சி", "Ma-gilt-chi", "The state of being happy.", "I feel great happiness.", "எனக்கு மிகுந்த மகிழ்ச்சி.", "Advanced"),
        VocabWord("Country / Nation", "நாடு", "Naa-du", "A nation with its own government.", "My country is India.", "என் நாடு இந்தியா.", "Advanced"),
        VocabWord("Language", "மொழி", "Mo-zhi", "A system of communication.", "Tamil is an ancient language.", "தமிழ் ஒரு பழமையான மொழி.", "Advanced"),
        VocabWord("World", "உலகம்", "U-la-gam", "The earth together with all of its countries.", "The world is peaceful.", "உலகம் அமைதியாக இருக்கிறது.", "Advanced"),
        VocabWord("Time", "காலம்", "Kaa-lam", "The indefinite continued progress of existence.", "Time is precious.", "காலம் பொன் போன்றது.", "Advanced"),
        VocabWord("Life", "வாழ்க்கை", "Vaal-kkai", "The period between birth and death.", "Life is beautiful.", "வாழ்க்கை அழகானது.", "Advanced"),
        VocabWord("Success", "வெற்றி", "Vet-ri", "The accomplishment of an aim or purpose.", "Success requires hard work.", "வெற்றிக்கு கடின உழைப்பு தேவை.", "Advanced"),
        VocabWord("Help / Service", "உதவி", "U-tha-vi", "Action of helping someone.", "Please help me.", "எனக்கு உதவி செய்யுங்கள்.", "Advanced"),
        VocabWord("Work / Job", "வேலை", "Vae-lai", "Activity involving mental or physical effort.", "He went to work.", "அவர் வேலைக்குச் சென்றார்.", "Advanced"),
        VocabWord("Mind / Heart", "மனம்", "Ma-nam", "The element of a person that enables awareness.", "Keep a pure mind.", "தூய்மையான மனதை வைத்திருங்கள்.", "Advanced"),
        VocabWord("Gift / Reward", "பரிசு", "Pa-ri-su", "A thing given willingly to someone.", "I received a reward.", "எனக்கு ஒரு பரிசு கிடைத்தது.", "Advanced"),
        VocabWord("Dream", "கனவு", "Ka-na-vu", "An aspirational series of thoughts.", "Follow your dreams.", "உங்கள் கனவுகளைப் பின்பற்றுங்கள்.", "Advanced"),
        
        // Literary / Academic (Level 6+ words)
        VocabWord("Sweetness", "இனிமை", "I-ni-mai", "The quality of being sweet and pleasant.", "Tamil has great sweetness.", "தமிழ் மொழி இனிமை நிறைந்தது.", "Literary"),
        VocabWord("Honor / Respect", "மரியாதை", "Ma-ri-yaa-thai", "High esteem or regard for someone.", "Give respect to elders.", "பெரியவர்களுக்கு மரியாதை கொடுங்கள்.", "Literary"),
        VocabWord("Culture", "கலாச்சாரம்", "Ka-laac-chaa-ram", "The ideas and social behavior of a society.", "Tamil culture is ancient.", "தமிழ் கலாச்சாரம் பழமையானது.", "Literary"),
        VocabWord("Literature", "இலக்கியம்", "I-lak-ki-yam", "Written works of superior or lasting merit.", "Read ancient literature.", "பண்டைய இலக்கியங்களை வாசியுங்கள்.", "Literary"),
        VocabWord("Discipline", "ஒழுக்கம்", "O-lut-kam", "The pattern of training behavior.", "Discipline is greater than life.", "ஒழுக்கம் உயிரினும் மேலானது.", "Literary"),
        VocabWord("Virtue / Righteousness", "அறம்", "A-ram", "Moral virtue and ethical conduct.", "Practice virtue daily.", "அறம் செய்ய விரும்பு.", "Literary"),
        VocabWord("Nature", "இயற்கை", "I-yart-kai", "The phenomena of the physical world collectively.", "Protect our nature.", "இயற்கையைப் பாதுகாப்போம்.", "Literary"),
        VocabWord("Patience", "பொறுமை", "Po-ru-mai", "The capacity to accept delay calmly.", "Patience brings success.", "பொறுமை வெற்றியைத் தரும்.", "Literary"),
        VocabWord("Peace", "அமைதி", "A-mai-thi", "Freedom from disturbance or anxiety.", "Meditation brings peace.", "தியானம் அமைதி தரும்.", "Literary"),
        VocabWord("Truth", "உண்மை", "Un-mai", "The quality or state of being true.", "Speak the truth always.", "எப்போதும் உண்மை பேசுங்கள்.", "Literary"),
        VocabWord("Gratitude", "நன்றியுணர்வு", "Nan-dri-yun-ar-vu", "The state of being grateful.", "Maintain gratitude.", "நன்றியுணர்வுடன் திகழுங்கள்.", "Literary"),
        VocabWord("Wisdom", "ஞானம்", "Gnya-nam", "Having experience and good judgment.", "Seek wisdom through learning.", "கல்வியால் ஞானத்தைப் பெறுங்கள்.", "Literary")
    )

    val grammarLessons: List<GrammarLesson> = run {
        val list = mutableListOf<GrammarLesson>()
        
        // Classic five hand-written lessons
        list.add(
            GrammarLesson(
                id = 1,
                title = "Essential Greetings & Manners",
                tamilTitle = "அடிப்படை வாழ்த்துக்கள்",
                summary = "Unlock basic greetings, polite terms, and social gestures to speak friendly Tamil with locals.",
                contentEnglish = "In Tamil, the most prominent greeting is 'வணக்கம்' (Vanakkam). It roughly means 'Salutations' or 'Greetings' and is delivered with hands joined together in a prayer posture. To thank someone, say 'நன்றி' (Nandri). When requesting politely, use 'தயவுசெய்து' (Thayavu seithu). For apologies, say 'மன்னிக்கவும்' (Mannikkavum). For saying goodbye, Tamil speakers traditionally say 'போய்விட்டு வருகிறேன்' (Poi-vittu varugirean), which literally translates to 'I will leave and return!' rather than a definitive permanent farewell.",
                contentTamil = "ஆங்கிலம் பேசுபவர்களுக்கு தமிழ் கற்பிக்கும் போது, 'வணக்கம்' போன்ற வாழ்த்துக்கள் மிக முக்கியம். கைகளை கூப்பிச் சொல்லும் வணக்கம், மரியாதையின் அடையாளமாகும். நன்றி, தயவுசெய்து மற்றும் மன்னிக்கவும் ஆகிய வார்த்தைகள் அன்றாட உரையாடல்களில் உபயோகமாக இருக்கும். விடைபெறும் போது 'பை' (Bye) என்று சொல்லாமல் 'போய்விட்டு வருகிறேன்' என்று கூறுவது தமிழ் கலாச்சாரமாகும்.",
                examples = listOf(
                    ExamplePair("Hello, how are you?", "வணக்கம், நீங்கள் எப்படி இருக்கிறீர்கள்?", "Va-nak-kam, neen-gal ep-padi iruk-keer-gal?"),
                    ExamplePair("Please come inside.", "தயவுசெய்து உள்ளே வாருங்கள்.", "Tha-ya-vu-sei-thu ul-lae vaa-run-gal."),
                    ExamplePair("Thank you very much.", "மிக்க நன்றி.", "Mik-ka nan-dri."),
                    ExamplePair("Apologies for being late.", "தாமதமாக வந்ததற்கு மன்னிக்கவும்.", "Thaa-ma-tha-maa-ga van-tha-thar-ku man-nik-ka-vum.")
                )
            )
        )
        list.add(
            GrammarLesson(
                id = 2,
                title = "Personal Pronouns & Respect",
                tamilTitle = "பிரதிபெயர்கள் மற்றும் மரியாதை",
                summary = "Learn how to refer to yourself, friends, and elders. Discover Tamil's beautiful gradient of respect.",
                contentEnglish = "Tamil pronouns have different levels of politeness! 'Naan' (நான்) is 'I'. 'Naam' (நாம்) is 'We' (inclusive, i.e., both you and me) while 'Naangal' (நாங்கள்) is 'We' (exclusive, excluding the listener). 'Nee' (நீ) is a very informal 'You' used with kids and intimate friends. 'Neengal' (நீங்கள்) is the polite, respectful 'You' used with elders and strangers. Similarly, 'Avan' (அவன்) is 'He' (informal), while 'Avar' (அவர்) is the respectful 'He' or 'She'. 'Aval' (அவள் - She) and 'Adhu' (அது - It) complete our pronouns.",
                contentTamil = "தமிழில் பிரதிபெயர்களுக்கு தனித்தனியாக மரியாதை விதிகள் உண்டு. நண்பர்களுக்கு 'நீ' என்றும், பெரியவர்களுக்கு 'நீங்கள்' என்றும் சொல்ல வேண்டும். அதே போல் அவன் என்பதற்கு பதிலாக 'அவர்' என மரியாதையாக அழைக்கிறோம். நாம்/நாங்கள் என்ற இரண்டு 'We' பயன்பாடுகளும் உள்ளன.",
                examples = listOf(
                    ExamplePair("I am a student.", "நான் ஒரு மாணவன்.", "Naan o-ru maa-na-van."),
                    ExamplePair("We are friends.", "நாம் நண்பர்கள்.", "Naam nan-bar-gal."),
                    ExamplePair("Who are you? (Respectful)", "நீங்கள் யார்?", "Neen-gal yaar?"),
                    ExamplePair("He is writing. (Respectful)", "அவர் எழுதுகிறார்.", "A-var e-lu-thu-gi-raar.")
                )
            )
        )
        list.add(
            GrammarLesson(
                id = 3,
                title = "The SOV Word Order",
                tamilTitle = "வாக்கிய அமைப்பு முறை (SOV)",
                summary = "Tamil has a different sentence heartbeat than English! Master Subject-Object-Verb mapping.",
                contentEnglish = "While English is a Subject-Verb-Object (SVO) language, Tamil is strictly Subject-Object-Verb (SOV). In English, you say: 'I (S) drink (V) water (O)'. In Tamil, you must organize your thoughts as: 'I (S) water (O) drink (V)' -> 'நான் (S) தண்ணீர் (O) குடிக்கிறேன் (V)' (Naan thanneer kudikkirean). Place the verb (the pure action word) at the very end of your expression!",
                contentTamil = "ஆங்கிலத்தில் SVO (எழுவாய்-பயனிலை-செயப்படுபொருள்) வரிசையில் வாக்கியத்தை அமைப்போம். ஆனால் தமிழில் SOV (எழுவாய்-செயப்படுபொருள்-பயனிலை) என்றே அமைய வேண்டும். உதாரணமாக, 'I eat apple' என்பது தமிழில் 'நான் ஆப்பிள் சாப்பிடுகிறேன்' என்று மாறுவதை உணருங்கள்.",
                examples = listOf(
                    ExamplePair("I eat rice.", "நான் சாதம் சாப்பிடுகிறேன்.", "Naan saa-tham saa-pidu-girean."),
                    ExamplePair("My father bought a car.", "என் அப்பா ஒரு கார் வாங்கினார்.", "En ap-pa o-ru car vaan-gi-naar."),
                    ExamplePair("Cats catch mice.", "பூனைகள் எலிகளைப் பிடிக்கின்றன.", "Poo-nai-gal e-li-ga-lai pi-dik-kin-dra-na.")
                )
            )
        )
        list.add(
            GrammarLesson(
                id = 4,
                title = "Everyday Descriptives & Verbs",
                tamilTitle = "அன்றாட வார்த்தைகள் & வினைகள்",
                summary = "Equip your mind with major active verbs like go, eat, read, and sleep in present tense.",
                contentEnglish = "Most present tense verbs in Tamil end with markers indicating who is doing the action. If 'I' am doing it, it ends with '-eane' (e.g. குடிக்கிறேன் - kudikkireane). If 'We' are doing it, it ends in '-oam' (குடிக்கிறோம்). Action roots include: 'Po' (போ) - Go, 'Va' (வா) - Come, 'Saa-pi-du' (சாப்பிடு) - Eat, 'Padi' (படி) - Read/Learn, 'Thoon-gu' (தூங்கு) - Sleep.",
                contentTamil = "தமிழ் வினைகள் செய்பவருக்கேற்ப மாறும். நான் சாப்பிடுகிறேன் (I eat) என்றும், நாம் சாப்பிடுகிறோம் (We eat) என்றும் இறுதி விகுதி மாறுபடுவதைக் கற்றுத் தருகிறோம். முக்கிய வினைவேர்கள்: போ, வா, சாப்பிடு, தூங்கு போன்றவை.",
                examples = listOf(
                    ExamplePair("I am going home.", "நான் வீட்டிற்குப் போகிறேன்.", "Naan vee-tir-ku po-gi-rean."),
                    ExamplePair("Please come here.", "தயவுசெய்து இங்கே வாருங்கள்.", "Tha-ya-vu-sei-thu in-gae vaa-run-gal."),
                    ExamplePair("I am reading a book.", "நான் ஒரு புத்தகம் படிக்கிறேன்.", "Naan o-ru puth-tha-gam padi-kki-rean."),
                    ExamplePair("We are drinking water.", "நாங்கள் தண்ணீர் குடிக்கிறோம்.", "Naan-gal than-neer ku-di-kki-roam.")
                )
            )
        )
        list.add(
            GrammarLesson(
                id = 5,
                title = "How to Ask Questions",
                tamilTitle = "கேள்வி கேட்கும் முறைகள்",
                summary = "Discover interrogatives like what, why, when, and where. Start asking questions in Tamil like a champion.",
                contentEnglish = "To ask questions in Tamil, you can use question pronouns usually placed before the verb. 'Enna' (என்ன) is What. 'Engae' (எங்கே) is Where. 'Ean' (ஏன்) is Why. 'Eppadi' (எப்படி) is How. 'Yaar' (யார்) is Who. Unlike English, you do not need to flip auxiliary verbs; simply place these question words into the sentence near the object position or at the start!",
                contentTamil = "கேள்விகள் கேட்க என்ன, எங்கே, ஏன், எப்படி, யார் ஆகிய வினாச்சொற்கள் தமிழில் பயன்படுகின்றன. வாக்கியத்தில் துணைவினைகளை மாற்றாமல் இயல்பான வரிசையில் வினாச்சொல்லை சேர்த்தால் போதுமானது.",
                examples = listOf(
                    ExamplePair("What is your name?", "உங்கள் பெயர் என்ன?", "Un-gal pe-yar en-na?"),
                    ExamplePair("Where is my house?", "என் வீடு எங்கே இருக்கிறது?", "En vee-du en-gae iruk-ki-rathu?"),
                    ExamplePair("Why are you laughing?", "நீ ஏன் சிரிக்கிறாய்?", "Nee ean si-rik-ki-raai?"),
                    ExamplePair("How is the food?", "சாப்பாடு எப்படி இருக்கிறது?", "Saa-paa-du ep-padi iruk-ki-rathu?")
                )
            )
        )

        // Programmatic progression details up to 80 lessons
        val topics = listOf(
            Pair("Singular Noun Plurals", "Noun plurals typically end with the suffix -கள் (gal). For example, 'வீடு' (house) becomes 'வீடுகள்' (houses)."),
            Pair("Locative Case '-il'", "To mark location inside or on a noun, append the locative suffix '-il' (இல்). For example, 'வீடு' -> 'வீட்டில்' (in the house)."),
            Pair("Dative Case '-ku'", "To specify direction or destination to somewhere, use '-ku' (க்கு). For example, 'பள்ளி' (school) -> 'பள்ளிக்கு' (to school)."),
            Pair("Genitive Case '-in'", "To show possession like 'of' or 'mine', use '-in' (இன்) or '-udaiya' (உடைய). For example, 'அம்மா' -> 'அம்மாவின்' (of mother)."),
            Pair("Cardinal Numbers 1 to 10", "Master counting from 1 to 10: ஒன்று (one), இரண்டு (two), மூன்று (three), நான்கு (four), ஐந்து (five)."),
            Pair("Basic Colors", "Learn core Tamil colors: சிவப்பு (red), நீலம் (blue), பச்சை (green), மஞ்சள் (yellow), வெள்ளை (white)."),
            Pair("Family Members", "Primary relations: அண்ணன் (elder brother), தம்பி (younger brother), அக்கா (elder sister), தங்கை (younger sister)."),
            Pair("Days of the Week", "Learn relative days: திங்கள் (Monday), செவ்வாய் (Tuesday), புதன் (Wednesday), வியாழன் (Thursday), வெள்ளி (Friday)."),
            Pair("Time of the Day", "Express time windows: காலை (morning), மதியம் (noon), மாலை (evening), இரவு (night)."),
            Pair("Expressing Likes with '-ku pidikkum'", "To express preferences, use Dative '-ku' with 'pidikkum'. For example, 'எனக்கு பழங்கள் பிடிக்கும்' (I like fruits)."),
            Pair("Expressing Wants with 'veandum'", "To demand something, use 'veandum'. For example, 'எனக்கு தண்ணீர் வேண்டும்' (I want water)."),
            Pair("Action verbs: To Go (poga)", "The direction verb 'poga' transforms into 'போகிறேன்' for the first person singular."),
            Pair("Action verbs: To Come (vara)", "The direction verb 'vara' transforms into 'வருகிறேன்' for the first person singular."),
            Pair("Action verbs: To Do (seyya)", "Use action verbs like 'seyya' (செய்கிறேன்) to indicate actions and tasks."),
            Pair("Present continuous marker '-kondiru'", "Add '-kondiru' to verbs to signify ongoing actions. For example, 'படித்துக் கொண்டிருக்கிறேன்' (I am reading)."),
            Pair("Simple Negations with 'illai'", "Negate present verbs by appending 'illai' (இல்லை). 'நான் வரவில்லை' (I am not coming).")
        )

        for (i in 6..80) {
            val topicPair = topics[(i - 6) % topics.size]
            val difficultyLabel = when {
                i <= 25 -> " (Beginner)"
                i <= 50 -> " (Intermediate)"
                i <= 70 -> " (Advanced)"
                else -> " (Literary Masterclass)"
            }
            
            val contentEng = "Step ${i} expands your control of standard Tamil through '${topicPair.first}'. \nGrammatical Focus: ${topicPair.second}"
            val contentTam = "இந்த ${i}-வது பாடத்தின் மூலம் '${topicPair.first}' சார்ந்த இலக்கண விதிகளைத் தெளிவாக அறியலாம்."
            
            list.add(
                GrammarLesson(
                    id = i,
                    title = "Topic ${i}: ${topicPair.first}${difficultyLabel}",
                    tamilTitle = "பகுதி ${i}",
                    summary = "Advance your knowledge of ${topicPair.first} through step-by-step guidance.",
                    contentEnglish = contentEng,
                    contentTamil = contentTam,
                    examples = listOf(
                        ExamplePair("This is part ${i}.", "இது பகுதி ${i}.", "I-thu pa-guth-thi $i."),
                        ExamplePair("I will study this.", "நான் இதை படிப்பேன்.", "Naan i-thai padi-ppean.")
                    )
                )
            )
        }
        list
    }

    val quizzes = listOf(
        Quiz(
            id = "greetings_quiz",
            title = "Greetings & Manners",
            tamilTitle = "வாழ்த்துக்கள் தேர்வு",
            description = "Test if you can say Hello, Thank you, and Please with correct traditional respect in Tamil.",
            questions = listOf(
                QuizQuestion(
                    questionEnglish = "What is the standard, respectful Tamil greeting spoken with folded hands?",
                    questionTamil = "கைகளைக் கூப்பி வணக்கம் சொல்வது எப்படி?",
                    options = listOf("Nandri", "Poittu Varugirean", "Vanakkam", "Mannikkavum"),
                    correctIndex = 2,
                    explanation = "'Vanakkam' is the universal prayer-posture greeting for all times of the day (வணக்கம்)."
                ),
                QuizQuestion(
                    questionEnglish = "How do you say 'Thank you' in Tamil to show gratitude?",
                    questionTamil = "அன்புடன் நன்றி சொல்லும் தமிழ் வார்த்தை எது?",
                    options = listOf("Thayavu Seithu", "Nandri", "Il-lai", "Naan"),
                    correctIndex = 1,
                    explanation = "'Nandri' translates to 'Thank you' or 'Gratitude' (நன்றி)."
                ),
                QuizQuestion(
                    questionEnglish = "When parting ways, what polite phrase is traditionally said instead of a strict goodbye?",
                    questionTamil = "விடைபெற்றுச் செல்லும்போது மரபாக என்ன சொல்ல வேண்டும்?",
                    options = listOf("Vanakkam", "Mannikkavum", "Aam", "Poi-vittu varugirean"),
                    correctIndex = 3,
                    explanation = "'Poi-vittu varugirean' translates to 'I will leave and return!' encouraging further visits."
                )
            )
        ),
        Quiz(
            id = "pronouns_quiz",
            title = "Pronouns and Politeness",
            tamilTitle = "பிரதிபெயர்கள் தேர்வு",
            description = "Test your skills on subject pronouns and polite elder address rules.",
            questions = listOf(
                QuizQuestion(
                    questionEnglish = "Which pronoun represents the polite, respectful form of 'You' used with elders and strangers?",
                    questionTamil = "பெரியவர்களிடம் பேசும் போது 'நீ' என்பதற்குப் பதிலாக எந்த வார்த்தையைப் பயன்படுத்த வேண்டும்?",
                    options = listOf("Nee", "Naan", "Neengal", "Adhu"),
                    correctIndex = 2,
                    explanation = "'Neengal' (நீங்கள்) adds the formal respect suffix, whereas 'Nee' is casual/intimate."
                ),
                QuizQuestion(
                    questionEnglish = "How do you translate the first-person singular 'I' to Tamil?",
                    questionTamil = "தன்னைக் குறிக்கும் 'நான்' என்பதற்கு இணையான தமிழ் சொல் எது?",
                    options = listOf("Naan", "Naam", "Nam-bi", "Avan"),
                    correctIndex = 0,
                    explanation = "'Naan' is the Tamil word meaning 'I' (நான்)."
                ),
                QuizQuestion(
                    questionEnglish = "What pronoun represents generic objects or animals ('It') in Tamil?",
                    questionTamil = "விலங்கு அல்லது அவிர்பொருளைக் குறிக்கும் 'அது' என்ற சொல் எது?",
                    options = listOf("He", "She", "Adhu", "They"),
                    correctIndex = 2,
                    explanation = "'Adhu' translates to 'It' or 'That' (அது)."
                )
            )
        ),
        Quiz(
            id = "sov_quiz",
            title = "Tamil Sentence Building",
            tamilTitle = "வாக்கிய அமைப்பு தேர்வு",
            description = "Validate your mastery of the Subject-Object-Verb (SOV) construction workflow.",
            questions = listOf(
                QuizQuestion(
                    questionEnglish = "What is the sentence syntax hierarchy of the Tamil language?",
                    questionTamil = "தமிழ் வாக்கிய அமைப்பிற்கான பொதுவான விதி என்ன?",
                    options = listOf("Subject-Verb-Object (SVO)", "Subject-Object-Verb (SOV)", "Verb-Subject-Object (VSO)", "Object-Verb-Subject (OVS)"),
                    correctIndex = 1,
                    explanation = "Tamil utilizes Subject-Object-Verb ordering. E.g. 'Naan (S) thanneer (O) kudikkirean (V)'."
                ),
                QuizQuestion(
                    questionEnglish = "Translate the sentence 'I eat rice' to Tamil using correct word order.",
                    questionTamil = "'I eat rice' - என்பதைச் சரியான தமிழ் இலக்கண அமைப்பில் உரைப்பது எப்படி?",
                    options = listOf("Naan saapidugirean saatham.", "Saatham naan saapidugirean.", "Naan saatham saapidugirean.", "Saapidugirean saatham naan."),
                    correctIndex = 2,
                    explanation = "S (Naan/I) + O (Saatham/Rice) + V (Saapidugirean/Eat) is 'Naan saatham saapidugirean' (நான் சாதம் சாப்பிடுகிறேன்)."
                ),
                QuizQuestion(
                    questionEnglish = "In Tamil, does the primary action verb reside at the start, middle, or end of the sentence?",
                    questionTamil = "தமிழ் வாக்கியத்தில் செயல் வினைச்சொல் எங்கே அமைந்திருக்க வேண்டும்?",
                    options = listOf("At the very beginning", "In the exact middle", "At the very end", "Anywhere is fine"),
                    correctIndex = 2,
                    explanation = "Tamil verbs are placed at the final/end slot of the clause."
                )
            )
        ),
        Quiz(
            id = "verbs_quiz",
            title = "Essential Verbs Tracker",
            tamilTitle = "முக்கிய வினைகள் தேர்வு",
            description = "Match active roots and handle verbs like eat, drink, walk, and sleep safely.",
            questions = listOf(
                QuizQuestion(
                    questionEnglish = "How do you translate the core action 'to eat' in Tamil?",
                    questionTamil = "உண்பதைக் குறிக்கும் வினைவேர் சொல் எது?",
                    options = listOf("Po", "Va", "Saapidu", "Thoongu"),
                    correctIndex = 2,
                    explanation = "'Saapidu' represents the command root for 'Eat' (சாப்பிடு)."
                ),
                QuizQuestion(
                    questionEnglish = "What does the sentence 'Naan vetirku pogirean' map to in English?",
                    questionTamil = "'நான் வீட்டிற்குப் போகிறேன்' - என்பதன் ஆங்கில மொழியாக்கம் என்ன?",
                    options = listOf("I am coming inside", "I am going home", "I am drinking water", "I am reading a book"),
                    correctIndex = 1,
                    explanation = "'Veedu' (home) + 'pogirean' (going) maps to 'I am going home'."
                ),
                QuizQuestion(
                    questionEnglish = "If a sentence is spoken by the group 'We', which suffix marker does the present verb take?",
                    questionTamil = "நாம்/நாங்கள் செய்யும் செயலில் வினைச்சொல் எவ்விகுதியில் முடியும்?",
                    options = listOf("-eane", "-oam", "-angal", "-vum"),
                    correctIndex = 1,
                    explanation = "Plural collective verbs end with '-oam', like 'saapidugi-roam' ( we eat)."
                )
            )
        ),
        Quiz(
            id = "wh_quiz",
            title = "Tamil Interrogatives",
            tamilTitle = "வினாச்சொற்கள் தேர்வு",
            description = "Check if you can ask what, where, why, and how in conversational Tamil.",
            questions = listOf(
                QuizQuestion(
                    questionEnglish = "Translate the question word 'What' into Tamil.",
                    questionTamil = "'என்ன' என்பதன் ஆங்கில கேள்விச் சொல் எது?",
                    options = listOf("Engae", "Enna", "Ean", "Eppadi"),
                    correctIndex = 1,
                    explanation = "'Enna' stands for 'What' (என்ன)."
                ),
                QuizQuestion(
                    questionEnglish = "You want to find the restroom. How do you say 'Where' in Tamil?",
                    questionTamil = "இடம் கேட்கப் பயன்படும் 'எங்கே' என்ற சொல் எது?",
                    options = listOf("Enna", "Ean", "Engae", "Yaar"),
                    correctIndex = 2,
                    explanation = "'Engae' stands for 'Where' (எங்கே)."
                ),
                QuizQuestion(
                    questionEnglish = "'Eppadi' translates to which inquiry word in English?",
                    questionTamil = "'எப்படி' என்ற தமிழ் வார்த்தைக்கு இணையான ஆங்கிலச் சொல் எது?",
                    options = listOf("What", "Why", "Where", "How"),
                    correctIndex = 3,
                    explanation = "'Eppadi' queries procedural methods, translating to 'How' (எப்படி)."
                )
            )
        )
    )
}
