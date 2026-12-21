package A4;

import android.os.SystemClock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class g implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f166a = new g();

    private g() {
    }

    public static d d() {
        return f166a;
    }

    @Override // A4.d
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // A4.d
    public final long b() {
        return System.nanoTime();
    }

    @Override // A4.d
    public final long c() {
        return SystemClock.elapsedRealtime();
    }
}
