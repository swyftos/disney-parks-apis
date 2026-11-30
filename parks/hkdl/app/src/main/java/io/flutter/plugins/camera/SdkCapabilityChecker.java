package io.flutter.plugins.camera;

import android.annotation.SuppressLint;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class SdkCapabilityChecker {

    @SuppressLint({"AnnotateVersionCheck"})
    public static int SDK_VERSION = Build.VERSION.SDK_INT;

    public static boolean supportsDistortionCorrection() {
        return SDK_VERSION >= 28;
    }

    public static boolean supportsEglRecordableAndroid() {
        return SDK_VERSION >= 26;
    }

    public static boolean supportsEncoderProfiles() {
        return SDK_VERSION >= 31;
    }

    public static boolean supportsSessionConfiguration() {
        return SDK_VERSION >= 28;
    }

    public static boolean supportsZoomRatio() {
        return SDK_VERSION >= 30;
    }
}
