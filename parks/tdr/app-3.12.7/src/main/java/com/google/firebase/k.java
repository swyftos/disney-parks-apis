package com.google.firebase;

import android.os.SystemClock;

/* JADX INFO: compiled from: StartupTime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class k {
    public static k a(long j10, long j11, long j12) {
        return new a(j10, j11, j12);
    }

    public static k e() {
        return a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
