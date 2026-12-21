package androidx.test.espresso.util;

import androidx.test.runner.lifecycle.ActivityLifecycleMonitor;
import androidx.test.runner.lifecycle.Stage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ActivityLifecycles {
    public static boolean hasForegroundActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        return !activityLifecycleMonitor.getActivitiesInStage(Stage.RESUMED).isEmpty();
    }

    public static boolean hasTransitioningActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        return (activityLifecycleMonitor.getActivitiesInStage(Stage.RESTARTED).isEmpty() && activityLifecycleMonitor.getActivitiesInStage(Stage.STARTED).isEmpty() && activityLifecycleMonitor.getActivitiesInStage(Stage.PAUSED).isEmpty()) ? false : true;
    }

    public static boolean hasVisibleActivities(ActivityLifecycleMonitor activityLifecycleMonitor) {
        return hasForegroundActivities(activityLifecycleMonitor) || hasTransitioningActivities(activityLifecycleMonitor);
    }
}
