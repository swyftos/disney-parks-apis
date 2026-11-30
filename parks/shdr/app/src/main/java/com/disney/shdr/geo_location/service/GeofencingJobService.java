package com.disney.shdr.geo_location.service;

import android.app.ActivityManager;
import android.app.job.JobParameters;
import android.app.job.JobService;
import com.disney.shdr.geo_location.manager.LocalNotificationHelper;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GeofencingJobService extends JobService {
    public boolean isServiceRunning(String str) {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) getApplicationContext().getSystemService(ActionFloatingViewItem.a)).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (it.next().service.getClassName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        LocalNotificationHelper.getInstance().sendLocalNotification(getApplicationContext(), "Location Job", "on start");
        GeofencingTask.start(getApplicationContext());
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        LocalNotificationHelper.getInstance().sendLocalNotification(getApplicationContext(), "Location Job", "on stop");
        return false;
    }
}
