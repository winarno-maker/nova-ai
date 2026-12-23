package com.novaai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NovaAIApp() }
    }
}

@Composable
fun NovaAIApp() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                "Halo! Saya NOVA AI. Ada yang bisa saya bantu?",
                false
            )
        )
    }

    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val background = Color(0xFF080B14)
    val accent = Color(0xFF7C5CFF)

    MaterialTheme(colorScheme = darkColorScheme(primary = accent)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(16.dp)
        ) {
            Text("NOVA AI", color = Color.White, fontSize = 27.sp)
            Text(
                "YOUR INTELLIGENT ASSISTANT",
                color = accent,
                fontSize = 10.sp
            )

            Spacer(Modifier.height(20.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                state = listState,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement =
                            if (message.isUser) Arrangement.End
                            else Arrangement.Start
                    ) {
                        Surface(
                            color = if (message.isUser) accent
                            else Color(0xFF1B2233),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                message.text,
                                color = Color.White,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Tulis pesan...") },
                    singleLine = true
                )

                Spacer(Modifier.width(8.dp))

                Button(onClick = {
                    if (input.isNotBlank()) {
                        val question = input.trim()
                        messages.add(ChatMessage(question, true))
                        messages.add(
                            ChatMessage(
                                "Backend NOVA AI belum dihubungkan. Pesanmu sudah masuk ke riwayat chat.",
                                false
                            )
                        )
                        input = ""

                        scope.launch {
                            listState.animateScrollToItem(messages.lastIndex)
                        }
                    }
                }) {
                    Text("Kirim")
                }
            }
        }
    }
}
