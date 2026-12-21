package com.disney.messaging.mobile.android.lib.hook;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.disney.messaging.mobile.android.lib.config.BeansContainer;
import com.disney.messaging.mobile.android.lib.config.SettingsProvider;
import com.disney.messaging.mobile.android.lib.location.UMLocationManager;
import com.disney.messaging.mobile.android.lib.util.UmLog;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UmActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private int startedActivitiesCount;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        UmLog.status("onActivityCreated: " + activity.getLocalClassName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.startedActivitiesCount == 0) {
            onApplicationGoingForeground();
        }
        this.startedActivitiesCount++;
        UmLog.status("onActivityStarted: " + activity.getLocalClassName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        UmLog.status("onActivityResumed: " + activity.getLocalClassName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        UmLog.status("onActivityPaused: " + activity.getLocalClassName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        UmLog.status("onActivitySaveInstanceState: " + activity.getLocalClassName(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        UmLog.status("onActivityStopped: " + activity.getLocalClassName(), new Object[0]);
        int i = this.startedActivitiesCount + (-1);
        this.startedActivitiesCount = i;
        if (i == 0) {
            onApplicationGoingBackground();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        UmLog.status("onActivityDestroyed: " + activity.getLocalClassName(), new Object[0]);
    }

    private void onApplicationGoingForeground() {
        UmLog.status("App going Foreground", new Object[0]);
        startSessionIfNeeded();
    }

    private void onApplicationGoingBackground() {
        UmLog.status("App going Background", new Object[0]);
        endSessionIfNeeded();
    }

    private void startSessionIfNeeded() {
        SettingsProvider settingsProvider = BeansContainer.getInstance().getSettingsProvider();
        if (!settingsProvider.isLocationServiceEnabled() || settingsProvider.isLocationServiceBackgroundUpdatesEnabled()) {
            return;
        }
        UMLocationManager.sharedInstance().startUpdatingLocation();
    }

    private void endSessionIfNeeded() {
        SettingsProvider settingsProvider = BeansContainer.getInstance().getSettingsProvider();
        if (!settingsProvider.isLocationServiceEnabled() || settingsProvider.isLocationServiceBackgroundUpdatesEnabled()) {
            return;
        }
        UMLocationManager.sharedInstance().stopUpdatingLocation();
    }
}
