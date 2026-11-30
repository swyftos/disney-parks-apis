package org.chromium.base;

import android.os.Build;
import android.text.TextUtils;
import internal.org.jni_zero.CalledByNative;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class AndroidInfo {

    interface a {
        void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, boolean z, String str14);
    }

    private AndroidInfo() {
    }

    public static IAndroidInfo a() {
        IAndroidInfo iAndroidInfo = new IAndroidInfo();
        iAndroidInfo.a = c();
        iAndroidInfo.b = b();
        iAndroidInfo.c = Build.ID;
        iAndroidInfo.d = Build.BOARD;
        iAndroidInfo.e = Build.BRAND;
        iAndroidInfo.f = Build.TYPE;
        iAndroidInfo.g = Build.VERSION.CODENAME;
        iAndroidInfo.h = Build.DEVICE;
        iAndroidInfo.i = Build.HARDWARE;
        iAndroidInfo.j = d();
        iAndroidInfo.k = Build.MANUFACTURER;
        iAndroidInfo.l = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        iAndroidInfo.m = i;
        iAndroidInfo.n = Build.VERSION.SECURITY_PATCH;
        iAndroidInfo.o = i >= 31 ? androidx.camera.camera2.internal.compat.quirk.b.a() : "";
        iAndroidInfo.p = Build.VERSION.INCREMENTAL;
        return iAndroidInfo;
    }

    public static String b() {
        String str = Build.FINGERPRINT;
        return str.substring(0, Math.min(str.length(), 128));
    }

    public static String c() {
        return TextUtils.join(", ", Build.SUPPORTED_ABIS);
    }

    public static boolean d() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }

    public static void e(IAndroidInfo iAndroidInfo) {
        org.chromium.base.a.b().a(iAndroidInfo.e, iAndroidInfo.h, iAndroidInfo.c, iAndroidInfo.k, iAndroidInfo.l, iAndroidInfo.f, iAndroidInfo.d, iAndroidInfo.b, iAndroidInfo.p, iAndroidInfo.i, iAndroidInfo.g, iAndroidInfo.o, iAndroidInfo.a, iAndroidInfo.m, iAndroidInfo.j, iAndroidInfo.n);
    }

    @CalledByNative
    private static void nativeReadyForFields() {
        e(a());
    }
}
