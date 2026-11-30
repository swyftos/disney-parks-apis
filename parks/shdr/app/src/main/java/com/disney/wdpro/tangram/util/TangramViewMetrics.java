package com.disney.wdpro.tangram.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class TangramViewMetrics {
    private static float mDensity = -1.0f;
    private static int mScreenHeight = 0;
    private static int mScreenWidth = 0;
    private static int mUedScreen = 750;

    public static void initWith(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        mDensity = displayMetrics.density;
        int i = resources.getConfiguration().orientation;
        mScreenWidth = i == 1 ? displayMetrics.widthPixels : displayMetrics.heightPixels;
        mScreenHeight = i == 1 ? displayMetrics.heightPixels : displayMetrics.widthPixels;
    }

    public static float screenDensity() {
        return mDensity;
    }

    public static int screenHeight() {
        return mScreenHeight;
    }

    public static int screenWidth() {
        return mScreenWidth;
    }

    public static void setUedScreenWidth(int i) {
        mUedScreen = i;
    }

    public static int uedScreenWidth() {
        return mUedScreen;
    }
}
