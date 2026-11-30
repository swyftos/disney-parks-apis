package com.akamai.botman;

import android.annotation.SuppressLint;
import android.app.Application;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"Registered"})
public class CYFMonitor {

    public interface ChallengeActionCallback {
    }

    public static synchronized String getSensorData() {
        return com.cyberfend.cyfsecurity.CYFMonitor.getSensorData();
    }

    public static synchronized void initializeSDK(Application application, String str) {
        com.cyberfend.cyfsecurity.CYFMonitor.initializeSDK(application, str);
    }
}
