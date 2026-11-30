package com.disney.wdpro.media_player_lib.utils;

import android.app.Activity;
import android.content.Context;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import android.view.WindowManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class CutoutUtil {
    public static void adaptCutoutAboveAndroidP(Context context, boolean z) {
        Activity activityScanForActivity = PlayerUtils.scanForActivity(context);
        if (activityScanForActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = activityScanForActivity.getWindow().getAttributes();
        if (z) {
            attributes.layoutInDisplayCutoutMode = 1;
        } else {
            attributes.layoutInDisplayCutoutMode = 0;
        }
        activityScanForActivity.getWindow().setAttributes(attributes);
    }

    public static boolean allowDisplayToCutout(Activity activity) {
        DisplayCutout displayCutout;
        WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        return (rootWindowInsets == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || displayCutout.getBoundingRects().size() <= 0) ? false : true;
    }
}
