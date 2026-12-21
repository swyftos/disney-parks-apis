package Lb;

import android.os.SystemClock;

/* JADX INFO: compiled from: DetectionTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f7317b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7318a = 0;

    private b() {
    }

    public static b a() {
        return f7317b;
    }

    public long b() {
        return this.f7318a;
    }

    public void c() {
        this.f7318a = SystemClock.elapsedRealtime();
    }
}
