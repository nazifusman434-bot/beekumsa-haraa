@@package com.beekumsaharaa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF145C50)
private val DeepForest = Color(0xFF103F39)
private val Cream = Color(0xFFF7F5EF)
private val Gold = Color(0xFFE7B85C)
private val Ink = Color(0xFF20332F)
private val Muted = Color(0xFF687873)

private data class Lesson(
    val title: String,
    val category: String,
    val summary: String,
    val detail: String,
    val icon: String
)

private data class Book(
    val title: String,
    val description: String,
    val tag: String
)

private data class DailyTip(
    val title: String,
    val text: String
)

private val lessons = listOf(
    Lesson(
        title = "Niyyaa qulqulluu",
        category = "Beekumsa Islaamaa",
        summary = "Hojiin gaariin kaayyoo gaarii irraa jalqaba.",
        detail = "Yeroo hojii gaarii tokko jalqabdu, kaayyoo kee yaadi: Rabbiin gammachiisuu fi namootaaf bu'aa gaarii fiduu. Niyyaan qalbii keessa jira; hojii kee sirreessuuf of yaadachiisi.",
        icon = "☾"
    ),
    Lesson(
        title = "Amanamummaa",
        category = "Amala gaarii",
        summary = "Dhugaa dubbachuun amanamummaa ijaara.",
        detail = "Amanamummaan dubbii fi hojii keessatti dhugaa ta'uu dha. Waadaa kee eeguun, dogoggora kee amanuun, fi waan si hin beekne ifatti dubbachuun hariiroo gaarii uuma.",
        icon = "♡"
    ),
    Lesson(
        title = "Barnoota guyyaa guyyaa",
        category = "Dandeettii jireenyaa",
        summary = "Xiqqoo xiqqoodhaan barachuun bu'aa guddaa qaba.",
        detail = "Guyyaa hunda yeroo gabaabaa dubbisuuf qabadhu. Waan baratte yaadannoo keessatti barreessi, nama biraatti ibsi, achiis irra deebi'ii ilaali.",
        icon = "✦"
    )
)

private val books = listOf(
    Book(
        title = "Qur'aana fi hiika Afaan Oromoo",
        description = "Dubbisa Qur'aanaa hiika isaa wajjin hordofuuf. Hiika amanamaa fi barsiisaa beekamaa waliin fayyadami.",
        tag = "Qur'aana"
    ),
    Book(
        title = "Seenaa Nabiyyootaa",
        description = "Seenaa ergamtootaa irraa obsaa, amanamummaa fi fakkeenya gaarii baradhu.",
        tag = "Seenaa"
    ),
    Book(
        title = "Akhlaaqa gaarii",
        description = "Kabaja, gaarummaa, dhugaa dubbachuu fi ollaa waliin jiraachuu irratti dubbisi.",
        tag = "Amala"
    ),
    Book(
        title = "Dubbisuu fi barreeffama",
        description = "Jecha haaraa, dubbisa gabaabaa fi shaakala barreessuu Afaan Oromoo.",
        tag = "Afaan"
    )
)

private val dailyTips = listOf(
    DailyTip(
        title = "Guyyaa kana: yeroo kee qindeessi",
        text = "Hojii sadii har'a xumuruuf barbaaddu barreessi. Isa barbaachisaa ta'e irraa jalqabi; boqonnaa gabaabaa gidduutti fudhadhu."
    ),
    DailyTip(
        title = "Gaarummaa tokko raawwadhu",
        text = "Nama tokko dhaggeeffadhu, galata galchi, yookaan hojii salphaa tokkoon nama gargaar. Gaarummaan xiqqoonis hiika qaba."
    ),
    DailyTip(
        title = "Waan baratte irra deebi'i",
        text = "Barnoota har'aa keessaa yaada tokko filadhu. Yaadannoo keessatti barreessi, nama biraatti ibsuuf yaali."
    )
)

private data class AppTab(
    val label: String,
    val icon: ImageVector
)

private val tabs = listOf(
    AppTab("Mana", Icons.Default.Home),
    AppTab("Barnoota", Icons.Default.Star),
    AppTab("Kitaabota", Icons.Default.Info),
    AppTab("Guyyaa", Icons.Default.CheckCircle)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BeekumsaApp()
        }
    }
}

@Composable
private fun BeekumsaApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedLesson by remember { mutableStateOf<Lesson?>(null) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Forest,
            onPrimary = Color.White,
            secondary = Gold,
            background = Cream,
            surface = Color.White,
            onSurface = Ink
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Icon(tab.icon, contentDescription = null) },
                            label = { Text(tab.label, fontSize = 11.sp) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(
                        onOpenLessons = { selectedTab = 1 },
                        onOpenBooks = { selectedTab = 2 },
                        onSelectLesson = { selectedLesson = it }
                    )
                    1 -> LessonsScreen(onSelectLesson = { selectedLesson = it })
                    2 -> BooksScreen()
                    else -> DailyScreen()
                }
            }
        }
        selectedLesson?.let { lesson ->
            AlertDialog(
                onDismissRequest = { selectedLesson = null },
                title = { Text(lesson.title, color = Forest, fontWeight = FontWeight.Bold) },
                text = {
                    Column {
                        Text(lesson.category, color = Muted, fontSize = 13.sp)
                        Spacer(Modifier.height(10.dp))
                        Text(lesson.detail, color = Ink)
                    }
                },
                confirmButton = {
                    TextButton(onClick = { selectedLesson = null }) {
                        Text("Cufadhu", color = Forest)
                    }
                },
                containerColor = Color.White
            )
        }
    }
}

