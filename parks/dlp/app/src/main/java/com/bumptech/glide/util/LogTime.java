package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.SystemClock;
import androidx.work.impl.WorkDatabaseVersions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class LogTime {
    private static final double MILLIS_MULTIPLIER = 1.0d / Math.pow(10.0d, 6.0d);

    @TargetApi(WorkDatabaseVersions.VERSION_17)
    public static long getLogTime() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public static double getElapsedMillis(long j) {
        return (getLogTime() - j) * MILLIS_MULTIPLIER;
    }
}
