package com.titan.assistant

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class ChatMessage(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TitanScreen(
                    onCommand = { command -> handleCommand(command) }
                )
            }
        }
    }

    private fun handleCommand(raw: String): String {
        val command = raw.trim().lowercase()
        return when {
            command == "open youtube" || command == "youtube kholo" -> {
                try {
                    val intent = packageManager.getLaunchIntentForPackage("com.google.android.youtube")
                        ?: Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com"))
                    startActivity(intent)
                    "YouTube open karne ki request bhej di."
                } catch (_: ActivityNotFoundException) {
                    "YouTube is device par available nahi mila."
                } catch (_: Exception) {
                    "YouTube open nahi ho paya. Please try again."
                }
            }
            command == "open chrome" || command == "chrome kholo" -> {
                try {
                    val intent = packageManager.getLaunchIntentForPackage("com.android.chrome")
                        ?: Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
                    startActivity(intent)
                    "Chrome open karne ki request bhej di."
                } catch (_: Exception) {
                    "Browser open nahi ho paya."
                }
            }
            command.isBlank() -> "Kuch likho, main help karne ki koshish karunga."
            else -> "Main abhi basic prototype hoon. Filhaal 'open YouTube' ya 'open Chrome' try karo. Real AI brain next milestone mein connect karenge."
        }
    }
}

@Composable
private fun TitanScreen(onCommand: (String) -> String) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Namaste! Main TITAN v0.1 hoon. Abhi basic app commands test kar sakta hoon.", false)
        )
    }
    var input by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF0B1020)
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(46.dp).background(Color(0xFF243B68), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Bolt, contentDescription = null, tint = Color(0xFF9FC3FF))
                }
                Column(modifier = Modifier.padding(start = 12.dp)) {
                    Text("TITAN", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                    Text("Personal AI Agent • Prototype 0.1", color = Color(0xFF9AA8C2), fontSize = 12.sp)
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.Smartphone, contentDescription = "Phone", tint = Color(0xFF9AA8C2))
            }

            Card(
                modifier = Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF151F35)),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text("What can I do right now?", color = Color.White, fontWeight = FontWeight.SemiBold)
                    Text("Try: “open YouTube” or “open Chrome”. Real AI, voice and wake phrases are coming in later milestones.",
                        color = Color(0xFFB7C3D8), fontSize = 13.sp, modifier = Modifier.padding(top = 5.dp))
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages) { message ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start
                    ) {
                        Box(
                            modifier = Modifier
                                .background(
                                    if (message.fromUser) Color(0xFF294C83) else Color(0xFF19243A),
                                    RoundedCornerShape(16.dp)
                                )
                                .padding(horizontal = 14.dp, vertical = 11.dp)
                        ) {
                            Text(message.text, color = Color.White, fontSize = 14.sp)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Message TITAN…", color = Color(0xFF8F9CB3)) },
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true
                )
                Button(
                    onClick = {
                        val sent = input.trim()
                        if (sent.isNotEmpty()) {
                            messages.add(ChatMessage(sent, true))
                            messages.add(ChatMessage(onCommand(sent), false))
                            input = ""
                        }
                    },
                    modifier = Modifier.padding(start = 8.dp).size(52.dp),
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.ArrowUpward, contentDescription = "Send")
                }
            }
            Spacer(Modifier.height(4.dp))
        }
    }
}
