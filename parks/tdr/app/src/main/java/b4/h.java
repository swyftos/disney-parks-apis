package B4;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class h implements e {
    private static final h a = new h();

    private h() {
    }

    public static e d() {
        return a;
    }

    @Override // B4.e
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // B4.e
    public final long b() {
        return System.nanoTime();
    }

    @Override // B4.e
    public final long c() {
        return SystemClock.elapsedRealtime();
    }
}
