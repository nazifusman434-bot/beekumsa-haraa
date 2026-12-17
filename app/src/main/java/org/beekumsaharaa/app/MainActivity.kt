package org.beekumsaharaa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF174C3A)
private val DeepForest = Color(0xFF10392D)
private val Leaf = Color(0xFF3B8063)
private val Gold = Color(0xFFE9B85D)
private val Cream = Color(0xFFF7F5EF)
private val Ink = Color(0xFF1F3029)
private val Muted = Color(0xFF748078)
private val White = Color(0xFFFFFFFF)

private data class AppTab(val label: String, val icon: ImageVector)

private val tabs = listOf(
    AppTab("Mana", Icons.Default.Home),
    AppTab("Barnoota", Icons.Default.AutoStories),
    AppTab("Kitaabota", Icons.Default.MenuBook),
    AppTab("Guyyaa", Icons.Default.Today)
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
    var selectedTab by remember { mutableStateOf(0) }
    var completedItems by remember { mutableStateOf(setOf<Int>()) }

    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = Forest,
            secondary = Gold,
            background = Cream,
            surface = White,
            onPrimary = White,
            onBackground = Ink,
            onSurface = Ink
        )
    ) {
        Scaffold(
            containerColor = Cream,
            bottomBar = {
                NavigationBar(containerColor = White) {
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Forest,
                                selectedTextColor = Forest,
                                indicatorColor = Color(0xFFE8F0E9),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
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
                    .padding(horizontal = 20.dp)
                    .padding(top = 18.dp, bottom = 28.dp)
            ) {
                when (selectedTab) {
                    0 -> HomeScreen(onOpenTab = { selectedTab = it })
                    1 -> LessonsScreen()
                    2 -> BooksScreen()
                    else -> DailyScreen(
                        completedItems = completedItems,
                        onCompletedItemsChange = { completedItems = it }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(onOpenTab: (Int) -> Unit) {
    GreetingHeader()
    Spacer(Modifier.height(22.dp))
    DailyFeatureCard()
    Spacer(Modifier.height(26.dp))
    SectionHeading(title = "Barnoota filatamaa", action = "Hunda ilaali") {
        onOpenTab(1)
    }
    Spacer(Modifier.height(12.dp))
    FeatureCard(
        emoji = "☪",
        title = "Beekumsa Islaamaa",
        description = "Iimaana, ibaadaa fi amala gaarii",
        onClick = { onOpenTab(1) }
    )
    Spacer(Modifier.height(10.dp))
    FeatureCard(
        emoji = "📚",
        title = "Kitaabota barnootaa",
        description = "Dubbisi, baradhu, guddadhu",
        onClick = { onOpenTab(2) }
    )
    Spacer(Modifier.height(24.dp))
    SectionHeading(title = "Har'a yaadadhu", action = null, onAction = {})
    Spacer(Modifier.height(12.dp))
    QuoteCard()
}

@Composable
private fun GreetingHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Assalaamu alaykum",
                color = Muted,
                fontSize = 14.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Baga nagaan dhuftan",
                color = Ink,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Surface(
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            color = Color(0xFFE4EEE7)
        ) {
            BoxCenter {
                Text("☘", fontSize = 22.sp, color = Forest)
            }
        }
    }
}

@Composable
private fun DailyFeatureCard() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(listOf(Forest, DeepForest)),
                shape = RoundedCornerShape(24.dp)
            )
            .padding(22.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "BARNOOTA HAR'AA",
                color = Gold,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp
            )
            Spacer(Modifier.weight(1f))
            Text("✦", color = Gold, fontSize = 20.sp)
        }
        Spacer(Modifier.height(15.dp))
        Text(
            text = "Beekumsi ifa jireenyaati",
            color = White,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 30.sp
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Guyyaa guyyaan waan haaraa tokko barachuun gara fuulduraatti si geessa.",
            color = Color(0xFFD8E5DC),
            fontSize = 14.sp,
            lineHeight = 21.sp
        )
        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = Gold,
                modifier = Modifier.size(17.dp)
            )
            Text(
                text = "  Daqiiqaa 3 · Barnoota guyyaa",
                color = Color(0xFFE9F0EA),
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun SectionHeading(title: String, action: String?, onAction: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        if (action != null) {
            Text(
                text = action,
                color = Leaf,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable(onClick = onAction)
            )
        }
    }
}

@Composable
private fun FeatureCard(
    emoji: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(46.dp),
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFEAF1EB)
            ) {
                BoxCenter {
                    Text(emoji, fontSize = 21.sp)
                }
            }
            Column(modifier = Modifier.padding(start = 13.dp)) {
                Text(title, color = Ink, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(3.dp))
                Text(description, color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun QuoteCard() {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3D8))
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            verticalAlignment = Alignment.Top
        ) {
            Text("✦", color = Color(0xFFB77C17), fontSize = 20.sp)
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(
                    text = "“Obsiin obsaa caala.”",
                    color = Ink,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Har'a waan gaarii tokko hojjedhu.",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun LessonsScreen() {
    PageHeading(
        eyebrow = "BARNOOTA",
        title = "Waan haaraa baradhu",
        description = "Barnoota gabaabaa yeroo kee wajjin walsimu."
    )
    Spacer(Modifier.height(20.dp))
    LessonRow("1", "Bu'uura Islaamaa", "Iimaana, Islaama fi ihsaana", "Daqiiqaa 5")
    LessonRow("2", "Ibaadaa guyyaa guyyaa", "Salaata, du'aa'ii fi qulqullina", "Daqiiqaa 7")
    LessonRow("3", "Amala gaarii", "Dhugaa dubbachuu fi amanamummaa", "Daqiiqaa 4")
    LessonRow("4", "Seenaa irraa barachuu", "Barnoota jireenyaaf nu fayyadu", "Daqiiqaa 6")
    Spacer(Modifier.height(12.dp))
    Text(
        text = "Barnoonni kun jalqabaaf qophaa'an. Odeeffannoo amantii bal'aa argachuuf barsiisaa amanamaa gaafadhu.",
        color = Muted,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        modifier = Modifier.padding(horizontal = 3.dp)
    )
}

@Composable
private fun BooksScreen() {
    PageHeading(
        eyebrow = "KITAABOTA",
        title = "Mana dubbisaa kee",
        description = "Kitaabota barnootaa fi dubbisa gabaabaa."
    )
    Spacer(Modifier.height(20.dp))
    BookRow("📘", "Qubee Afaan Oromoo", "Afaan · Bu'uura dubbisuu", "Barnoota 12")
    BookRow("🧭", "Aadaa fi seenaa Oromoo", "Aadaa · Seenaa", "Barnoota 8")
    BookRow("🌱", "Saayinsii naannoo", "Saayinsii · Jireenya", "Barnoota 10")
    BookRow("🌙", "Jireenya Muslimaa", "Amantii · Amala gaarii", "Barnoota 6")
    Spacer(Modifier.height(12.dp))
    Text(
        text = "Kitaabonni kunneen fakkeenya jalqabaa dha. Barreeffamoota dabalataa yeroo itti aanutti asitti daballa.",
        color = Muted,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        modifier = Modifier.padding(horizontal = 3.dp)
    )
}

@Composable
private fun DailyScreen(
    completedItems: Set<Int>,
    onCompletedItemsChange: (Set<Int>) -> Unit
) {
    val habits = listOf(
        "Barnoota haaraa tokko dubbisi",
        "Yeroo kee sirnaan qindeessi",
        "Nama tokko gargaar",
        "Waan har'a baratte irra deebi'i"
    )
    PageHeading(
        eyebrow = "GUDDINA KEE",
        title = "Guyyaa gaarii ijaari",
        description = "Tarkaanfii xixiqqoon jijjiirama guddaa fida."
    )
    Spacer(Modifier.height(20.dp))
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Forest)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("KAAYYOO GUYYAA", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text(
                text = "${completedItems.size} / ${habits.size} hojii xumurte",
                color = White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                habits.indices.forEach { index ->
                    val segmentColor = if (index in completedItems) Gold else Color(0xFF557666)
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(6.dp),
                        shape = CircleShape,
                        color = segmentColor
                    ) {}
                }
            }
        }
    }
    Spacer(Modifier.height(20.dp))
    Text("Tarree guyyaa kanaa", color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    habits.forEachIndexed { index, habit ->
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = White)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onCompletedItemsChange(if (index in completedItems) {
                            completedItems - index
                        } else {
                            completedItems + index
                        })
                    }
                    .padding(horizontal = 12.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = index in completedItems,
                    onCheckedChange = { checked ->
                        onCompletedItemsChange(
                            if (checked) completedItems + index else completedItems - index
                        )
                    },
                    colors = CheckboxDefaults.colors(checkedColor = Forest)
                )
                Text(
                    text = habit,
                    color = if (index in completedItems) Muted else Ink,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun PageHeading(eyebrow: String, title: String, description: String) {
    Text(
        text = eyebrow,
        color = Leaf,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.3.sp
    )
    Spacer(Modifier.height(8.dp))
    Text(title, color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(6.dp))
    Text(description, color = Muted, fontSize = 14.sp, lineHeight = 20.sp)
}

@Composable
private fun LessonRow(number: String, title: String, description: String, duration: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier.padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(42.dp),
                shape = CircleShape,
                color = Color(0xFFE8F0E9)
            ) {
                BoxCenter {
                    Text(number, color = Forest, fontWeight = FontWeight.Bold)
                }
            }
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(description, color = Muted, fontSize = 12.sp)
                Spacer(Modifier.height(7.dp))
                Text(duration, color = Leaf, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun BookRow(emoji: String, title: String, category: String, count: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier.padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFF4EEDC)
            ) {
                BoxCenter {
                    Text(emoji, fontSize = 22.sp)
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 13.dp)
            ) {
                Text(title, color = Ink, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(category, color = Muted, fontSize = 11.sp)
            }
            Text(count, color = Leaf, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun BoxCenter(content: @Composable () -> Unit) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
        content = { content() }
    )
}
