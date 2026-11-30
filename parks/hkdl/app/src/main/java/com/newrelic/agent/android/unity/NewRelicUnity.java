package com.newrelic.agent.android.unity;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class NewRelicUnity {
    static void handleUnityCrash(UnityException unityException) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), unityException);
        }
    }
}
