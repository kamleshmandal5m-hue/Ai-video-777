package com.kumar999.aivideo

import android.content.Context
import android.os.Bundle
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF2469C7)
private val PaleBlue = Color(0xFFEAF3FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KumarApp(this) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KumarApp(context: Context) {
    val prefs = remember { context.getSharedPreferences("kumar999", Context.MODE_PRIVATE) }
    var loggedIn by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("aivideo") }
    var password by remember { mutableStateOf(prefs.getString("password", "1234") ?: "1234") }
    var page by remember { mutableStateOf("home") }
    var loginUser by remember { mutableStateOf("") }
    var loginPass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var prompt by remember { mutableStateOf("") }
    var duration by remember { mutableIntStateOf(10) }
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    var notice by remember { mutableStateOf("") }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri -> selectedImage = uri }

    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = Color(0xFFF6F9FF))) {
        if (!loggedIn) {
            LoginScreen(loginUser, { loginUser = it }, loginPass, { loginPass = it }, error) {
                if (loginUser == username && loginPass == password) { loggedIn = true; error = "" }
                else error = "Username ya password galat hai"
            }
        } else {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("KUMAR 999", color = Blue, fontWeight = FontWeight.ExtraBold) },
                        actions = { AssistChip(onClick = {}, label = { Text("10 Coins") }, leadingIcon = { Icon(Icons.Default.Stars, null) }) }
                    )
                },
                bottomBar = {
                    NavigationBar {
                        NavigationBarItem(selected = page == "home", onClick = { page = "home" }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                        NavigationBarItem(selected = page == "settings", onClick = { page = "settings" }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Settings") })
                    }
                }
            ) { padding ->
                Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (page == "home") {
                        Text("Create AI Video", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF164A91))
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("Text to AI Video", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                OutlinedTextField(value = prompt, onValueChange = { prompt = it }, label = { Text("Describe your video") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
                            }
                        }
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("Image to AI Video", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                OutlinedButton(onClick = { picker.launch(ActivityResultContracts.PickVisualMedia.ImageOnly) }, modifier = Modifier.fillMaxWidth()) {
                                    Icon(Icons.Default.AddPhotoAlternate, null); Spacer(Modifier.width(8.dp)); Text("Choose image from gallery")
                                }
                                Text(selectedImage?.lastPathSegment ?: "No image selected", color = Color.Gray)
                            }
                        }
                        Text("Video Duration", fontWeight = FontWeight.Bold)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(10, 20, 30).forEach { seconds ->
                                FilterChip(selected = duration == seconds, onClick = { duration = seconds }, label = { Text("${seconds}s") })
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf(40, 50, 60).forEach { seconds ->
                                FilterChip(selected = duration == seconds, onClick = { duration = seconds }, label = { Text(if (seconds == 60) "1 min" else "${seconds}s") })
                            }
                        }
                        Button(onClick = { notice = "AI video generation ke liye abhi provider API/server connect karna baaki hai." }, modifier = Modifier.fillMaxWidth()) {
                            Icon(Icons.Default.AutoAwesome, null); Spacer(Modifier.width(8.dp)); Text("Generate Video")
                        }
                        if (notice.isNotBlank()) Text(notice, color = Blue)
                    } else {
                        Text("Settings", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF164A91))
                        var oldPass by remember { mutableStateOf("") }
                        var newPass by remember { mutableStateOf("") }
                        var confirmPass by remember { mutableStateOf("") }
                        Text("Change Password", fontWeight = FontWeight.Bold)
                        OutlinedTextField(oldPass, { oldPass = it }, label = { Text("Current password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(newPass, { newPass = it }, label = { Text("New password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(confirmPass, { confirmPass = it }, label = { Text("Confirm new password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                        Button(onClick = {
                            when {
                                oldPass != password -> notice = "Current password galat hai"
                                newPass.length < 4 -> notice = "Password kam se kam 4 characters ka rakhein"
                                newPass != confirmPass -> notice = "Dono naye password match nahi karte"
                                else -> { password = newPass; prefs.edit().putString("password", newPass).apply(); oldPass = ""; newPass = ""; confirmPass = ""; notice = "Password update ho gaya" }
                            }
                        }, modifier = Modifier.fillMaxWidth()) { Text("Save Password") }
                        Text("Login username: aivideo", color = Color.Gray)
                        TextButton(onClick = { loggedIn = false; page = "home" }) { Text("Logout") }
                        if (notice.isNotBlank()) Text(notice, color = Blue)
                    }
                }
            }
        }
    }
}

@Composable
fun LoginScreen(user: String, onUser: (String) -> Unit, pass: String, onPass: (String) -> Unit, error: String, onLogin: () -> Unit) {
    Column(Modifier.fillMaxSize().background(PaleBlue).padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("KUMAR 999", fontSize = 30.sp, color = Blue, fontWeight = FontWeight.ExtraBold)
        Text("AI VIDEO GENERATOR", color = Color.Gray, letterSpacing = 2.sp)
        Spacer(Modifier.height(30.dp))
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("Welcome back", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                OutlinedTextField(user, onUser, label = { Text("Username") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(pass, onPass, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
                if (error.isNotBlank()) Text(error, color = Color.Red)
                Button(onClick = onLogin, modifier = Modifier.fillMaxWidth()) { Text("Login") }
                Text("Demo login: aivideo / 1234", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
