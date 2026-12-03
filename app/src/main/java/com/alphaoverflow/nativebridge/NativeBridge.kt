package com.alphaoverflow.nativebridge

object NativeBridge {
    init {
        System.loadLibrary("native-lib")
    }

    external fun getEngineStatus(): String
    external fun detectColor(rgbaBuffer: ByteArray, width: Int, height: Int, targetHue: Int, hueTolerance: Int): IntArray
}
