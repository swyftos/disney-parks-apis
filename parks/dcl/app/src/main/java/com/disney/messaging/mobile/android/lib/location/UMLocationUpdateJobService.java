package com.disney.messaging.mobile.android.lib.location;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.disney.messaging.mobile.android.lib.hook.UmContextHolder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class UMLocationUpdateJobService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        UmContextHolder.setContext(this);
        if (UMLocationManager.sharedInstance().onScheduledLocationUpdate == null) {
            return false;
        }
        UMLocationManager.sharedInstance().onScheduledLocationUpdate.onSuccess(UMLocationManager.sharedInstance().getCurrentLocation());
        return false;
    }
}
