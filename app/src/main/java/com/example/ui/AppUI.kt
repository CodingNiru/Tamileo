package com.example.ui

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppContent(viewModel: AppViewModel) {
    val progressState by viewModel.userProgress.collectAsState()
    val favoritesState by viewModel.favorites.collectAsState()
    val botsState by viewModel.leaderboardBots.collectAsState()

    val currentTab = viewModel.currentTab.value

    Scaffold(
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home", fontSize = 11.sp) },
                    selected = currentTab == "home",
                    onClick = { viewModel.selectTab("home") },
                    modifier = Modifier.testTag("nav_home")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Info, contentDescription = "Lessons") },
                    label = { Text("Lessons", fontSize = 11.sp) },
                    selected = currentTab == "lessons",
                    onClick = { viewModel.selectTab("lessons") },
                    modifier = Modifier.testTag("nav_lessons")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Quizzes") },
                    label = { Text("Quizzes", fontSize = 11.sp) },
                    selected = currentTab == "quizzes",
                    onClick = { viewModel.selectTab("quizzes") },
                    modifier = Modifier.testTag("nav_quizzes")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.PlayArrow, contentDescription = "Games") },
                    label = { Text("Games", fontSize = 11.sp) },
                    selected = currentTab == "games",
                    onClick = { viewModel.selectTab("games") },
                    modifier = Modifier.testTag("nav_games")
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.AccountBox, contentDescription = "Coach") },
                    label = { Text("AI Coach", fontSize = 11.sp) },
                    selected = currentTab == "coach",
                    onClick = { viewModel.selectTab("coach") },
                    modifier = Modifier.testTag("nav_coach")
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.TopCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .widthIn(max = 600.dp)
                    .fillMaxWidth()
            ) {
                when (currentTab) {
                    "home" -> HomeScreen(viewModel, progressState, botsState)
                    "lessons" -> LessonsScreen(viewModel, progressState)
                    "quizzes" -> QuizzesScreen(viewModel, progressState)
                    "games" -> GamesScreen(viewModel, progressState)
                    "coach" -> CoachScreen(viewModel)
                    "favorites" -> FavoritesScreen(viewModel, favoritesState)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(viewModel: AppViewModel, progress: UserProgress?, bots: List<LeaderboardBot>) {
    val progressObj = progress ?: UserProgress()
    
    // XP Calculation
    val xpNeeded = 250
    val currentLevelXp = progressObj.totalXp % xpNeeded
    val xpProgress = currentLevelXp.toFloat() / xpNeeded.toFloat()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // App header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Greetings!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Learner Profile",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Saved fav words shortcut
                IconButton(
                    onClick = { viewModel.selectTab("favorites") },
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Saved Words",
                        tint = Color.Red
                    )
                }
            }
        }

        // Streak & LVL Stats Box
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
                ),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "🔥",
                                fontSize = 32.sp,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Column {
                                Text(
                                    "Streak",
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Text(
                                    "${progressObj.streak} Days",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                "XP Level",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                            Badge(
                                containerColor = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Text(
                                    "Lvl ${progressObj.currentLevel}",
                                    fontSize = 14.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "XP Progress (${progressObj.totalXp} XP)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "$currentLevelXp / $xpNeeded XP",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { xpProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
                    )
                }
            }
        }

        // Action Reminder Section
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.08f)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("🔔", fontSize = 24.sp, modifier = Modifier.padding(end = 8.dp))
                        Column {
                            Text(
                                "Daily Reminders",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Gentle prompts that guide practice flows.",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                    Switch(
                        checked = progressObj.dailyReminderEnabled,
                        onCheckedChange = { /* Simulated config toggle */ }
                    )
                }
            }
        }

        // 🌟 NEW: AI Tamil Tutor (Zero-Knowledge Guide/Helper)
        item {
            AITutorCard(viewModel)
        }

        // 🏆 NEW: Weekly League Standings Card / Panel (Duolingo Style competitive experience)
        item {
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🏆", fontSize = 24.sp, modifier = Modifier.padding(end = 8.dp))
                            Text(
                                "Weekly League Standings",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "Ruby League",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Combine user + bots dynamically
                    val mergedList = mutableListOf<Pair<String, Int>>()
                    mergedList.add(Pair("You (Learner)", progressObj.totalXp))
                    bots.forEach { bot ->
                        mergedList.add(Pair(bot.name, bot.xp))
                    }
                    mergedList.sortByDescending { it.second }

                    mergedList.forEachIndexed { rankIdx, player ->
                        val isUser = player.first.startsWith("You")
                        val rankSymbol = when (rankIdx) {
                            0 -> "🥇"
                            1 -> "🥈"
                            2 -> "🥉"
                            else -> "${rankIdx + 1}"
                        }
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isUser) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f) else Color.Transparent)
                                .padding(vertical = 8.dp, horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = rankSymbol,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.width(36.dp),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = player.first,
                                    fontSize = 14.sp,
                                    fontWeight = if (isUser) FontWeight.ExtraBold else FontWeight.Normal,
                                    color = if (isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Text(
                                text = "${player.second} XP",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }

        // Static Goals/Claims Panel
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Claim Milestones",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                viewModel.staticAchievements.forEach { ach ->
                    val isClaimed = (progressObj.claimsMask and (1 shl ach.index)) != 0
                    
                    // Evaluate if criteria is satisfied
                    val criteriaMet = when (ach.index) {
                        0 -> progressObj.completedLessons.isNotEmpty()
                        1 -> progressObj.matchedCount >= 5
                        2 -> progressObj.streak >= 2
                        3 -> progressObj.wordsLearnedCount > 0
                        else -> false
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isClaimed) {
                                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = ach.title,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isClaimed) ModifierLocalTextSecondary() else MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = ach.description,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                                Text(
                                    text = "+${ach.xpBonus} XP Reward",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }

                            Button(
                                onClick = { viewModel.claimReward(ach.index, ach.xpBonus) },
                                enabled = criteriaMet && !isClaimed,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.tertiary,
                                    disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                                )
                            ) {
                                Text(
                                    text = if (isClaimed) "Claimed" else if (criteriaMet) "Claim!" else "Locked",
                                    fontSize = 12.sp,
                                    color = if (isClaimed) Color.Gray else if (criteriaMet) Color.Black else Color.Gray,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonsScreen(viewModel: AppViewModel, progress: UserProgress?) {
    val progressObj = progress ?: UserProgress()
    val active = viewModel.activeLesson.value

    if (active != null) {
        // LESSON DETAIL SCREEN
        LessonDetailView(viewModel = viewModel, lesson = active)
    } else {
        // LIST OF LESSONS SCREEN
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "Grammar & Conversation",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Tamil Grammar Lessons",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            items(LessonAndQuizData.grammarLessons) { lesson ->
                val isCompleted = progressObj.completedLessons.split(",").contains(lesson.id.toString())

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.openLesson(lesson) },
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCompleted) {
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f)
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "LESSON ${lesson.id}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            if (isCompleted) {
                                Badge(containerColor = MaterialTheme.colorScheme.secondary) {
                                    Text(
                                        "Completed ✅",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            } else {
                                Badge(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)) {
                                    Text(
                                        "+${lesson.xpReward} XP",
                                        color = MaterialTheme.colorScheme.primary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = lesson.title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = lesson.tamilTitle,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = lesson.summary,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Start Lesson (படிக்கத் தொடங்கு)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = "Start",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

data class LessonPopActivity(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val successExplanation: String,
    val pronunciationOfCorrect: String = ""
)

fun getPopActivityForLesson(lessonId: Int): LessonPopActivity {
    return when (lessonId) {
        1 -> LessonPopActivity(
            prompt = "Quick Practice: How do you say 'Thank you' to show gratitude in Tamil?",
            options = listOf("வணக்கம்", "நன்றி", "மன்னிக்கவும்"),
            correctIndex = 1,
            successExplanation = "Correct! 'நன்றி' is used to express appreciation.",
            pronunciationOfCorrect = "நன்றி"
        )
        2 -> LessonPopActivity(
            prompt = "Quick Practice: How do you politely address a stranger or elder as 'You'?",
            options = listOf("நீ", "நீங்கள்", "நான்"),
            correctIndex = 1,
            successExplanation = "Perfect! Use 'நீங்கள்' with elders, teachers, or strangers.",
            pronunciationOfCorrect = "நீங்கள்"
        )
        3 -> LessonPopActivity(
            prompt = "Quick Practice: Which of these follows the correct Tamil 'Subject-Object-Verb' (SOV) structure?",
            options = listOf("நான் சாப்பிடுகிறேன் சாதம்", "நான் சாதம் சாப்பிடுகிறேன்", "சாப்பிடுகிறேன் சாதம் நான்"),
            correctIndex = 1,
            successExplanation = "Amazing! Subject (நான்) + Object (சாதம்) + Verb (சாப்பிடுகிறேன்) is the correct ordering.",
            pronunciationOfCorrect = "நான் சாதம் சாப்பிடுகிறேன்"
        )
        4 -> LessonPopActivity(
            prompt = "Quick Practice: Which marker suffix goes at the end of the verb when 'We' are doing an action?",
            options = listOf("-eane", "-oam", "-vum"),
            correctIndex = 1,
            successExplanation = "Spot on! Endings with '-oam' signify first-person plural, e.g., 'குடிக்கிறோம்'.",
            pronunciationOfCorrect = "குடிக்கிறோம்"
        )
        5 -> LessonPopActivity(
            prompt = "Quick Practice: What does the question pronoun 'எங்கே' (Engae) query?",
            options = listOf("What", "Why", "Where"),
            correctIndex = 2,
            successExplanation = "Splendid! 'எங்கே' translates to 'Where' in English.",
            pronunciationOfCorrect = "எங்கே"
        )
        else -> {
            val index = (lessonId - 6) % 16
            when (index) {
                0 -> LessonPopActivity(
                    prompt = "Quick Practice: What is the plural suffix marker for nouns in Tamil?",
                    options = listOf("-கள்", "-இல்லை", "-ஆம்"),
                    correctIndex = 0,
                    successExplanation = "Awesome! '-கள்' (gal) is appended to plurals, e.g., 'வீடுகள்' (houses).",
                    pronunciationOfCorrect = "வீடுகள்"
                )
                1 -> LessonPopActivity(
                    prompt = "Quick Practice: Which marker suffix denotes location 'in' or 'at' modern nouns?",
                    options = listOf("-க்கு", "-இல்", "-இன்"),
                    correctIndex = 1,
                    successExplanation = "Excellent! '-இல்' (il) is the locative case marker in Tamil, e.g., 'வீட்டில்'.",
                    pronunciationOfCorrect = "வீட்டில்"
                )
                2 -> LessonPopActivity(
                    prompt = "Quick Practice: How do you say 'to school' in grammatical Tamil?",
                    options = listOf("பள்ளிக்கு", "பள்ளியில்", "பள்ளியின்"),
                    correctIndex = 0,
                    successExplanation = "Correct! The dative suffix '-ku' (க்கு) specifies direction or destination.",
                    pronunciationOfCorrect = "பள்ளிக்கு"
                )
                3 -> LessonPopActivity(
                    prompt = "Quick Practice: Which modifier suffix denotes possession like 'of the mother'?",
                    options = listOf("அம்மாவின்", "அம்மாவுக்கு", "அம்மாவில்"),
                    correctIndex = 0,
                    successExplanation = "Spot on! '-in' (இன்) added to mother represents ownership.",
                    pronunciationOfCorrect = "அம்மாவின்"
                )
                4 -> LessonPopActivity(
                    prompt = "Quick Practice: What is the cardinal representation of 'Two (2)' in Tamil?",
                    options = listOf("ஒன்று", "இரண்டு", "மூன்று"),
                    correctIndex = 1,
                    successExplanation = "Perfect! 'இரண்டு' is the number 'two' in Tamil.",
                    pronunciationOfCorrect = "இரண்டு"
                )
                5 -> LessonPopActivity(
                    prompt = "Quick Practice: Choose the Tamil representation for the color 'Green'?",
                    options = listOf("சிவப்பு", "நீலம்", "பச்சை"),
                    correctIndex = 2,
                    successExplanation = "Yes! 'பச்சை' represents green, while 'சிவப்பு' is red and 'நீலம்' is blue.",
                    pronunciationOfCorrect = "பச்சை"
                )
                6 -> LessonPopActivity(
                    prompt = "Quick Practice: How do you refer to a younger brother in Tamil?",
                    options = listOf("அண்ணன்", "தம்பி", "அக்கா"),
                    correctIndex = 1,
                    successExplanation = "Perfect! 'தம்பி' is younger brother.",
                    pronunciationOfCorrect = "தம்பி"
                )
                7 -> LessonPopActivity(
                    prompt = "Quick Practice: Which of these represents 'Monday' in Tamil?",
                    options = listOf("திங்கள்", "செவ்வாய்", "புதன்"),
                    correctIndex = 0,
                    successExplanation = "Great! 'திங்கள்' is Monday.",
                    pronunciationOfCorrect = "திங்கள்"
                )
                8 -> LessonPopActivity(
                    prompt = "Quick Practice: What is the word for 'Morning' in Tamil?",
                    options = listOf("காலை", "மாலை", "இரவு"),
                    correctIndex = 0,
                    successExplanation = "Great! 'காலை' is morning, and 'மாலை' is evening.",
                    pronunciationOfCorrect = "காலை"
                )
                9 -> LessonPopActivity(
                    prompt = "Quick Practice: How do you declare 'I like fruits'?",
                    options = listOf("எனக்கு பழங்கள் பிடிக்கும்", "நான் பழங்கள் பிடிக்கும்", "பழங்கள் நான் பிடிக்கும்"),
                    correctIndex = 0,
                    successExplanation = "Exactly! We use dative 'எனக்கு' with 'பிடிக்கும்'.",
                    pronunciationOfCorrect = "எனக்கு பழங்கள் பிடிக்கும்"
                )
                10 -> LessonPopActivity(
                    prompt = "Quick Practice: How do you order 'I want water'?",
                    options = listOf("எனக்கு தண்ணீர் வேண்டும்", "நான் தண்ணீர் வேண்டும்", "தண்ணீர் வேண்டும் நான்"),
                    correctIndex = 0,
                    successExplanation = "Spot on! 'எனக்கு தண்ணீர் வேண்டும்' uses dative with 'வேண்டும்' for request.",
                    pronunciationOfCorrect = "எனக்கு தண்ணீர் வேண்டும்"
                )
                11 -> LessonPopActivity(
                    prompt = "Quick Practice: What present-conjugation verb means 'I am going'?",
                    options = listOf("வருகிறேன்", "போகிறேன்", "செய்கிறேன்"),
                    correctIndex = 1,
                    successExplanation = "'போகிறேன்' corresponds to 'I am going'.",
                    pronunciationOfCorrect = "போகிறேன்"
                )
                12 -> LessonPopActivity(
                    prompt = "Quick Practice: What present-conjugation verb translates to 'I am coming'?",
                    options = listOf("வருகிறேன்", "போகிறேன்", "சாப்பிடுகிறேன்"),
                    correctIndex = 0,
                    successExplanation = "'வருகிறேன்' represents 'I am coming'.",
                    pronunciationOfCorrect = "வருகிறேன்"
                )
                13 -> LessonPopActivity(
                    prompt = "Quick Practice: What present verb represents 'I am doing'?",
                    options = listOf("செய்கிறேன்", "தூங்குகிறேன்", "படிக்கிறேன்"),
                    correctIndex = 0,
                    successExplanation = "Correct! 'செய்கிறேன்' means 'doing'.",
                    pronunciationOfCorrect = "செய்கிறேன்"
                )
                14 -> LessonPopActivity(
                    prompt = "Quick Practice: Identify the continuous marker present in 'படித்துக் கொண்டிருக்கிறேன்'?",
                    options = listOf("-கொண்டிரு", "-இல்லை", "-ஆம்"),
                    correctIndex = 0,
                    successExplanation = "Spot on! '-kondiru' is the present continuous helper marker.",
                    pronunciationOfCorrect = "படித்துக் கொண்டிருக்கிறேன்"
                )
                else -> LessonPopActivity(
                    prompt = "Quick Practice: Translate 'I did not eat' safely?",
                    options = listOf("நான் சாப்பிடவில்லை", "நான் சாப்பிடுகிறேன்", "சாப்பிடவில்லை நான்"),
                    correctIndex = 0,
                    successExplanation = "Perfect! 'இல்லை' is shortened to '-illai' (-வில்லை) when appended to infinitives.",
                    pronunciationOfCorrect = "நான் சாப்பிடவில்லை"
                )
            }
        }
    }
}

@Composable
fun LessonDetailView(viewModel: AppViewModel, lesson: GrammarLesson) {
    val popActivity = getPopActivityForLesson(lesson.id)
    var selectedOpt by remember(lesson.id) { mutableStateOf(-1) }
    var isChecked by remember(lesson.id) { mutableStateOf(false) }
    var isCorrect by remember(lesson.id) { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Back toolbar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.closeLesson() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Go back")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Grammar Lesson ${lesson.id}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Topic Titles
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
                    .padding(16.dp)
            ) {
                Text(
                    text = lesson.title,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = lesson.tamilTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        // Explanations English/Tamil
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Lesson Explanation",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = lesson.contentEnglish,
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "பாட விளக்கம்",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = lesson.contentTamil,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                    )
                }
            }
        }

        // Pronunciation guides / Examples title
        item {
            Text(
                text = "Key Examples",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Render examples with TTS speak features
        items(lesson.examples) { ex ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = ex.tamil,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (ex.pronunciationTip.isNotEmpty()) {
                            Text(
                                text = "Speak: ${ex.pronunciationTip}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Text(
                            text = ex.english,
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }

                    IconButton(
                        onClick = { viewModel.speak(ex.tamil) },
                        modifier = Modifier
                            .clip(RoundedCornerShape(30.dp))
                            .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f))
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications, // act like speaker
                            contentDescription = "Speak pronunciation description",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }

        // Interactive Mini Activity Pop-Game
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                border = BorderStroke(
                    width = 2.dp,
                    color = if (isChecked && isCorrect) Color(0xFF4CAF50).copy(alpha = 0.6f)
                            else if (isChecked) MaterialTheme.colorScheme.error.copy(alpha = 0.6f)
                            else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                ),
                colors = CardDefaults.cardColors(
                    containerColor = if (isChecked && isCorrect) Color(0xFFE8F5E9)
                                    else if (isChecked) Color(0xFFFFEBEE)
                                    else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(if (isChecked && isCorrect) "🎉" else "⚡", fontSize = 24.sp)
                        Column {
                            Text(
                                text = "Lesson Practice Activity",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary,
                                style = MaterialTheme.typography.labelSmall
                            )
                            Text(
                                text = "Check Your Understanding!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = popActivity.prompt,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    popActivity.options.forEachIndexed { idx, option ->
                        val isChosen = selectedOpt == idx
                        val isThisCorrect = idx == popActivity.correctIndex
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isChecked && isThisCorrect) Color(0xFFC8E6C9)
                                    else if (isChecked && isChosen && !isCorrect) Color(0xFFFFCDD2)
                                    else if (isChosen) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                                    else MaterialTheme.colorScheme.surface
                                )
                                .border(
                                    width = 1.5.dp,
                                    color = if (isChecked && isThisCorrect) Color(0xFF4CAF50)
                                            else if (isChecked && isChosen && !isCorrect) MaterialTheme.colorScheme.error
                                            else if (isChosen) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.15f),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable(enabled = !isChecked) {
                                    selectedOpt = idx
                                }
                                .padding(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = option,
                                    fontSize = 14.sp,
                                    fontWeight = if (isChosen) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isChecked && isThisCorrect) Color(0xFF1B5E20)
                                            else if (isChecked && isChosen && !isCorrect) Color(0xFFB71C1C)
                                            else MaterialTheme.colorScheme.onSurface
                                )
                                if (isChecked && isThisCorrect) {
                                    Text("✓", color = Color(0xFF2E7D32), fontWeight = FontWeight.Black)
                                } else if (isChecked && isChosen && !isCorrect) {
                                    Text("✗", color = Color(0xFFC62828), fontWeight = FontWeight.Black)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (!isChecked) {
                        Button(
                            onClick = {
                                if (selectedOpt >= 0) {
                                    isChecked = true
                                    isCorrect = selectedOpt == popActivity.correctIndex
                                    if (isCorrect) {
                                        viewModel.speak(popActivity.pronunciationOfCorrect)
                                    } else {
                                        viewModel.speak("Incorrect")
                                    }
                                }
                            },
                            enabled = selectedOpt >= 0,
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("Check Value", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = if (isCorrect) "Fantastic! (அருமை)" else "Not quite correct! (மறுபடி முயற்சி செய்)",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (isCorrect) Color(0xFF2E7D32) else Color(0xFFC62828)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = popActivity.successExplanation,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                lineHeight = 18.sp
                            )
                            if (!isCorrect) {
                                Spacer(modifier = Modifier.height(10.dp))
                                OutlinedButton(
                                    onClick = {
                                        isChecked = false
                                        selectedOpt = -1
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Try Again")
                                }
                            }
                        }
                    }
                }
            }
        }

        // Big finish button
        item {
            Button(
                onClick = { viewModel.closeLesson() },
                enabled = isChecked && isCorrect,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(vertical = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isChecked && isCorrect) MaterialTheme.colorScheme.primary
                                     else MaterialTheme.colorScheme.surfaceVariant
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isChecked && isCorrect) "Finish Lesson (+${lesson.xpReward} XP)" else "Complete Practice above to finish",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isChecked && isCorrect) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                )
            }
        }
    }
}

@Composable
fun QuizzesScreen(viewModel: AppViewModel, progress: UserProgress?) {
    val progressObj = progress ?: UserProgress()
    val active = viewModel.activeQuiz.value

    if (active != null) {
        QuizTakingView(viewModel = viewModel, quiz = active)
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "மதிப்பீடு & வினாடிவினா",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Vocabulary & Grammar Quizzes",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            items(LessonAndQuizData.quizzes) { quiz ->
                val isCompleted = progressObj.completedQuizzes.split(",").contains(quiz.id)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.startQuiz(quiz) },
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCompleted) {
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f)
                        } else {
                            MaterialTheme.colorScheme.surface
                        }
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "POPULAR TEST",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            if (isCompleted) {
                                Badge(containerColor = MaterialTheme.colorScheme.secondary) {
                                    Text(
                                        "Completed ✅",
                                        color = Color.White,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            } else {
                                Badge(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)) {
                                    Text(
                                        "+${quiz.xpReward} XP",
                                        color = MaterialTheme.colorScheme.primary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = quiz.title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = quiz.tamilTitle,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = quiz.description,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Take Quiz (தேர்வு எழுது)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Default.ArrowForward,
                                contentDescription = "Go",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuizTakingView(viewModel: AppViewModel, quiz: Quiz) {
    val currentIndex = viewModel.currentQuestionIndex.value
    val totalQuestions = quiz.questions.size
    val currentQuestion = quiz.questions[currentIndex]
    
    val selectedIndex = viewModel.selectedOptionIndex.value
    val isSubmitted = viewModel.isAnswerSubmitted.value
    val quizCompletedStatus = viewModel.quizCompleted.value

    if (quizCompletedStatus) {
        val score = viewModel.quizScore.value
        val isFailed = score == 0
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(if (isFailed) "❌" else "🏆", fontSize = 72.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (isFailed) "Quiz Failed! (முயற்சி செய்க)" else "Quiz Finished!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Black,
                    color = if (isFailed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = quiz.title,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (isFailed) {
                    Text(
                        text = "Keep practicing! You got 0 questions correct. To complete the quiz and earn XP, please answer at least 1 question correctly!",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Your Score (மதிப்பெண்)",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = "$score / $totalQuestions",
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isFailed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (isFailed) {
                    Text(
                        text = "You Earned +0 XP",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )
                } else {
                    val rewardXp = if (score == totalQuestions) quiz.xpReward + 50 else quiz.xpReward
                    Text(
                        text = "You Earned +$rewardXp XP!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (isFailed) {
                    Button(
                        onClick = { viewModel.startQuiz(quiz) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Text(
                            "Try Again (மீண்டும் முயற்சி செய்)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                } else {
                    Button(
                        onClick = { viewModel.closeQuiz() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "Collect Rewards & Close",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    } else {
        // ACTIVE PLAY SCREEN
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header stats
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of $totalQuestions",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    IconButton(onClick = { viewModel.closeQuiz() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close quiz")
                    }
                }

                val progressFrac = (currentIndex.toFloat() / totalQuestions.toFloat())
                LinearProgressIndicator(
                    progress = { progressFrac },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Questions Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = currentQuestion.questionEnglish,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentQuestion.questionTamil,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 22.sp
                        )
                    }
                }
            }

            // Options list
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                currentQuestion.options.forEachIndexed { optIndex, optionString ->
                    val isSelected = selectedIndex == optIndex
                    val isCorrect = currentQuestion.correctIndex == optIndex
                    
                    val cardBgColor = when {
                        isSubmitted && isCorrect -> Color(0xFFE6F4EA) // Correct green
                        isSubmitted && isSelected && !isCorrect -> Color(0xFFFCE8E6) // Mistake red
                        isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                        else -> MaterialTheme.colorScheme.surface
                    }

                    val borderTint = when {
                        isSubmitted && isCorrect -> Color(0xFF137333)
                        isSubmitted && isSelected && !isCorrect -> Color(0xFFC5221F)
                        isSelected -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = !isSubmitted) { viewModel.selectOption(optIndex) },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = cardBgColor),
                        border = CardBorderCustom(borderTint)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = optionString,
                                fontSize = 16.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = if (isSubmitted && isCorrect) Color(0xFF137333) else MaterialTheme.colorScheme.onSurface
                            )

                            if (isSubmitted && isCorrect) {
                                Icon(Icons.Default.Check, contentDescription = "Valid", tint = Color(0xFF137333))
                            } else if (isSubmitted && isSelected && !isCorrect) {
                                Icon(Icons.Default.Close, contentDescription = "Invalid", tint = Color(0xFFC5221F))
                            }
                        }
                    }
                }

                // Brief Explanation Card
                if (isSubmitted) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f))
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                "விளக்கம் (Explanation):",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = currentQuestion.explanation,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
            }

            // Bottom Buttons
            Column(modifier = Modifier.fillMaxWidth()) {
                if (!isSubmitted) {
                    Button(
                        onClick = { viewModel.submitAnswer() },
                        enabled = selectedIndex != -1,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Submit Answer (விடை சமர்ப்பி)", fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = { viewModel.nextQuestion() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = if (currentIndex + 1 < totalQuestions) "Next Question" else "Reveal Score",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GamesScreen(viewModel: AppViewModel, progress: UserProgress?) {
    val progressObj = progress ?: UserProgress()
    
    val matchActive = viewModel.matchGameActive.value
    val scrambleActive = viewModel.scrambleActive.value

    if (matchActive) {
        WordMatchGameView(viewModel = viewModel)
    } else if (scrambleActive) {
        SentenceScrambleGameView(viewModel = viewModel)
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "விளையாட்டு வழியில் ஆங்கிலம்",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Interactive Learning Games",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Game 1 Matcher
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            Badge(containerColor = MaterialTheme.colorScheme.tertiary) {
                                Text(
                                    "VOCAB MATCH",
                                    fontSize = 11.sp,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                            Text(
                                "Matches Completed: ${progressObj.matchedCount}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            "English-Tamil Word Matcher",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            "A fast-paced vocabulary game where you match English words with their correct Tamil meaning. Excellent for recall and retention!",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { viewModel.startMatchGame() },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Play Word Matcher (விளையாடு)", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // Game 2 Sentence Scrambler
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Badge(containerColor = MaterialTheme.colorScheme.primary) {
                            Text(
                                "SENTENCE BUILDER",
                                fontSize = 11.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            "Word Scrambler (வாக்கியம் அமைப்பாளர்)",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            "Build proper Subject-Verb-Object English sentences from scrambled word blocks based on Tamil translation prompts. Fun and educational!",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { viewModel.startScrambleGame() },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Play Sentence Builder (சொல் விளையாட்டு)", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WordMatchGameView(viewModel: AppViewModel) {
    val finished = viewModel.matchGameFinished.value
    
    if (finished) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("🎉", fontSize = 72.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Awesome Match Results!", fontSize = 22.sp, fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.height(8.dp))
                Text("You matched all vocabulary words correctly!", fontSize = 14.sp, color = Color.Gray)
                Spacer(modifier = Modifier.height(16.dp))
                Text("+40 XP Reward Earned", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { viewModel.matchGameActive.value = false },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Close Game", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Word Matcher", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    IconButton(onClick = { viewModel.matchGameActive.value = false }) {
                        Icon(Icons.Default.Close, contentDescription = "Exit Match Game")
                    }
                }
                
                Text(
                    text = "Match each Tamil word with its correct English meaning below:",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth()) {
                    // English Column
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("ENGLISH MEANING", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                        
                        viewModel.scrambledEnglish.forEach { word ->
                            val isMatched = viewModel.matchedWords.contains(word)
                            val isSelected = viewModel.selectedEnglish.value == word

                            val cardColor = when {
                                isMatched -> Color(0xFFE6F4EA)
                                isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                                else -> MaterialTheme.colorScheme.surface
                            }

                            val borderBorder = if (isSelected) {
                                CardBorderCustom(MaterialTheme.colorScheme.primary)
                            } else null

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !isMatched) { viewModel.clickEnglishWord(word) },
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = cardColor),
                                border = borderBorder
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = word,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isMatched) Color(0xFF137333) else MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }

                    // Tamil Column
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("TAMIL WORDS", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)

                        viewModel.scrambledTamil.forEach { word ->
                            val pairedEng = LessonAndQuizData.vocabWords.find { it.tamil == word }?.english ?: ""
                            val isMatched = viewModel.matchedWords.contains(pairedEng)
                            val isSelected = viewModel.selectedTamil.value == word

                            val cardColor = when {
                                isMatched -> Color(0xFFE6F4EA)
                                isSelected -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)
                                else -> MaterialTheme.colorScheme.surface
                            }

                            val borderBorder = if (isSelected) {
                                CardBorderCustom(MaterialTheme.colorScheme.secondary)
                            } else null

                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !isMatched) { viewModel.clickTamilWord(word) },
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(containerColor = cardColor),
                                border = borderBorder
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = word,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isMatched) Color(0xFF137333) else MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Text(
                "Click a Tamil word block, then tap its equivalent English translation to pair them up!",
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun SentenceScrambleGameView(viewModel: AppViewModel) {
    val finished = viewModel.scrambleFinished.value
    val success = viewModel.scrambleSuccess.value

    if (finished) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = if (success) "⭐️" else "❌", fontSize = 72.sp)
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = if (success) "Correct sentence structure!" else "Incorrect arrangement",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black
                )
                
                Spacer(modifier = Modifier.height(16.dp))

                Text("Prompt (இந்த வாக்கியத்தை அமைக்கவும்):", fontSize = 12.sp, color = Color.Gray)
                Text(viewModel.scrambleTamilPrompt.value, fontSize = 16.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)

                Spacer(modifier = Modifier.height(16.dp))

                Text("Correct Sentence (சரியான வாக்கியம்):", fontSize = 12.sp, color = Color.Gray)
                Text(viewModel.scrambleTarget.value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center)

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { viewModel.scrambleActive.value = false },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Close Solver Widget", fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Sentence Builder", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    IconButton(onClick = { viewModel.scrambleActive.value = false }) {
                        Icon(Icons.Default.Close, contentDescription = "Exit builder")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "Given Translation Prompt:",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
                Text(
                    text = viewModel.scrambleTamilPrompt.value,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.secondary,
                    lineHeight = 24.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                // User Answers Slot
                Text(
                    "Your Constructed Sentence (SVO order):",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (viewModel.scrambleUserAnswers.isEmpty()) {
                            Text(
                                "Tap word blocks below to construct...",
                                color = Color.Gray,
                                fontSize = 13.sp,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )
                        } else {
                            viewModel.scrambleUserAnswers.forEach { word ->
                                Button(
                                    onClick = { viewModel.resetScrambleWord(word) },
                                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(word, fontSize = 14.sp)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Words Choice Bank
                Text(
                    "Scrambled Bank (SVO, Place blocks cleanly!):",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    viewModel.scrambleWords.forEach { word ->
                        Card(
                            modifier = Modifier
                                .clickable { viewModel.selectScrambleWord(word) }
                                .padding(2.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f)),
                            border = CardBorderCustom(MaterialTheme.colorScheme.tertiary)
                        ) {
                            Text(
                                text = word,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }

            Text(
                "Subject-Object-Verb (SOV) rule: In Tamil sentences, the Verb (action word) usually sits at the very end of the sentence!",
                fontSize = 11.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun CoachScreen(viewModel: AppViewModel) {
    val challenge = viewModel.currentChallenge.value
    val responseFeedback = viewModel.coachFeedback.value
    val isLoading = viewModel.isCoachLoading.value

    var textInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column {
                Text(
                    text = "AI ஆங்கில பேச்சுப் பயிற்சி",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "AI Pronunciation Coach",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // Challenge card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Target Phrase (இந்த ஆங்கில வாக்கியத்தைப் படிக்கவும்):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = challenge,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { viewModel.speak(challenge) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Icon(Icons.Default.Notifications, contentDescription = "Play text audio")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Hear Pronunciation Guide")
                        }

                        IconButton(
                            onClick = { viewModel.nextChallenge() }
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = "Refresh challenge list")
                        }
                    }
                }
            }
        }

        // Typing / Dictating Input Box
        item {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Speak Practice (அங்கீகரிக்கப்பட்ட பேச்சுத் தட்டச்சு):",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Speak the phrase aloud, or type in your speech transcription below to seek Karka Coach critique!",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    OutlinedTextField(
                        value = textInput,
                        onValueChange = {
                            textInput = it
                            viewModel.userAttempt.value = it
                        },
                        label = { Text("Type attempt translation / Transcription") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Helpful mock transcript buttons
                    Text(
                        "Quick Presets (or test our presets below):",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .clickable {
                                    textInput = challenge
                                    viewModel.userAttempt.value = challenge
                                }
                                .weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Text(
                                "Perfect Pitch",
                                fontSize = 11.sp,
                                modifier = Modifier.padding(8.dp),
                                textAlign = TextAlign.Center
                            )
                        }

                        Card(
                            modifier = Modifier
                                .clickable {
                                    val broken = if (challenge.length > 20) challenge.take(18) + "... (try)" else challenge + " (imperfect)"
                                    textInput = broken
                                    viewModel.userAttempt.value = broken
                                }
                                .weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Text(
                                "Common Typos",
                                fontSize = 11.sp,
                                modifier = Modifier.padding(8.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.getCoachAssessment() },
                        enabled = textInput.isNotEmpty() && !isLoading,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                        } else {
                            Text("Seek AI Consultation", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Coach outputs
        if (responseFeedback != null) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.05f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🎓", fontSize = 28.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Karka Coach Review",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = responseFeedback,
                            fontSize = 14.sp,
                            lineHeight = 22.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(viewModel: AppViewModel, favorites: List<FavoriteWord>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Toolbar
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { viewModel.selectTab("home") }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Go back home")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Saved Vocabulary",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (favorites.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 64.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("❤️", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Your library is empty!",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    Text(
                        text = "Toggle the favorite stars across lessons or games to enrich this list.",
                        fontSize = 12.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 8.dp)
                    )
                }
            }
        } else {
            items(favorites) { word ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = word.tamil,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "[${word.phonetic}]",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Text(
                                text = "English: ${word.english}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Tamil Example: ${word.sentenceTam}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Translation: ${word.sentenceEng}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }

                        IconButton(
                            onClick = { viewModel.speak(word.tamil) },
                            modifier = Modifier
                                .clip(RoundedCornerShape(30.dp))
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = "Play saved phonetic feedback audio",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}

// Custom border modifiers to match standard clean design metrics without cluttering
@Composable
fun CardBorderCustom(color: Color) = BorderStroke(1.dp, color)

@Composable
fun ModifierLocalTextSecondary(): Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)

@Composable
fun AITutorCard(viewModel: AppViewModel) {
    val queryText = viewModel.aiQueryText.value
    val queryResult = viewModel.aiQueryResult.value
    val isLoading = viewModel.isAiQueryLoading.value

    var customQuery by remember { mutableStateOf("") }

    val quickTopics = listOf(
        "How do I sound out 'Vanakkam'?",
        "Tips to say the letter 'ழ' (zh)",
        "Tamil vs English sentence order",
        "Top 3 polite travel statements"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.12f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("✨", fontSize = 24.sp)
                Column {
                    Text(
                        text = "AI Tamil Assistant",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Perfect for absolute beginners. Ask or click a topic below:",
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Tap a starter topic:",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickTopics.take(2).forEach { topic ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .clickable(enabled = !isLoading) {
                                customQuery = topic
                                viewModel.answerWithAi(topic)
                            }
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = topic,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickTopics.drop(2).forEach { topic ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .clickable(enabled = !isLoading) {
                                customQuery = topic
                                viewModel.answerWithAi(topic)
                            }
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = topic,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            maxLines = 1,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = customQuery,
                onValueChange = { customQuery = it },
                placeholder = { Text("Ask anything... e.g. how to say 'water'?", fontSize = 12.sp) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                ),
                singleLine = true,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (customQuery.trim().isNotEmpty()) {
                                viewModel.answerWithAi(customQuery)
                            }
                        },
                        enabled = !isLoading && customQuery.trim().isNotEmpty()
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                        } else {
                            Icon(
                                imageVector = Icons.Default.Send,
                                contentDescription = "Query AI",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            )

            if (isLoading) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "Querying Karka Assistant...",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            } else if (queryResult != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Query: \"${queryText}\"",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            IconButton(
                                onClick = { viewModel.speak(queryResult) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Speak explanation details",
                                    modifier = Modifier.size(16.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = queryResult,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}
