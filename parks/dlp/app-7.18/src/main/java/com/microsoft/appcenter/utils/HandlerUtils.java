package com.microsoft.appcenter.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public class HandlerUtils {
    static final Handler sMainHandler = new Handler(Looper.getMainLooper());

    public static void runOnUiThread(Runnable runnable) {
        Thread threadCurrentThread = Thread.currentThread();
        Handler handler = sMainHandler;
        if (threadCurrentThread == handler.getLooper().getThread()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static Handler getMainHandler() {
        return sMainHandler;
    }
}
