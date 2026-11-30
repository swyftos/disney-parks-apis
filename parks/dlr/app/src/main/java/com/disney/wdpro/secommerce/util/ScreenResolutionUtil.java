package com.disney.wdpro.secommerce.util;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class ScreenResolutionUtil {
    public static final String HDPI = "hdpi";
    public static final String MDPI = "mdpi";
    public static final String XHDPI = "xhdpi";
    public static final String XXHDPI = "xxhdpi";

    public static String getScreenResolution(Context context) {
        int i = context.getResources().getDisplayMetrics().densityDpi;
        if (i == 160) {
            return MDPI;
        }
        if (i != 240) {
            return i != 480 ? XHDPI : XXHDPI;
        }
        return HDPI;
    }
}
