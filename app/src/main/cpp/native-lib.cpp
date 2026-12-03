#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_alphaoverflow_nativebridge_NativeBridge_getEngineStatus(
        JNIEnv* env,
        jobject /* this */) {
    std::string status = "C++ Engine Initialized Successfully!";
    return env->NewStringUTF(status.c_str());
}

extern "C" JNIEXPORT jint JNICALL
Java_com_alphaoverflow_nativebridge_NativeBridge_addNumbers(
        JNIEnv* env,
        jobject /* this */,
        jint a,
        jint b) {
    return a + b;
}
