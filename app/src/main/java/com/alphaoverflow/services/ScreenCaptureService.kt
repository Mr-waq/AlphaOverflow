package com.alphaoverflow.services

import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.PixelFormat
import android.graphics.Rect
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Handler
import android.os.HandlerThread
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.alphaoverflow.core.TrackingState
import com.alphaoverflow.nativebridge.NativeBridge

class ScreenCaptureService : Service() {
    private var mediaProjection: MediaProjection? = null
    private var virtualDisplay: VirtualDisplay? = null
    private var imageReader: ImageReader? = null
    private var handlerThread: HandlerThread? = null
    private var backgroundHandler: Handler? = null
    private var isProcessing = false // حماية المعالج من التعليق

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent == null) return START_NOT_STICKY

        val resultCode = intent.getIntExtra("RESULT_CODE", Activity.RESULT_CANCELED)
        val dataIntent = intent.getParcelableExtra<Intent>("DATA_INTENT")

        if (resultCode == Activity.RESULT_OK && dataIntent != null) {
            startForegroundService()
            val projectionManager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            mediaProjection = projectionManager.getMediaProjection(resultCode, dataIntent)
            startCapture()
        } else {
            stopSelf()
        }
        return START_NOT_STICKY
    }

    private fun startForegroundService() {
        val channelId = "AlphaOverflowChannel"
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Screen Capture", NotificationManager.IMPORTANCE_LOW)
            notificationManager.createNotificationChannel(channel)
        }
        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("AlphaOverflow يعمل")
            .setContentText("جاري تحليل الشاشة...")
            .setSmallIcon(android.R.drawable.ic_menu_view)
            .build()
        startForeground(1, notification)
    }

    private fun startCapture() {
        handlerThread = HandlerThread("CaptureThread").also { it.start() }
        backgroundHandler = Handler(handlerThread!!.looper)

        val metrics = resources.displayMetrics
        val width = metrics.widthPixels
        val height = metrics.heightPixels
        val density = metrics.densityDpi

        imageReader = ImageReader.newInstance(width, height, PixelFormat.RGBA_8888, 2)
        
        virtualDisplay = mediaProjection?.createVirtualDisplay(
            "AlphaOverflowDisplay",
            width, height, density,
            DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
            imageReader?.surface, null, backgroundHandler
        )

        imageReader?.setOnImageAvailableListener({ reader ->
            val image = reader.acquireLatestImage() ?: return@setOnImageAvailableListener
            
            // إذا كان المعالج لسا يشتغل على الفريم السابق، ارمي هذا الفريم فوراً
            if (isProcessing) {
                image.close()
                return@setOnImageAvailableListener
            }

            isProcessing = true

            try {
                val planes = image.planes
                val buffer = planes[0].buffer
                val rowStride = planes[0].rowStride

                val bytes = ByteArray(buffer.remaining())
                buffer.get(bytes)

                // فحص اللون الأحمر (Hue = 0)
                val result = NativeBridge.detectColor(bytes, width, height, rowStride, 0, 15)

                if (result.isNotEmpty()) {
                    TrackingState.updateRect(Rect(result[0], result[1], result[2], result[3]))
                } else {
                    TrackingState.updateRect(null)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                image.close()
                isProcessing = false // انتهينا، جاهزين للفريم اللي بعده
            }
        }, backgroundHandler)
    }

    override fun onDestroy() {
        virtualDisplay?.release()
        imageReader?.close()
        mediaProjection?.stop()
        handlerThread?.quitSafely()
        TrackingState.updateRect(null)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
