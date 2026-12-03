package com.alphaoverflow

import android.util.Log

object NativeBridge {
    private const val TAG = "NativeBridge"
    private const val LIB = "alphaoverflow"

    private var loaded: Boolean = false

    init {
        try {
            System.loadLibrary(LIB)
            loaded = true
            Log.i(TAG, "Loaded native library '$LIB'")
        } catch (t: Throwable) {
            Log.e(TAG, "Failed to load native library '$LIB'", t)
        }
    }

    private external fun nativeInit(): Boolean
    private external fun nativeRelease()
    private external fun nativeSelfTest(): Int

    fun initialize(): Boolean {
        if (!loaded) {
            Log.e(TAG, "initialize: library not loaded")
            return false
        }
        return try {
            val ok = nativeInit()
            Log.i(TAG, "initialize: nativeInit returned $ok")
            ok
        } catch (t: Throwable) {
            Log.e(TAG, "initialize threw", t)
            false
        }
    }

    fun release() {
        if (!loaded) return
        try {
            nativeRelease()
            Log.i(TAG, "release: nativeRelease completed")
        } catch (t: Throwable) {
            Log.e(TAG, "release threw", t)
        }
    }

    fun selfTest(): Int {
        if (!loaded) return -1
        return try {
            val v = nativeSelfTest()
            Log.i(TAG, "selfTest: returned $v (expected 5050)")
            v
        } catch (t: Throwable) {
            Log.e(TAG, "selfTest threw", t)
            -1
        }
    }
}
