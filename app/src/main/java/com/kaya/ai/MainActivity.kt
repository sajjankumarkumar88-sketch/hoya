package com.kaya.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var text by remember { mutableStateOf("Namaste! Main KAYA hu 🙏") }
                var input by remember { mutableStateOf("") }

                Column(
                    modifier = Modifier.fillMaxSize().background(Color(0xFF0F0F1A)).padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("KAYA AI", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                    Text("Teri Personal AI Assistant", color = Color(0xFFBB86FC), fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(30.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E32)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(text, color = Color.White, fontSize = 18.sp, modifier = Modifier.padding(20.dp))
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        label = { Text("Kuch bol...", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            text = when {
                                input.contains("hi", true) || input.contains("hello", true) -> "Hello! Kaise ho? 😊"
                                input.contains("kaise", true) -> "Main mast hu! Tu bata?"
                                input.contains("naam", true) -> "Mera naam KAYA hai - Keep Assisting You Always!"
                                input.contains("call", true) -> "Call feature jald aayega!"
                                input.isBlank() -> "Pehle kuch likh to sahi!"
                                else -> "Samajh gayi: \"$input\" - Abhi main seekh rahi hu!"
                            }
                            input = ""
                        },
                        modifier = Modifier.fillMaxWidth().height(55.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFBB86FC))
                    ) {
                        Text("BHEJO", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
