package com.lingvo.speak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF080D20)
private val Panel = Color(0xFF151E3A)
private val Blue = Color(0xFF2587FF)
private val Muted = Color(0xFF9AA8C7)
private val levels = listOf("Easy English", "Regular English", "Different English", "Smart English", "Advanced English")
private val descriptions = listOf("Simple everyday sentences", "Daily conversation", "Natural and varied expressions", "Confident communication", "Deep and professional English")
private val colors = listOf(Color(0xFF19B86A), Blue, Color(0xFF9B65E8), Color(0xFFFFA62B), Color(0xFFEF4961))

data class Sentence(val en: String, val bn: String, val category: String, val a: String = "", val b: String = "", val meaningA: String = "", val meaningB: String = "")

private val lessons = listOf(
    listOf(
        Sentence("How are you?", "তুমি কেমন আছো?", "Greetings", "A: How are you?", "B: I'm fine. What about you?", "A: তুমি কেমন আছো?", "B: আমি ভালো আছি। তুমি কেমন?"),
        Sentence("What's your name?", "তোমার নাম কী?", "Greetings", "A: What's your name?", "B: My name is Rafi.", "A: তোমার নাম কী?", "B: আমার নাম রাফি।"),
        Sentence("I'm fine.", "আমি ভালো আছি।", "Greetings"),
        Sentence("Thank you.", "ধন্যবাদ।", "Polite"),
        Sentence("You're welcome.", "স্বাগতম / সমস্যা নেই।", "Polite"),
        Sentence("See you later.", "পরে দেখা হবে।", "Greetings"),
        Sentence("Where are you?", "তুমি কোথায়?", "Daily"),
        Sentence("I'm at home.", "আমি বাসায় আছি।", "Daily"),
        Sentence("Please wait.", "দয়া করে অপেক্ষা করো।", "Polite"),
        Sentence("I don't know.", "আমি জানি না।", "Daily")
    ),
    listOf(
        Sentence("What are you doing?", "তুমি কী করছো?", "Daily", "A: What are you doing?", "B: I'm studying right now.", "A: তুমি কী করছো?", "B: আমি এখন পড়াশোনা করছি।"),
        Sentence("Where are you going?", "তুমি কোথায় যাচ্ছো?", "Daily"),
        Sentence("I'll be there soon.", "আমি শিগগিরই সেখানে পৌঁছাব।", "Daily"),
        Sentence("Can you help me?", "তুমি কি আমাকে সাহায্য করতে পারবে?", "Requests"),
        Sentence("I have no idea.", "আমার কোনো ধারণা নেই।", "Daily"),
        Sentence("What's the matter?", "কী সমস্যা হয়েছে?", "Feelings"),
        Sentence("I'm getting ready.", "আমি প্রস্তুত হচ্ছি।", "Daily"),
        Sentence("Let me know.", "আমাকে জানিও।", "Requests"),
        Sentence("That sounds good.", "শুনে ভালো মনে হচ্ছে।", "Replies"),
        Sentence("I'm on my way.", "আমি রাস্তায় আছি / আসছি।", "Daily")
    ),
    listOf(
        Sentence("What have you been up to?", "এতদিন কী নিয়ে ব্যস্ত ছিলে?", "Friends", "A: What have you been up to?", "B: Nothing much, just keeping busy.", "A: এতদিন কী নিয়ে ব্যস্ত ছিলে?", "B: তেমন কিছু না, কাজ নিয়ে ব্যস্ত ছিলাম।"),
        Sentence("I wasn't expecting that.", "আমি এটা আশা করিনি।", "Replies"),
        Sentence("That's quite interesting.", "ব্যাপারটা বেশ আকর্ষণীয়।", "Replies"),
        Sentence("It's worth a try.", "একবার চেষ্টা করে দেখা যায়।", "Advice"),
        Sentence("I see what you mean.", "তুমি কী বোঝাতে চাচ্ছো বুঝতে পারছি।", "Replies"),
        Sentence("Let's figure it out.", "চলো ব্যাপারটা বুঝে বের করি।", "Daily"),
        Sentence("I'm not sure about that.", "আমি এ ব্যাপারে নিশ্চিত নই।", "Replies"),
        Sentence("That makes sense.", "কথাটা যুক্তিসংগত।", "Replies"),
        Sentence("I almost forgot.", "আমি প্রায় ভুলেই গিয়েছিলাম।", "Daily"),
        Sentence("Keep me updated.", "আমাকে খবর জানাতে থাকো।", "Requests")
    ),
    listOf(
        Sentence("I see your point.", "তোমার বক্তব্য বুঝতে পারছি।", "Discussion", "A: I think we should try again.", "B: I see your point, but let's plan first.", "A: আমার মনে হয় আমাদের আবার চেষ্টা করা উচিত।", "B: তোমার কথা বুঝছি, তবে আগে পরিকল্পনা করি।"),
        Sentence("That's not necessarily true.", "সেটা সবসময় সত্যি নয়।", "Discussion"),
        Sentence("Let's get one thing straight.", "একটা বিষয় পরিষ্কার করে নেওয়া যাক।", "Discussion"),
        Sentence("I have mixed feelings about it.", "বিষয়টি নিয়ে আমার মিশ্র অনুভূতি হচ্ছে।", "Feelings"),
        Sentence("I wouldn't be so sure.", "আমি এতটা নিশ্চিত হতাম না।", "Discussion"),
        Sentence("I appreciate your honesty.", "তোমার সততার প্রশংসা করি।", "Replies"),
        Sentence("Let's not jump to conclusions.", "তাড়াহুড়ো করে সিদ্ধান্তে পৌঁছাই না।", "Discussion"),
        Sentence("I understand your concern.", "তোমার উদ্বেগটা বুঝতে পারছি।", "Replies"),
        Sentence("That's a fair point.", "এটা যুক্তিসংগত কথা।", "Discussion"),
        Sentence("I'd rather keep it private.", "আমি বরং বিষয়টি ব্যক্তিগত রাখতে চাই।", "Personal")
    ),
    listOf(
        Sentence("There's more to it than meets the eye.", "বিষয়টা বাইরে থেকে যতটা দেখা যায়, তার চেয়েও গভীর।", "Deep"),
        Sentence("I wouldn't jump to conclusions.", "আমি তাড়াহুড়ো করে সিদ্ধান্তে পৌঁছাতাম না।", "Deep"),
        Sentence("It all comes down to perspective.", "সবকিছু শেষ পর্যন্ত দৃষ্টিভঙ্গির ওপর নির্ভর করে।", "Deep"),
        Sentence("That's easier said than done.", "বলা যত সহজ, করা তত সহজ নয়।", "Deep"),
        Sentence("I couldn't agree with you more.", "আমি তোমার সঙ্গে পুরোপুরি একমত।", "Discussion"),
        Sentence("Let's take it one step at a time.", "একবারে একটি ধাপ করে এগোই।", "Advice"),
        Sentence("Not everything deserves a reaction.", "সবকিছুর প্রতিক্রিয়া দেখানোর প্রয়োজন নেই।", "Deep"),
        Sentence("I stand by what I said.", "আমি আমার কথার ওপর অটল আছি।", "Confidence"),
        Sentence("It's a matter of personal preference.", "এটা ব্যক্তিগত পছন্দের ব্যাপার।", "Discussion"),
        Sentence("Time will eventually reveal the truth.", "সময় একসময় সত্য প্রকাশ করবে।", "Deep")
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LingvoApp() }
    }
}

