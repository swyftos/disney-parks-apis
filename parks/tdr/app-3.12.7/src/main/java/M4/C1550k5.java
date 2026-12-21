package M4;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: M4.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C1550k5 implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f8340h = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f8343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f8344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f8345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f8346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f8347g;

    private C1550k5(String str) {
        this.f8346f = 2147483647L;
        this.f8347g = -2147483648L;
        this.f8341a = str;
    }

    private final void a() {
        this.f8342b = 0;
        this.f8343c = 0.0d;
        this.f8344d = 0L;
        this.f8346f = 2147483647L;
        this.f8347g = -2147483648L;
    }

    public static C1550k5 k(String str) {
        K5.a();
        if (!K5.b()) {
            return C1536i5.f8309i;
        }
        Map map = f8340h;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new C1550k5("detectorTaskWithResource#run"));
        }
        return (C1550k5) map.get("detectorTaskWithResource#run");
    }

    public C1550k5 c() {
        this.f8344d = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.f8344d;
        if (j10 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        i(j10);
    }

    public void h(long j10) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j11 = this.f8345e;
        if (j11 != 0 && jElapsedRealtimeNanos - j11 >= 1000000) {
            a();
        }
        this.f8345e = jElapsedRealtimeNanos;
        this.f8342b++;
        this.f8343c += j10;
        this.f8346f = Math.min(this.f8346f, j10);
        this.f8347g = Math.max(this.f8347g, j10);
        if (this.f8342b % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.f8341a, Long.valueOf(j10), Integer.valueOf(this.f8342b), Long.valueOf(this.f8346f), Long.valueOf(this.f8347g), Integer.valueOf((int) (this.f8343c / ((double) this.f8342b))));
            K5.a();
        }
        if (this.f8342b % 500 == 0) {
            a();
        }
    }

    public void i(long j10) {
        h((SystemClock.elapsedRealtimeNanos() / 1000) - j10);
    }
}
