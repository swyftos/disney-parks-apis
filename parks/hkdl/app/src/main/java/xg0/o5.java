package xg0;

import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract class o5 {
    public static boolean a() {
        String str;
        String str2 = Build.BRAND;
        if (str2 == null || (str = Build.MANUFACTURER) == null) {
            return false;
        }
        return str2.compareToIgnoreCase("Samsung") == 0 || str.compareToIgnoreCase("Samsung") == 0;
    }
}
