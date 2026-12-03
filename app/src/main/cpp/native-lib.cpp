#include <jni.h>
#include <android/log.h>

#define LOG_TAG "AlphaOverflowNative"
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO,  LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

namespace {
    bool g_initialized = false;
    constexpr int kSelfTestExpected = 5050;  // sum(1..100)
}

extern "C" JNIEXPORT jboolean JNICALL
Java_com_alphaoverflow_NativeBridge_nativeInit(JNIEnv* /*env*/, jobject /*thiz*/) {
    if (g_initialized) {
        LOGI("nativeInit: already initialized (no-op)");
        return JNI_TRUE;
    }
    g_initialized = true;
    LOGI("nativeInit: engine initialized. C++ standard = %ld", (long)__cplusplus);
    return JNI_TRUE;
}

extern "C" JNIEXPORT void JNICALL
Java_com_alphaoverflow_NativeBridge_nativeRelease(JNIEnv* /*env*/, jobject /*thiz*/) {
    if (!g_initialized) {
        LOGI("nativeRelease: not initialized, nothing to do");
        return;
    }
    g_initialized = false;
    LOGI("nativeRelease: engine released");
}

extern "C" JNIEXPORT jint JNICALL
Java_com_alphaoverflow_NativeBridge_nativeSelfTest(JNIEnv* /*env*/, jobject /*thiz*/) {
    int sum = 0;
    for (int i = 1; i <= 100; ++i) {
        sum += i;
    }
    LOGI("nativeSelfTest: sum(1..100) = %d (expected %d)", sum, kSelfTestExpected);
    return static_cast<jint>(sum);
}
