package ec0;

import android.os.SystemClock;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class l {
    public static l a(long j, long j2, long j3) {
        return new a(j, j2, j3);
    }

    public static l e() {
        return a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long b();

    public abstract long c();

    public abstract long d();
}
