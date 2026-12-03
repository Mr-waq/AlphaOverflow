package com.alphaoverflow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    private val tag = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- Phase 2: native init + self-test ---
        val nativeReady = NativeBridge.initialize()
        val selfTest = if (nativeReady) NativeBridge.selfTest() else -1
        Log.i(tag, "Native ready: $nativeReady")
        Log.i(tag, "Native self-test result: $selfTest (expected 5050)")

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DashboardScreen(nativeReady = nativeReady, selfTest = selfTest)
                }
            }
        }
    }

    override fun onDestroy() {
        NativeBridge.release()
        super.onDestroy()
    }
}

@Composable
private fun DashboardScreen(nativeReady: Boolean, selfTest: Int) {
    var status by remember { mutableStateOf("Idle") }
    val nativeOk = nativeReady && selfTest == 5050

    Scaffold(modifier = Modifier.fillMaxSize()) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(text = "AlphaOverflow", fontSize = 28.sp)
            Text(text = "Status: $status", fontSize = 18.sp)
            Text(
                text = if (nativeOk)
                    "Native engine: OK (self-test = $selfTest)"
                else
                    "Native engine: FAILED (self-test = $selfTest)",
                fontSize = 14.sp,
                color = if (nativeOk) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.error
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { status = "Running" }) { Text("Start") }
                Button(onClick = { status = "Paused" })  { Text("Pause") }
                Button(onClick = { status = "Stopped" }) { Text("Stop") }
            }
        }
    }
}
