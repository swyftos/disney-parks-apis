package com.google.firebase;

import android.os.SystemClock;

/* JADX INFO: compiled from: StartupTime.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class k {
    public static k a(long j, long j2, long j3) {
        return new a(j, j2, j3);
    }

    public static k e() {
        return a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