@Composable
fun LingvoApp() {
    var tab by remember { mutableStateOf("Home") }
    var selectedLevel by remember { mutableIntStateOf(0) }
    var selectedSentence by remember { mutableStateOf<Sentence?>(null) }
    var saved by remember { mutableStateOf(setOf<String>()) }
    var completed by remember { mutableStateOf(setOf<String>()) }
    var quizIndex by remember { mutableIntStateOf(0) }
    var quizChoice by remember { mutableIntStateOf(-1) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Navy, surface = Panel)) {
        Surface(Modifier.fillMaxSize(), color = Navy) {
            if (selectedSentence != null) {
                SentenceDetail(selectedSentence!!, saved.contains(selectedSentence!!.en),
                    { s -> saved = if (s) saved + selectedSentence!!.en else saved - selectedSentence!!.en },
                    { completed = completed + selectedSentence!!.en; selectedSentence = null })
            } else {
                Scaffold(containerColor = Navy, bottomBar = {
                    NavigationBar(containerColor = Panel) {
                        listOf("Home", "Saved", "Progress", "Quiz").forEach { item ->
                            NavigationBarItem(selected = tab == item, onClick = { tab = item },
                                icon = { Icon(when(item) { "Home" -> Icons.Default.Home; "Saved" -> Icons.Default.Bookmark; "Progress" -> Icons.Default.BarChart; else -> Icons.Default.EmojiEvents }, null) },
                                label = { Text(item) }, colors = NavigationBarItemDefaults.colors(selectedIconColor = Blue, indicatorColor = Blue.copy(alpha=.15f), selectedTextColor = Color.White, unselectedTextColor = Muted))
                        }
                    }
                }) { pad ->
                    Column(Modifier.fillMaxSize().padding(pad)) {
                        when(tab) {
                            "Home" -> HomeScreen(completed.size, selectedLevel) { selectedLevel = it; tab = "Lessons" }
                            "Lessons" -> LessonScreen(selectedLevel, completed, saved, onOpen = { selectedSentence = it }, onBack = { tab = "Home" }, onConversation = { tab = "Conversation" })
                            "Conversation" -> ConversationScreen(selectedLevel, onBack = { tab = "Lessons" })
                            "Saved" -> SavedScreen(saved, onOpen = { s -> selectedSentence = lessons.flatten().find { it.en == s } })
                            "Progress" -> ProgressScreen(completed.size)
                            "Quiz" -> QuizScreen(quizIndex, quizChoice, { quizChoice = it }, { quizIndex++; quizChoice = -1 })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String? = null, back: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        if (back != null) { IconButton(onClick = back) { Icon(Icons.Default.ArrowBack, null, tint = Color.White) } }
        Column(Modifier.weight(1f)) {
            Text(title, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Color.White)
            if (subtitle != null) Text(subtitle, color = Muted, fontSize = 13.sp)
        }
        Text("L", color = Blue, fontSize = 26.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
fun HomeScreen(done: Int, ignored: Int, onLevel: (Int) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(bottom = 20.dp)) {
        item {
            Header("Hello, Learner! 👋", "Learn English step by step")
            Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.padding(18.dp)) {
                    Text("YOUR PROGRESS", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Text("$done completed lessons", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    LinearProgressIndicator(progress = { (done / 50f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().padding(top = 10.dp), color = Blue, trackColor = Navy)
                }
            }
        }
        item { Text("Learning levels", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(18.dp)) }
        items(levels.indices.toList()) { i ->
            Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 5.dp).clickable { onLevel(i) }, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(42.dp).background(colors[i], CircleShape), contentAlignment = Alignment.Center) { Text("${i+1}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 19.sp) }
                    Column(Modifier.weight(1f).padding(start = 13.dp)) {
                        Text(levels[i], color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(descriptions[i], color = Muted, fontSize = 12.sp)
                    }
                    Icon(Icons.Default.ChevronRight, null, tint = Muted)
                }
            }
        }
    }
}

@Composable
fun LessonScreen(level: Int, completed: Set<String>, saved: Set<String>, onOpen: (Sentence) -> Unit, onBack: () -> Unit, onConversation: () -> Unit) {
    val list = lessons[level]
    Column {
        Header(levels[level], "${list.size} starter sentences", onBack)
        Button(onClick = onConversation, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), shape = RoundedCornerShape(14.dp)) {
            Icon(Icons.Default.Forum, null); Spacer(Modifier.width(8.dp)); Text("A → B Conversation Practice")
        }
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            items(list) { s ->
                Card(Modifier.fillMaxWidth().clickable { onOpen(s) }, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
                    Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(s.en, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                            Text(s.bn, color = Muted, fontSize = 14.sp)
                        }
                        if (completed.contains(s.en)) Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF25C477))
                        else if (saved.contains(s.en)) Icon(Icons.Default.Bookmark, null, tint = Blue)
                        else Icon(Icons.Default.ChevronRight, null, tint = Muted)
                    }
                }
            }
        }
    }
}

@Composable
fun SentenceDetail(s: Sentence, isSaved: Boolean, onSave: (Boolean) -> Unit, onDone: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Header("Learn sentence", s.category)
        Spacer(Modifier.height(22.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.fillMaxWidth().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(s.en, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                Text(s.bn, color = Muted, fontSize = 19.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("HOW TO USE", color = Blue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        Text("এই বাক্যটি দৈনন্দিন কথোপকথনে ব্যবহার করতে পারো। নিজের পরিস্থিতি অনুযায়ী অনুশীলন করো।", color = Color.White, modifier = Modifier.padding(top = 8.dp))
        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = { onSave(!isSaved) }, modifier = Modifier.fillMaxWidth()) {
            Icon(if (isSaved) Icons.Default.BookmarkRemove else Icons.Default.BookmarkAdd, null); Spacer(Modifier.width(8.dp)); Text(if (isSaved) "Remove from saved" else "Save sentence")
        }
        Button(onClick = onDone, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) { Text("Mark as learned") }
    }
}

@Composable
fun ConversationScreen(level: Int, onBack: () -> Unit) {
    val examples = lessons[level].filter { it.a.isNotBlank() }
    var index by remember(level) { mutableIntStateOf(0) }
    val s = examples[index.coerceIn(0, examples.lastIndex)]
    Column(Modifier.fillMaxSize()) {
        Header("Conversation Practice", levels[level], onBack)
        Text("A → B", color = Blue, fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
        Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(18.dp)) {
                Text(s.a, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text(s.meaningA, color = Muted, modifier = Modifier.padding(top = 5.dp))
                Divider(Modifier.padding(vertical = 14.dp), color = Color(0xFF33405F))
                Text(s.b, color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                Text(s.meaningB, color = Muted, modifier = Modifier.padding(top = 5.dp))
            }
        }
        Spacer(Modifier.weight(1f))
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            OutlinedButton(onClick = { index = (index - 1).coerceAtLeast(0) }, modifier = Modifier.weight(1f)) { Text("Previous") }
            Button(onClick = { index = (index + 1) % examples.size }, modifier = Modifier.weight(1f)) { Text("Next") }
        }
    }
}

@Composable
fun SavedScreen(saved: Set<String>, onOpen: (String) -> Unit) {
    Column {
        Header("Saved sentences", "Your personal collection")
        if (saved.isEmpty()) Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("No saved sentences yet.", color = Muted) }
        else LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(saved.toList()) { phrase ->
                val s = lessons.flatten().find { it.en == phrase }
                if (s != null) Card(Modifier.fillMaxWidth().clickable { onOpen(phrase) }, colors = CardDefaults.cardColors(containerColor = Panel)) {
                    Column(Modifier.padding(16.dp)) { Text(s.en, color = Color.White, fontWeight = FontWeight.Bold); Text(s.bn, color = Muted) }
                }
            }
        }
    }
}

@Composable
fun ProgressScreen(done: Int) {
    Column {
        Header("My Progress", "Keep moving forward")
        Card(Modifier.fillMaxWidth().padding(16.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
            Column(Modifier.padding(20.dp)) {
                Text("$done", color = Blue, fontSize = 42.sp, fontWeight = FontWeight.Bold)
                Text("Sentences marked as learned", color = Muted)
                LinearProgressIndicator(progress = { (done / 50f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().padding(top = 18.dp), color = Blue)
            }
        }
        levels.forEachIndexed { i, name ->
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("${i+1}. $name", color = Color.White, modifier = Modifier.weight(1f), fontSize = 14.sp)
                Text(if (i == 0 && done >= 10) "Completed" else "In progress", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun QuizScreen(index: Int, choice: Int, onChoice: (Int) -> Unit, onNext: () -> Unit) {
    val questions = listOf(
        Triple("How are you?", listOf("তুমি কোথায়?", "তুমি কেমন আছো?", "ধন্যবাদ।", "আমি যাচ্ছি।"), 1),
        Triple("Thank you.", listOf("স্বাগতম।", "দুঃখিত।", "ধন্যবাদ।", "শুভ সকাল।"), 2),
        Triple("Where are you going?", listOf("তুমি কোথায় যাচ্ছো?", "তুমি কী করছো?", "কেমন আছো?", "কখন আসবে?"), 0),
        Triple("I have no idea.", listOf("আমি জানি না।", "আমি রাজি।", "আমি ভালো আছি।", "আমি আসছি।"), 0)
    )
    val q = questions[index % questions.size]
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Header("Quick Quiz", "Choose the correct Bangla meaning")
        Text("Question ${(index % questions.size) + 1} / ${questions.size}", color = Muted)
        Spacer(Modifier.height(18.dp))
        Text(q.first, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        q.second.forEachIndexed { i, answer ->
            Card(Modifier.fillMaxWidth().padding(vertical = 5.dp).clickable { onChoice(i) }, colors = CardDefaults.cardColors(containerColor = if (choice == i) Blue.copy(alpha=.25f) else Panel), shape = RoundedCornerShape(14.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${'A' + i}", color = Blue, fontWeight = FontWeight.Bold); Spacer(Modifier.width(14.dp)); Text(answer, color = Color.White)
                }
            }
        }
        Spacer(Modifier.weight(1f))
        if (choice >= 0) Text(if (choice == q.third) "Correct! Well done." else "Try again or move to the next question.", color = if (choice == q.third) Color(0xFF28C77A) else Color(0xFFFFB347))
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth().padding(top = 12.dp)) { Text("Next question") }
    }
}