@Composable
private fun HomeScreen(
    onOpenLessons: () -> Unit,
    onOpenBooks: () -> Unit,
    onSelectLesson: (Lesson) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(22.dp))
        Header()
        Spacer(Modifier.height(22.dp))
        WelcomeCard()
        Spacer(Modifier.height(26.dp))
        SectionHeading("Barnoota guyyaa", "Daqiiqaa muraasa keessatti")
        Spacer(Modifier.height(12.dp))
        LessonCard(lesson = lessons.first(), onClick = { onSelectLesson(lessons.first()) })
        Spacer(Modifier.height(24.dp))
        SectionHeading("Qabiyyee keenya", null)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CategoryCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Star,
                title = "Barnoota",
                subtitle = "Yaada haaraa",
                onClick = onOpenLessons
            )
            CategoryCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Info,
                title = "Kitaabota",
                subtitle = "Dubbisa gaarii",
                onClick = onOpenBooks
            )
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun Header() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(Forest, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("BH", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        Spacer(Modifier.width(11.dp))
        Column {
            Text("Beekumsa Har'aa", color = Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
            Text("Milkaa'ina Borii", color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun WelcomeCard() {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Forest)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
        ) {
            Text("BARNOOTA • AMALA • BEEKUMSA", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text(
                "Har'a baradhu,\nboris milkaa'i.",
                color = Color.White,
                fontSize = 27.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(9.dp))
            Text(
                "Beekumsa haaraa guyyaa guyyaan argadhu.",
                color = Color.White.copy(alpha = 0.82f),
                fontSize = 14.sp
            )
        }
    }
}

@Composable
private fun SectionHeading(title: String, subtitle: String?) {
    Column {
        Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 19.sp)
        subtitle?.let {
            Spacer(Modifier.height(3.dp))
            Text(it, color = Muted, fontSize = 13.sp)
        }
    }
}

@Composable
private fun LessonCard(lesson: Lesson, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xFFEAF2EE), RoundedCornerShape(15.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(lesson.icon, color = Forest, fontSize = 25.sp)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(lesson.category, color = Forest, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(lesson.title, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(3.dp))
                Text(lesson.summary, color = Muted, fontSize = 13.sp, lineHeight = 18.sp)
            }
        }
    }
}

@Composable
private fun CategoryCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = Forest, modifier = Modifier.size(24.dp))
            Spacer(Modifier.height(12.dp))
            Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
private fun LessonsScreen(onSelectLesson: (Lesson) -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(24.dp))
        SectionHeading("Barnoota", "Barnoota gabaabaa keessaa filadhu")
        Spacer(Modifier.height(18.dp))
        lessons.forEach { lesson ->
            LessonCard(lesson = lesson, onClick = { onSelectLesson(lesson) })
            Spacer(Modifier.height(12.dp))
        }
        InfoNote("Barnoota tokko tuqiitii ibsa isaa dubbisi.")
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun BooksScreen() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(24.dp))
        SectionHeading("Kitaabota", "Dubbisa kee itti fufuuf yaada")
        Spacer(Modifier.height(8.dp))
        Text(
            "Kitaabonni kun yaada dubbisaati; guutuun isaanii app kana keessatti hin fe'amne.",
            color = Muted,
            fontSize = 13.sp,
            lineHeight = 19.sp
        )
        Spacer(Modifier.height(16.dp))
        books.forEach { book ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(Color(0xFFF8F0DF), RoundedCornerShape(13.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = DeepForest)
                    }
                    Spacer(Modifier.width(13.dp))
                    Column {
                        Text(book.tag.uppercase(), color = Forest, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(book.title, color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(5.dp))
                        Text(book.description, color = Muted, fontSize = 13.sp, lineHeight = 19.sp)
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun DailyScreen() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(24.dp))
        SectionHeading("Guyyaa guyyaan", "Yaada salphaa hojii irra oolchi")
        Spacer(Modifier.height(16.dp))
        dailyTips.forEachIndexed { index, tip ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text("0${index + 1}  •  YAADACHIISA", color = Forest, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text(tip.title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Spacer(Modifier.height(6.dp))
                    Text(tip.text, color = Muted, fontSize = 14.sp, lineHeight = 21.sp)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
        InfoNote("Barnoota guyyaa har'aa: wanta haaraa tokko dubbisi, yaadannoo gabaabaa barreessi.")
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun InfoNote(text: String) {
    Surface(
        color = Color(0xFFEAF2EE),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Forest)
            Spacer(Modifier.width(10.dp))
            Text(text, color = DeepForest, fontSize = 13.sp, lineHeight = 19.sp)
        }
    }
}
