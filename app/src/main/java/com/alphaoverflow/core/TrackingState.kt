package com.alphaoverflow.core

import android.graphics.Rect

object TrackingState {
    var currentRect: Rect? = null
    var onRectUpdated: ((Rect?) -> Unit)? = null

    fun updateRect(newRect: Rect?) {
        currentRect = newRect
        onRectUpdated?.invoke(newRect)
    }
}
