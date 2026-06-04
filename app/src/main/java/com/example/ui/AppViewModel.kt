package com.example.ui

import android.app.Application
import android.speech.tts.TextToSpeech
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

class AppViewModel(application: Application) : AndroidViewModel(application), TextToSpeech.OnInitListener {

    private val db = AppDatabase.getDatabase(application)
    private val repository = AppRepository(db)

    // Reactive states from Room
    val userProgress: StateFlow<UserProgress?> = repository.userProgressFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val favorites: StateFlow<List<FavoriteWord>> = repository.favoritesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val leaderboardBots: StateFlow<List<LeaderboardBot>> = repository.botsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Navigation and screen state
    var currentTab = mutableStateOf("home") // "home", "lessons", "quizzes", "games", "coach", "favorites"
        private set

    var activeLesson = mutableStateOf<GrammarLesson?>(null)
        private set

    // Text To Speech Engine
    private var tts: TextToSpeech? = null
    var isTtsAvailable = mutableStateOf(false)
        private set

    init {
        viewModelScope.launch {
            repository.ensureProfileAndBotsSeeded()
        }
        // Initialize TextToSpeech safely
        try {
            tts = TextToSpeech(application, this)
        } catch (e: Exception) {
            Log.e("AppViewModel", "TTS initialization error", e)
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val tamilLocale = Locale("ta", "IN")
            val result = tts?.setLanguage(tamilLocale)
            if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                isTtsAvailable.value = true
                tts?.language = tamilLocale
            } else {
                val fallbackTa = Locale("ta")
                val fallbackResult = tts?.setLanguage(fallbackTa)
                if (fallbackResult != TextToSpeech.LANG_MISSING_DATA && fallbackResult != TextToSpeech.LANG_NOT_SUPPORTED) {
                    isTtsAvailable.value = true
                    tts?.language = fallbackTa
                } else {
                    tts?.setLanguage(Locale.US)
                    isTtsAvailable.value = true
                }
            }
        }
    }

    fun speak(text: String) {
        if (isTtsAvailable.value) {
            val cleanSpeech = text.replace(Regex("\\(.*?\\)"), "").trim()
            if (cleanSpeech.isNotEmpty()) {
                tts?.speak(cleanSpeech, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        tts?.shutdown()
    }

    fun selectTab(tab: String) {
        currentTab.value = tab
        // Close active items when switching main tabs
        activeLesson.value = null
        activeQuiz.value = null
        matchGameActive.value = false
        scrambleActive.value = false
    }

    fun openLesson(lesson: GrammarLesson) {
        activeLesson.value = lesson
        currentTab.value = "lessons"
    }

    fun closeLesson() {
        viewModelScope.launch {
            activeLesson.value?.let {
                repository.completeLesson(it.id, it.xpReward)
            }
            activeLesson.value = null
        }
    }

    // --- QUIZ TAKING STATE ---
    var activeQuiz = mutableStateOf<Quiz?>(null)
        private set
    var currentQuestionIndex = mutableStateOf(0)
    var selectedOptionIndex = mutableStateOf(-1)
    var isAnswerSubmitted = mutableStateOf(false)
    var quizScore = mutableStateOf(0)
    var quizCompleted = mutableStateOf(false)

    fun startQuiz(quiz: Quiz) {
        activeQuiz.value = quiz
        currentQuestionIndex.value = 0
        selectedOptionIndex.value = -1
        isAnswerSubmitted.value = false
        quizScore.value = 0
        quizCompleted.value = false
        currentTab.value = "quizzes"
    }

    fun selectOption(index: Int) {
        if (!isAnswerSubmitted.value) {
            selectedOptionIndex.value = index
        }
    }

    fun submitAnswer() {
        val quiz = activeQuiz.value ?: return
        val currentQuest = quiz.questions[currentQuestionIndex.value]
        if (selectedOptionIndex.value == currentQuest.correctIndex) {
            quizScore.value += 1
            speak("Correct!")
        } else {
            speak("Incorrect sound.")
        }
        isAnswerSubmitted.value = true
    }

    fun nextQuestion() {
        val quiz = activeQuiz.value ?: return
        if (currentQuestionIndex.value + 1 < quiz.questions.size) {
            currentQuestionIndex.value += 1
            selectedOptionIndex.value = -1
            isAnswerSubmitted.value = false
        } else {
            quizCompleted.value = true
            if (quizScore.value > 0) {
                viewModelScope.launch {
                    val earnedXp = if (quizScore.value == quiz.questions.size) quiz.xpReward + 50 else quiz.xpReward
                    repository.completeQuiz(quiz.id, earnedXp)
                }
            }
        }
    }

    fun closeQuiz() {
        activeQuiz.value = null
        quizCompleted.value = false
    }

    // --- WORD MATCH GAME ---
    var matchGameActive = mutableStateOf(false)
    val scrambledEnglish = mutableStateListOf<String>()
    val scrambledTamil = mutableStateListOf<String>()
    var selectedEnglish = mutableStateOf("")
    var selectedTamil = mutableStateOf("")
    val matchedWords = mutableStateListOf<String>() // Set of English words matched successfully
    var matchGameFinished = mutableStateOf(false)
    var matchGameScore = mutableStateOf(0)
    var matchGameLimit = mutableStateOf(4) // Scales dynamically with level!

    fun startMatchGame() {
        matchGameActive.value = true
        matchGameFinished.value = false
        matchGameScore.value = 0
        matchedWords.clear()
        selectedEnglish.value = ""
        selectedTamil.value = ""

        val level = userProgress.value?.currentLevel ?: 1
        val limit = when {
            level <= 1 -> 4
            level == 2 -> 5
            level == 3 -> 6
            level == 4 -> 7
            else -> 8
        }
        matchGameLimit.value = limit

        // Select progressive difficulty random vocab words based on user's current level (Duolingo Style scaling)
        val wordPool = when {
            level <= 1 -> LessonAndQuizData.vocabWords.filter { it.category == "Essential" }
            level <= 3 -> LessonAndQuizData.vocabWords.filter { it.category == "Essential" || it.category == "Intermediate" }
            level <= 5 -> LessonAndQuizData.vocabWords.filter { it.category != "Literary" }
            else -> LessonAndQuizData.vocabWords
        }.ifEmpty { LessonAndQuizData.vocabWords }

        val shuffledVocab = wordPool.shuffled().take(limit)
        scrambledEnglish.clear()
        scrambledEnglish.addAll(shuffledVocab.map { it.english }.shuffled())
        
        scrambledTamil.clear()
        scrambledTamil.addAll(shuffledVocab.map { it.tamil }.shuffled())
    }

    fun clickEnglishWord(word: String) {
        if (matchedWords.contains(word)) return
        selectedEnglish.value = word
        checkMatch()
    }

    fun clickTamilWord(word: String) {
        val matchedEnglish = LessonAndQuizData.vocabWords.find { it.tamil == word }?.english ?: ""
        if (matchedWords.contains(matchedEnglish)) return
        selectedTamil.value = word
        checkMatch()
    }

    private fun checkMatch() {
        val eng = selectedEnglish.value
        val tam = selectedTamil.value
        if (eng.isNotEmpty() && tam.isNotEmpty()) {
            val correctTamil = LessonAndQuizData.vocabWords.find { it.english == eng }?.tamil ?: ""
            if (correctTamil == tam) {
                // Correct match!
                matchedWords.add(eng)
                speak(eng)
                matchGameScore.value += 20
                viewModelScope.launch {
                    repository.incrementMatchedCount()
                }
                if (matchedWords.size == matchGameLimit.value) {
                    matchGameFinished.value = true
                    viewModelScope.launch {
                        repository.addXp(matchGameLimit.value * 10) // End bonus scales with level!
                    }
                }
            } else {
                // Incorrect match, simple reset
                speak("Try again")
            }
            // Clear temporary selections
            selectedEnglish.value = ""
            selectedTamil.value = ""
        }
    }

    // --- SENTENCE SCRAMBLE GAME ---
    var scrambleActive = mutableStateOf(false)
    var scrambleWords = mutableStateListOf<String>()
    var scrambleUserAnswers = mutableStateListOf<String>()
    var scrambleTamilPrompt = mutableStateOf("")
    var scrambleTarget = mutableStateOf("")
    var scrambleFinished = mutableStateOf(false)
    var scrambleSuccess = mutableStateOf(false)

    private val easySentences = listOf(
        Pair("தயவுசெய்து தண்ணீர் கொடுங்கள்", "Please give water"),
        Pair("என் வீடு எங்கே இருக்கிறது", "Where is my house"),
        Pair("இங்கே வாருங்கள்", "Please come here"),
        Pair("மிக்க நன்றி", "Thank you very much")
    )

    private val mediumSentences = listOf(
        Pair("நான் தமிழ் கற்றுக் கொள்கிறேன்", "I am learning Tamil"),
        Pair("நீங்கள் என் சிறந்த நண்பன்", "You are my best friend"),
        Pair("வணக்கம் நீங்கள் எப்படி இருக்கிறீர்கள்", "Hello how are you"),
        Pair("இன்று ஒரு அழகான நாள்", "Today is a beautiful day"),
        Pair("அவர் ஒரு புத்தகம் படிக்கிறார்", "He is reading a book")
    )

    private val hardSentences = listOf(
        Pair("மிக்க நன்றி என் அன்பான நண்பரே", "Thank you very much my dear friend"),
        Pair("என் அம்மா சுவையான சாப்பாடு சமைக்கிறார்கள்", "My mother cooks delicious food"),
        Pair("தயவுசெய்து பள்ளிக்கு நேரத்திற்கு போங்கள்", "Please go to school on time"),
        Pair("நாங்கள் தினமும் சூடான பால் குடிக்கிறோம்", "We drink hot milk every day"),
        Pair("என் அப்பா மாலை பூங்காவில் நடக்கிறார்", "My father walks in the park in the evening")
    )

    fun startScrambleGame() {
        scrambleActive.value = true
        scrambleFinished.value = false
        scrambleSuccess.value = false
        scrambleUserAnswers.clear()

        val level = userProgress.value?.currentLevel ?: 1
        val pool = when {
            level <= 1 -> easySentences
            level <= 3 -> mediumSentences
            else -> hardSentences
        }
        val sample = pool.random()
        scrambleTarget.value = sample.first
        scrambleTamilPrompt.value = sample.second

        val words = sample.first.split(" ").shuffled()
        scrambleWords.clear()
        scrambleWords.addAll(words)
    }

    fun selectScrambleWord(word: String) {
        scrambleUserAnswers.add(word)
        scrambleWords.remove(word)

        if (scrambleWords.isEmpty()) {
            val userSentence = scrambleUserAnswers.joinToString(" ")
            scrambleFinished.value = true
            if (userSentence == scrambleTarget.value) {
                scrambleSuccess.value = true
                speak("Success!")
                viewModelScope.launch {
                    repository.addXp(30)
                }
            } else {
                speak("Oops, not quite")
            }
        }
    }

    fun resetScrambleWord(word: String) {
        if (scrambleFinished.value) return // Block edits once finished
        scrambleUserAnswers.remove(word)
        scrambleWords.add(word)
    }

    // --- FAVORITES ACTION ---
    fun toggleFavorite(word: VocabWord) {
        viewModelScope.launch {
            val isFav = repository.isFavorite(word.english)
            if (isFav) {
                repository.removeFavorite(word.english)
            } else {
                repository.addFavorite(
                    FavoriteWord(
                        english = word.english,
                        tamil = word.tamil,
                        phonetic = word.phonetic,
                        sentenceEng = word.exampleEng,
                        sentenceTam = word.exampleTam
                    )
                )
            }
        }
    }

    // --- AI COACH CONVERSATIONAL AND SPEECH STUFF ---
    var challengeIndex = mutableStateOf(0)
    private val speechChallenges = listOf(
        "வணக்கம், நீங்கள் எப்படி இருக்கிறீர்கள்? (Vanakkam, neengal eppadi irukkeergal?)",
        "தமிழ் மிகவும் இனிமையான மொழி (Tamil migavum inimaiyaana mozhi)",
        "சுவையான சாப்பாடு மற்றும் நல்ல தண்ணீர் (Suvaiyaana saapaadu mattrum nalla thanneer)",
        "என் நண்பன் எனக்கு தமிழ் கற்றுத் தருகிறான் (En nanban enakku Tamil katru tharugiraan)",
        "மிக்க நன்றி, மீண்டும் சந்திப்போம் (Mikka nandri, meendum sandhippom)"
    )

    var currentChallenge = mutableStateOf(speechChallenges[0])
    var userAttempt = mutableStateOf("")
    var coachFeedback = mutableStateOf<String?>(null)
    var isCoachLoading = mutableStateOf(false)

    // --- AI TUTOR SEARCH & QUICK START HELPER STUFF ---
    var aiQueryText = mutableStateOf("")
    var aiQueryResult = mutableStateOf<String?>(null)
    var isAiQueryLoading = mutableStateOf(false)

    fun answerWithAi(query: String) {
        aiQueryText.value = query
        isAiQueryLoading.value = true
        aiQueryResult.value = null
        viewModelScope.launch {
            val response = GeminiService.translateOrExplainInTamil(query)
            aiQueryResult.value = response
            isAiQueryLoading.value = false
            repository.addXp(15) // Reward small XP for invoking AI tutoring helper!
        }
    }

    fun nextChallenge() {
        challengeIndex.value = (challengeIndex.value + 1) % speechChallenges.size
        currentChallenge.value = speechChallenges[challengeIndex.value]
        userAttempt.value = ""
        coachFeedback.value = null
    }

    fun getCoachAssessment() {
        if (userAttempt.value.trim().isEmpty()) return
        isCoachLoading.value = true
        coachFeedback.value = null
        viewModelScope.launch {
            val feedback = GeminiService.getCoachFeedback(userAttempt.value, currentChallenge.value)
            coachFeedback.value = feedback
            isCoachLoading.value = false
            // Reward XP for trying AI spoken Coach!
            repository.addXp(30)
        }
    }

    // --- ACHIEVEMENTS & QUEST CLAIMING ---
    val staticAchievements = listOf(
        AchievementItem("First Step", "முதலடி", "Complete your first Tamil lesson", 50, 0),
        AchievementItem("Vocabulary Match King", "சொல் பொருத்தம்", "Solve 5 vocabulary matching tasks", 75, 1),
        AchievementItem("Streak Beginner", "தொடர் ஆரம்பம்", "Acquire a streak of at least 2 days", 100, 2),
        AchievementItem("Fluent Speaker", "சரளப் பேச்சாளர்", "Consult Karka Coach for Tamil voice review", 150, 3)
    )

    fun claimReward(achievementIndex: Int, xpBonus: Int) {
        viewModelScope.launch {
            repository.claimAchievement(achievementIndex, xpBonus)
        }
    }
}

data class AchievementItem(
    val title: String,
    val tamilTitle: String,
    val description: String,
    val xpBonus: Int,
    val index: Int
)
