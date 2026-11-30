package com.disney.wdpro.support.util;

import android.app.Activity;
import android.os.Build;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class AndroidVersionUtil {
    public static int getNavigationBarHeightByInsets(Activity activity) {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(activity.getWindow().getDecorView());
        if (rootWindowInsets != null) {
            return rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
        }
        return 0;
    }

    public static int getStatusBarHeightByInsets(Activity activity) {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(activity.getWindow().getDecorView());
        if (rootWindowInsets != null) {
            return rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars()).top;
        }
        return 0;
    }

    public static boolean isLollipopOrAbove() {
        return true;
    }

    public static boolean isNougatOrAbove() {
        return true;
    }

    public static boolean isTiramisuOrAbove() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean isVanillaIceCreamOrAbove() {
        return Build.VERSION.SDK_INT >= 35;
    }
}
