package lh0;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p5 {
    public static boolean a() {
        String str;
        String str2 = Build.BRAND;
        if (str2 == null || (str = Build.MANUFACTURER) == null) {
            return false;
        }
        return str2.compareToIgnoreCase("Samsung") == 0 || str.compareToIgnoreCase("Samsung") == 0;
    }
}
