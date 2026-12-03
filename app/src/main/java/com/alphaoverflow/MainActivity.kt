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
import com.alphaoverflow.nativebridge.NativeBridge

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
    var nativeTestResult by remember { mutableStateOf("لم يتم الاختبار بعد") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "AlphaOverflow", fontSize = 32.sp)
        Text(text = "Phase 2 - Native C++ Test")
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(text = "Engine state: $engineState")
        
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { engineState = "RUNNING" }) { Text("Start") }
            Button(onClick = { engineState = "PAUSED" }) { Text("Pause") }
            Button(onClick = { engineState = "IDLE" }) { Text("Stop") }
        }

        Spacer(modifier = Modifier.height(24.dp))
        
        // زر اختبار C++
        Button(onClick = {
            val status = NativeBridge.getEngineStatus()
            val sum = NativeBridge.addNumbers(10, 20)
            nativeTestResult = "$status | 10 + 20 = $sum"
        }) {
            Text("Test C++ Engine")
        }
        
        Text(text = nativeTestResult)
    }
}
