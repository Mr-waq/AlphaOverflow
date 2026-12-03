package com.alphaoverflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DashboardScreen()
                }
            }
        }
    }
}

@Composable
fun DashboardScreen() {
    var engineState by remember { mutableStateOf("IDLE") }
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "AlphaOverflow", fontSize = 32.sp)
        Text(text = "Color Tracking Platform")
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Engine state: $engineState")
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { engineState = "RUNNING" }) { Text("Start") }
            Button(onClick = { engineState = "PAUSED" }) { Text("Pause") }
            Button(onClick = { engineState = "IDLE" }) { Text("Stop") }
        }
        Text(text = "Phase 1 — buildable foundation. No capture or tracking yet.")
    }
}
