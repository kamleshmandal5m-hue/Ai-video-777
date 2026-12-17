package com.kumar999.aivideo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF2469C7)
private val PaleBlue = Color(0xFFEAF3FF)
private val Ink = Color(0xFF17365F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KumarVideoDashboard() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KumarVideoDashboard() {
    var prompt by remember { mutableStateOf("") }
    var duration by remember { mutableIntStateOf(10) }
    var quality by remember { mutableStateOf("720p HD") }
    var status by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = PaleBlue)) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("KUMAR 999", color = Blue, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                            Text("AI VIDEO GENERATOR", color = Color.Gray, fontSize = 10.sp, letterSpacing = 2.sp)
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(PaleBlue)
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Blue),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Movie, contentDescription = null, tint = Color.White, modifier = Modifier.size(34.dp))
                        Text("अपना वीडियो बनाएं", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("लिखें कि आपको कैसा वीडियो चाहिए।", color = Color.White.copy(alpha = 0.9f))
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("वीडियो का विवरण", color = Ink, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        OutlinedTextField(
                            value = prompt,
                            onValueChange = { prompt = it; status = "" },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 4,
                            placeholder = { Text("उदाहरण: हरे-भरे गाँव में सुबह के समय एक किसान खेत में चल रहा है...") },
                            label = { Text("अपना निर्देश लिखें") }
                        )
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("वीडियो की अवधि", color = Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("कितने सेकंड का वीडियो चाहिए?", color = Color.Gray, fontSize = 13.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(10, 20, 30).forEach { seconds ->
                                FilterChip(
                                    selected = duration == seconds,
                                    onClick = { duration = seconds },
                                    label = { Text("${seconds} सेकंड") }
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(45, 60).forEach { seconds ->
                                FilterChip(
                                    selected = duration == seconds,
                                    onClick = { duration = seconds },
                                    label = { Text(if (seconds == 60) "1 मिनट" else "${seconds} सेकंड") }
                                )
                            }
                        }
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("वीडियो की गुणवत्ता", color = Ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            FilterChip(
                                selected = quality == "720p HD",
                                onClick = { quality = "720p HD" },
                                label = { Text("720p HD") }
                            )
                            FilterChip(
                                selected = quality == "4K",
                                onClick = { quality = "4K" },
                                label = { Text("4K") }
                            )
                        }
                        Text(
                            if (quality == "4K") "उच्च गुणवत्ता; इसके लिए अधिक शक्तिशाली GPU चाहिए।"
                            else "अच्छी HD गुणवत्ता।",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }

                Button(
                    onClick = {
                        status = if (prompt.isBlank()) {
                            "पहले वीडियो का विवरण लिखें।"
                        } else {
                            "आपका अनुरोध तैयार है: ${duration} सेकंड, ${quality}। असली वीडियो बनाने के लिए AI सर्वर जोड़ना बाकी है।"
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null)
                    Spacer(Modifier.width(10.dp))
                    Text("वीडियो बनाना शुरू करें", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }

                if (status.isNotBlank()) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(status, modifier = Modifier.padding(16.dp), color = Blue, fontSize = 14.sp)
                    }
                }

                Text(
                    "अभी डैशबोर्ड तैयार है। वीडियो निर्माण शुरू करने के लिए बाद में सुरक्षित AI सर्वर जोड़ा जाएगा।",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
