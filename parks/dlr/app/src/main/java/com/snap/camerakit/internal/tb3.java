package com.snap.camerakit.internal;

import android.content.Context;
import android.opengl.EGL14;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class tb3 {
    public static boolean a() {
        String strEglQueryString;
        return up3.a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    public static boolean b(Context context) {
        String strEglQueryString;
        int i = up3.a;
        if (i < 24) {
            return false;
        }
        if (i >= 26 || !("samsung".equals(up3.c) || "XT1650".equals(up3.d))) {
            return (i >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }
}
