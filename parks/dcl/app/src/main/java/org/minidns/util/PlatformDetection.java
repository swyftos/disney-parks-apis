package org.minidns.util;

/* JADX INFO: loaded from: classes3.dex */
public class PlatformDetection {

    /* JADX INFO: renamed from: android, reason: collision with root package name */
    private static Boolean f4681android;

    public static boolean isAndroid() {
        if (f4681android == null) {
            try {
                Class.forName("android.Manifest");
                f4681android = Boolean.TRUE;
            } catch (Exception unused) {
                f4681android = Boolean.FALSE;
            }
        }
        return f4681android.booleanValue();
    }
}
