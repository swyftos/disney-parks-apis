package ko0;

import android.os.SystemClock;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class g {
    private final int b;
    private int c;
    private final Object a = new Object();
    private long d = Long.MIN_VALUE;

    public g(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Expect sample rate to be > 0 sample(s) per second");
        }
        this.b = i;
    }

    public boolean a() {
        synchronized (this.a) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.d + 1000 <= jElapsedRealtime) {
                    this.c = 1;
                    this.d = jElapsedRealtime;
                    return true;
                }
                int i = this.c;
                if (i >= this.b) {
                    return false;
                }
                this.c = i + 1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
