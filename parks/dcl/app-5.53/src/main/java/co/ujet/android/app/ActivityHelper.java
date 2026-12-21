package co.ujet.android.app;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class ActivityHelper {
    public static void a(Activity activity) {
        activity.finishAndRemoveTask();
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        activity.getWindow().addFlags(2621441);
        activity.setShowWhenLocked(true);
        activity.setTurnScreenOn(true);
    }

    public static void a(Activity activity, int i) {
        activity.getWindow().setStatusBarColor(i);
    }
}
