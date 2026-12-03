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
    var testResult by remember { mutableStateOf("لم يتم اختبار الخوارزمية بعد") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "AlphaOverflow", fontSize = 32.sp)
        Text(text = "Phase 3 - Color Detection Test")
        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val width = 100
            val height = 100
            val pixels = ByteArray(width * height * 4)

            // صنع صورة: خلفية سوداء
            for (i in 0 until width * height) {
                pixels[i * 4] = 0.toByte()     // R
                pixels[i * 4 + 1] = 0.toByte() // G
                pixels[i * 4 + 2] = 0.toByte() // B
                pixels[i * 4 + 3] = 255.toByte() // Alpha
            }

            // رسم مربع أحمر في المنتصف (من 30 إلى 70)
            for (y in 30 until 70) {
                for (x in 30 until 70) {
                    val index = (y * width + x) * 4
                    pixels[index] = 255.toByte()     // R
                    pixels[index + 1] = 0.toByte()   // G
                    pixels[index + 2] = 0.toByte()   // B
                    pixels[index + 3] = 255.toByte() // Alpha
                }
            }

            // استدعاء دالة C++ لفحص اللون الأحمر (Hue = 0)
            val result = NativeBridge.detectColor(pixels, width, height, 0, 10)

            if (result.isEmpty()) {
                testResult = "لم يتم العثور على اللون!"
            } else {
                val centerX = (result[0] + result[2]) / 2
                val centerY = (result[1] + result[3]) / 2
                testResult = "تم العثور على اللون!\n" +
                             "Bounding Box: (${result[0]}, ${result[1]}) إلى (${result[2]}, ${result[3]})\n" +
                             "المركز: ($centerX, $centerY)"
            }
        }) {
            Text("Test Color Detection")
        }

        Text(text = testResult, fontSize = 16.sp)
    }
}
