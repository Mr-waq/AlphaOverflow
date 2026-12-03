package com.alphaoverflow.nativebridge

object NativeBridge {
    init {
        System.loadLibrary("native-lib")
    }
    external fun detectColor(rgbaBuffer: ByteArray, width: Int, height: Int, rowStride: Int, targetHue: Int, hueTolerance: Int): IntArray
}
