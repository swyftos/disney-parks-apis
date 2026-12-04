package com.urbanairship;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.urbanairship.util.AirshipHandlerThread;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public class AirshipLoopers {
    private static Looper backgroundLooper;

    @NonNull
    public static Looper getBackgroundLooper() {
        if (backgroundLooper == null) {
            synchronized (AirshipLoopers.class) {
                try {
                    if (backgroundLooper == null) {
                        AirshipHandlerThread airshipHandlerThread = new AirshipHandlerThread("background");
                        airshipHandlerThread.start();
                        backgroundLooper = airshipHandlerThread.getLooper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return backgroundLooper;
    }
}
