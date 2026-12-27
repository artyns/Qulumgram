package com.qulumgram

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
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF9CCC65)
private val DarkBg = Color(0xFF101410)
private val SurfaceDark = Color(0xFF192019)
private val Muted = Color(0xFF9AA69A)

data class ChatPreview(
    val name: String,
    val message: String,
    val time: String,
    val initials: String,
    val unread: Int = 0,
    val color: Color
)

private val sampleChats = listOf(
    ChatPreview("Saved Messages", "Your notes and saved files", "12:41", "S", color = Color(0xFF527DA3)),
    ChatPreview("Qulumgram Dev", "The new interface is ready.", "12:28", "Q", 2, Color(0xFF658B55)),
    ChatPreview("Alex", "Send me the project when you can", "11:56", "A", color = Color(0xFF8A6BA8)),
    ChatPreview("Design Group", "You: Android Vanilla concept", "Yesterday", "D", 5, Color(0xFFB17B55)),
    ChatPreview("Telegram News", "New features and updates", "Yesterday", "T", color = Color(0xFF568C9D))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { QulumgramApp() }
    }
}

@Composable
fun QulumgramApp() {
    var selectedTab by remember { mutableStateOf("Chats") }
    var searchOpen by remember { mutableStateOf(false) }
    var query by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Green,
            onPrimary = Color(0xFF172012),
            background = DarkBg,
            surface = SurfaceDark,
            onSurface = Color(0xFFE6EDE4),
            onBackground = Color(0xFFE6EDE4)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = DarkBg) {
            Column {
                TopBar(
                    searchOpen = searchOpen,
                    query = query,
                    onSearchClick = { searchOpen = !searchOpen; query = "" },
                    onQueryChange = { query = it }
                )

                if (selectedTab == "Chats") {
                    ChatList(
                        modifier = Modifier.weight(1f),
                        chats = sampleChats.filter {
                            it.name.contains(query, ignoreCase = true) ||
                                it.message.contains(query, ignoreCase = true)
                        }
                    )
                } else {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            "$selectedTab — coming soon",
                            color = Muted,
                            fontSize = 15.sp
                        )
                    }
                }

                NavigationBar(
                    containerColor = SurfaceDark,
                    contentColor = Green
                ) {
                    listOf("Contacts", "Calls", "Chats", "Settings").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Text(
                                    when (tab) {
                                        "Contacts" -> "◎"
                                        "Calls" -> "◖"
                                        "Chats" -> "▤"
                                        else -> "⚙"
                                    },
                                    fontSize = 19.sp
                                )
                            },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Green,
                                selectedTextColor = Green,
                                indicatorColor = Green.copy(alpha = 0.13f),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TopBar(
    searchOpen: Boolean,
    query: String,
    onSearchClick: () -> Unit,
    onQueryChange: (String) -> Unit
) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(DarkBg)
            .padding(start = 20.dp, end = 12.dp, top = 18.dp, bottom = 10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    "Qulumgram",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Your Telegram, your style", color = Muted, fontSize = 12.sp)
            }
            IconButton(onClick = onSearchClick) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = Green)
            }
            IconButton(onClick = { }) {
                Icon(Icons.Default.Edit, contentDescription = "New chat", tint = Green)
            }
        }
        if (searchOpen) {
            Spacer(Modifier.height(10.dp))
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("Search chats…", color = Muted) },
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Green,
                    unfocusedBorderColor = Color(0xFF394439),
                    cursorColor = Green
                )
            )
        }
    }
}

@Composable
private fun ChatList(chats: List<ChatPreview>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(top = 8.dp, bottom = 12.dp)
    ) {
        item {
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("ALL CHATS", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Archive, contentDescription = "Archived", tint = Muted, modifier = Modifier.size(18.dp))
            }
        }
        items(chats) { chat ->
            ChatRow(chat)
        }
        if (chats.isEmpty()) {
            item {
                Box(Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                    Text("No chats found", color = Muted)
                }
            }
        }
    }
}

@Composable
private fun ChatRow(chat: ChatPreview) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { /* Chat screen will be added next */ }
            .padding(horizontal = 18.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(54.dp).clip(CircleShape).background(chat.color),
            contentAlignment = Alignment.Center
        ) {
            Text(chat.initials, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(chat.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                chat.message,
                color = Muted,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        Spacer(Modifier.width(8.dp))
        Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.Center) {
            Text(chat.time, color = Muted, fontSize = 11.sp)
            if (chat.unread > 0) {
                Spacer(Modifier.height(6.dp))
                Box(
                    Modifier.defaultMinSize(minWidth = 20.dp, minHeight = 20.dp)
                        .clip(CircleShape).background(Green).padding(horizontal = 5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(chat.unread.toString(), color = DarkBg, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
