package com.alphaoverflow

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alphaoverflow.services.OverlayService
import com.alphaoverflow.services.ScreenCaptureService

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
    val context = LocalContext.current
    var isTracking by remember { mutableStateOf(false) }

    // طلب صلاحية التقاط الشاشة
    val captureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null) {
            val intent = Intent(context, ScreenCaptureService::class.java).apply {
                putExtra("RESULT_CODE", result.resultCode)
                putExtra("DATA_INTENT", result.data)
            }
            context.startForegroundService(intent)
            isTracking = true
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "AlphaOverflow", fontSize = 32.sp)
        Text(text = if (isTracking) "الحالة: يعمل ويلتقط الشاشة" else "الحالة: متوقف", fontSize = 18.sp)

        // زر تشغيل الأوفرلاي
        Button(onClick = {
            if (!Settings.canDrawOverlays(context)) {
                val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:${context.packageName}"))
                context.startActivity(intent)
            } else {
                context.startService(Intent(context, OverlayService::class.java))
            }
        }) {
            Text("1. تفعيل طبقة الرسم (Overlay)")
        }

        // زر تشغيل التقاط الشاشة
        Button(onClick = {
            val projectionManager = context.getSystemService(MediaProjectionManager::class.java)
            captureLauncher.launch(projectionManager.createScreenCaptureIntent())
        }) {
            Text("2. بدء التقاط الشاشة")
        }

        // زر إيقاف
        Button(onClick = {
            context.stopService(Intent(context, ScreenCaptureService::class.java))
            context.stopService(Intent(context, OverlayService::class.java))
            isTracking = false
        }, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
            Text("إيقاف نهائي")
        }
    }
}
