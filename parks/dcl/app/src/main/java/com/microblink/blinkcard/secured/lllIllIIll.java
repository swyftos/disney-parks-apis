package com.microblink.blinkcard.secured;

import android.os.Build;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class lllIllIIll {
    public static boolean llIIlIlIIl() {
        String str;
        String str2 = Build.BRAND;
        if (str2 == null || (str = Build.MANUFACTURER) == null) {
            return false;
        }
        return str2.compareToIgnoreCase("Samsung") == 0 || str.compareToIgnoreCase("Samsung") == 0;
    }
}
