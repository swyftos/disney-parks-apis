package com.disney.messaging.mobile.android.lib.location;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.location.Location;
import com.disney.messaging.mobile.android.lib.config.BeansContainer;
import com.disney.messaging.mobile.android.lib.config.ContextProvider;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;
import com.disney.messaging.mobile.android.lib.manager.Callback;
import com.disney.messaging.mobile.android.lib.util.LocationErrorInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class UMLocationManager {
    private static UMLocationManager INSTANCE;
    public Callback<Location> onScheduledLocationUpdate;
    private LocationErrorInjector locationErrorInjector = new LocationErrorInjector();
    private UMLocationTracker locationTracker = new UMLocationTracker(new ContextProvider(), BeansContainer.getInstance().getSettingsProvider(), this.locationErrorInjector);
    private boolean isFetchingLocation = false;

    private UMLocationManager() {
    }

    public static synchronized UMLocationManager sharedInstance() {
        try {
            if (INSTANCE == null) {
                INSTANCE = new UMLocationManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return INSTANCE;
    }

    public void configure() {
        scheduleJob(BeansContainer.getInstance().getSettingsProvider().getLocationServicesUpdateUMServerInterval());
    }

    private void scheduleJob(int i) {
        Context context = UmContextHolder.getContext();
        ((JobScheduler) context.getSystemService("jobscheduler")).schedule(new JobInfo.Builder(77, new ComponentName(context, (Class<?>) UMLocationUpdateJobService.class)).setRequiredNetworkType(1).setPeriodic(i * 1000).build());
    }

    public void startUpdatingLocation() {
        if (!BeansContainer.getInstance().getSettingsProvider().isLocationServiceEnabled() || this.isFetchingLocation) {
            return;
        }
        this.locationTracker.startFetchingLocation();
        this.isFetchingLocation = true;
    }

    public void stopUpdatingLocation() {
        if (BeansContainer.getInstance().getSettingsProvider().isLocationServiceEnabled() && this.isFetchingLocation) {
            this.locationTracker.stopFetchingLocation();
            this.isFetchingLocation = false;
        }
    }

    public Location getCurrentLocation() {
        return this.locationTracker.getCurrentLocation();
    }
}
