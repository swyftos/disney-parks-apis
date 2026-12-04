package N4;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: N4.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0591k5 implements Closeable {
    private static final Map h = new HashMap();
    private final String a;
    private int b;
    private double c;
    private long d;
    private long e;
    private long f;
    private long g;

    private C0591k5(String str) {
        this.f = 2147483647L;
        this.g = -2147483648L;
        this.a = str;
    }

    private final void a() {
        this.b = 0;
        this.c = 0.0d;
        this.d = 0L;
        this.f = 2147483647L;
        this.g = -2147483648L;
    }

    public static C0591k5 k(String str) {
        K5.a();
        if (!K5.b()) {
            return C0577i5.i;
        }
        Map map = h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new C0591k5("detectorTaskWithResource#run"));
        }
        return (C0591k5) map.get("detectorTaskWithResource#run");
    }

    public C0591k5 c() {
        this.d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.d;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        i(j);
    }

    public void h(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.e;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            a();
        }
        this.e = jElapsedRealtimeNanos;
        this.b++;
        this.c += j;
        this.f = Math.min(this.f, j);
        this.g = Math.max(this.g, j);
        if (this.b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.a, Long.valueOf(j), Integer.valueOf(this.b), Long.valueOf(this.f), Long.valueOf(this.g), Integer.valueOf((int) (this.c / ((double) this.b))));
            K5.a();
        }
        if (this.b % 500 == 0) {
            a();
        }
    }

    public void i(long j) {
        h((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }
}
