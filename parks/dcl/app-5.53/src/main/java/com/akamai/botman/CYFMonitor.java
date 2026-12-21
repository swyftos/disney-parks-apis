package com.akamai.botman;

import android.annotation.SuppressLint;
import android.app.Application;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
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
