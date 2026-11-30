package com.snap.camerakit.internal;

import android.os.Build;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class mf1 {
    public static final boolean a;

    static {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = Build.BRAND;
        boolean z = false;
        if ((str7 != null && rn.r(str7, "generic", false) && (str6 = Build.DEVICE) != null && rn.r(str6, "generic", false)) || (((str = Build.FINGERPRINT) != null && rn.r(str, "generic", false)) || ((str != null && rn.r(str, "unknown", false)) || (((str2 = Build.HARDWARE) != null && rn.n(str2, "goldfish")) || ((str2 != null && rn.n(str2, "ranchu")) || (((str3 = Build.MODEL) != null && rn.n(str3, "google_sdk")) || ((str3 != null && rn.n(str3, "Emulator")) || ((str3 != null && rn.n(str3, "Android SDK built for x86")) || (((str4 = Build.MANUFACTURER) != null && rn.n(str4, "Genymotion")) || (((str5 = Build.PRODUCT) != null && rn.n(str5, "sdk_google")) || ((str5 != null && rn.n(str5, "google_sdk")) || ((str5 != null && rn.n(str5, "sdk")) || ((str5 != null && rn.n(str5, "sdk_x86")) || ((str5 != null && rn.n(str5, "sdk_gphone64_arm64")) || ((str5 != null && rn.n(str5, "sdk_gphone64_x86_64")) || ((str5 != null && rn.n(str5, "vbox86p")) || ((str5 != null && rn.n(str5, "emulator")) || (str5 != null && rn.n(str5, "simulator"))))))))))))))))))) {
            z = true;
        }
        a = z;
    }
}
