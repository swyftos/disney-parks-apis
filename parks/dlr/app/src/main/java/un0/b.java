package un0;

import android.os.SystemClock;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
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
