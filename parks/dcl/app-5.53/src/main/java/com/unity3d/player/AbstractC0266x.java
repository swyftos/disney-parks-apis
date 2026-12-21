package com.unity3d.player;

import android.app.Activity;
import android.content.pm.ApplicationInfo;

/* JADX INFO: renamed from: com.unity3d.player.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
abstract class AbstractC0266x {
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static void a(Activity activity) {
        int i;
        boolean z;
        if (activity == null || activity.getWindow() == null || !PlatformSupport.PIE_SUPPORT) {
            return;
        }
        if (PlatformSupport.VANILLA_ICE_CREAM_SUPPORT) {
            i = 3;
        } else {
            i = 0;
            i = 0;
            i = 0;
            if (PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
                try {
                    ApplicationInfo applicationInfo = activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128);
                    z = applicationInfo != null ? applicationInfo.metaData.getBoolean("unity.render-outside-safearea") : false;
                } catch (Exception unused) {
                }
                if (z) {
                    i = 3;
                }
            } else {
                try {
                    ApplicationInfo applicationInfo2 = activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128);
                    if (applicationInfo2 != null) {
                        i = applicationInfo2.metaData.getBoolean("unity.render-outside-safearea");
                    }
                } catch (Exception unused2) {
                }
            }
        }
        activity.getWindow().getAttributes().layoutInDisplayCutoutMode = i;
    }
}
