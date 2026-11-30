package com.newrelic.agent.android.unity;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class NewRelicUnity {
    static void handleUnityCrash(UnityException unityException) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), unityException);
        }
    }
}
