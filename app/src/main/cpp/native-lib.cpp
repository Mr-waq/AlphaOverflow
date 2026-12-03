#include <jni.h>
#include <string>
#include <algorithm>
#include <cmath>

extern "C" JNIEXPORT jintArray JNICALL
Java_com_alphaoverflow_nativebridge_NativeBridge_detectColor(
        JNIEnv* env, jobject, jbyteArray rgbaBuffer, jint width, jint height, jint rowStride, jint targetHue, jint hueTolerance) {

    jbyte* bufferPtr = env->GetByteArrayElements(rgbaBuffer, nullptr);
    if (bufferPtr == nullptr) return env->NewIntArray(0);

    int minX = width, minY = height, maxX = -1, maxY = -1;
    bool found = false;

    for (int y = 0; y < height; ++y) {
        for (int x = 0; x < width; ++x) {
            int index = (y * rowStride) + (x * 4);
            if (index + 3 >= env->GetArrayLength(rgbaBuffer)) continue;

            int r = bufferPtr[index];
            int g = bufferPtr[index + 1];
            int b = bufferPtr[index + 2];

            float rf = r / 255.0f;
            float gf = g / 255.0f;
            float bf = b / 255.0f;
            float max_val = std::max({rf, gf, bf});
            float min_val = std::min({rf, gf, bf});
            float delta = max_val - min_val;
            
            float saturation = (max_val == 0.0f) ? 0.0f : (delta / max_val);

            // تجاهل الأسود والباهت
            if (saturation < 0.5f || max_val < 0.2f) continue; 

            float hue = 0.0f;
            if (delta > 0.00001f) {
                if (max_val == rf) hue = 60 * fmod((gf - bf) / delta, 6);
                else if (max_val == gf) hue = 60 * (((bf - rf) / delta) + 2);
                else hue = 60 * (((rf - gf) / delta) + 4);
            }
            if (hue < 0) hue += 360;

            bool hueMatch = std::abs(hue - targetHue) <= hueTolerance || 
                            std::abs(hue - targetHue) >= (360 - hueTolerance);

            if (hueMatch) {
                if (x < minX) minX = x;
                if (x > maxX) maxX = x;
                if (y < minY) minY = y;
                if (y > maxY) maxY = y;
                found = true;
            }
        }
    }

    env->ReleaseByteArrayElements(rgbaBuffer, bufferPtr, JNI_ABORT);

    if (!found) return env->NewIntArray(0);

    // فلتر المساحة: إذا كان المربع صغير جداً (أقل من 2000 بكسل) تجاهله
    int area = (maxX - minX) * (maxY - minY);
    if (area < 2000) {
        return env->NewIntArray(0);
    }

    jintArray result = env->NewIntArray(4);
    jint fill[4] = {minX, minY, maxX, maxY};
    env->SetIntArrayRegion(result, 0, 4, fill);
    return result;
}
