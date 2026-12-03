package com.alphaoverflow.services

import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.Rect
import android.os.IBinder
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import com.alphaoverflow.core.TrackingState

class OverlayService : Service() {
    private lateinit var windowManager: WindowManager
    private lateinit var overlayView: OverlayView

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        overlayView = OverlayView(this)
        
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        )
        params.gravity = Gravity.TOP or Gravity.START
        windowManager.addView(overlayView, params)

        TrackingState.onRectUpdated = { rect ->
            overlayView.updateRect(rect)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        TrackingState.onRectUpdated = null
        if (::overlayView.isInitialized) windowManager.removeView(overlayView)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

class OverlayView(context: Context) : View(context) {
    private var currentRect: Rect? = null
    private val paint = Paint().apply {
        color = Color.GREEN
        style = Paint.Style.STROKE
        strokeWidth = 8f
        isAntiAlias = true
    }

    fun updateRect(rect: Rect?) {
        currentRect = rect
        postInvalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        currentRect?.let {
            canvas.drawRect(it, paint)
            // رسم نقطة في المنتصف
            val cx = it.exactCenterX()
            val cy = it.exactCenterY()
            paint.style = Paint.Style.FILL
            canvas.drawCircle(cx, cy, 15f, paint)
            paint.style = Paint.Style.STROKE
        }
    }
}
