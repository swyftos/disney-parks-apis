package Lb;

import android.os.SystemClock;

/* JADX INFO: compiled from: DetectionTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class b {
    private static final b b = new b();
    private long a = 0;

    private b() {
    }

    public static b a() {
        return b;
    }

    public long b() {
        return this.a;
    }

    public void c() {
        this.a = SystemClock.elapsedRealtime();
    }
}
