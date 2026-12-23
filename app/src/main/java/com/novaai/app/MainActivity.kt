
package com.novaai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NovaAIApp()
        }
    }
}

@Composable
fun NovaAIApp() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Halo! Saya NOVA AI. Ada yang bisa saya bantu?", false)
        )
    }

    var input by remember { mutableStateOf("") }

    val background = Color(0xFF080B14)
    val accent = Color(0xFF7C5CFF)

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = accent,
            background = background,
            surface = Color(0xFF151A29)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(16.dp)
        ) {
            Text(
                text = "NOVA AI",
                color = Color.White,
                fontSize = 27.sp
            )

            Text(
                text = "YOUR INTELLIGENT ASSISTANT",
                color = accent,
                fontSize = 10.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (message.isUser)
                            Arrangement.End else Arrangement.Start
                    ) {
                        Surface(
                            color = if (message.isUser)
                                accent else Color(0xFF1B2233),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                text = message.text,
                                color = Color.White,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text("Tulis pesan...")
                    },
                    shape = RoundedCornerShape(18.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (input.isNotBlank()) {
                            messages.add(ChatMessage(input, true))
                            messages.add(
                                ChatMessage(
                                    "Pesan diterima! Koneksi AI akan ditambahkan pada tahap berikutnya.",
                                    false
                                )
                            )
                            input = ""
                        }
                    },
                    contentPadding = PaddingValues(12.dp)
                ) {
                    Text("Kirim")
                }
            }
        }
    }
}
