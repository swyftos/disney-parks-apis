package androidx.core.app;

import android.app.ActivityManager;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class ActivityManagerCompat {
    private ActivityManagerCompat() {
    }

    @Deprecated
    public static boolean isLowRamDevice(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
