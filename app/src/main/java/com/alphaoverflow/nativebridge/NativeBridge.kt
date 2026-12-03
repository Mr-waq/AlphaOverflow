package com.alphaoverflow.nativebridge

object NativeBridge {
    init {
        System.loadLibrary("native-lib")
    }

    // استدعاء دوال C++
    external fun getEngineStatus(): String
    external fun addNumbers(a: Int, b: Int): Int
}
