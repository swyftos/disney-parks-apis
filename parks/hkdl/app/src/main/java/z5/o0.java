package z5;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f24862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f24864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Long> f24865d = new ThreadLocal<>();

    public o0(long j6) {
        i(j6);
    }

    public static long h(long j6) {
        return t0.k1(j6, 1000000L, 90000L);
    }

    public static long k(long j6) {
        return t0.k1(j6, 90000L, 1000000L);
    }

    public static long l(long j6) {
        return k(j6) % 8589934592L;
    }

    public synchronized long a(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long jLongValue = this.f24862a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) com.google.common.base.p.s(this.f24865d.get())).longValue();
                }
                this.f24863b = jLongValue - j6;
                notifyAll();
            }
            this.f24864c = j6;
            return j6 + this.f24863b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j7 = this.f24864c;
            if (j7 != -9223372036854775807L) {
                long jK = k(j7);
                long j8 = (4294967296L + jK) / 8589934592L;
                long j9 = ((j8 - 1) * 8589934592L) + j6;
                j6 += j8 * 8589934592L;
                if (Math.abs(j9 - jK) < Math.abs(j6 - jK)) {
                    j6 = j9;
                }
            }
            return a(h(j6));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j6) {
        if (j6 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j7 = this.f24864c;
            if (j7 != -9223372036854775807L) {
                long jK = k(j7);
                long j8 = jK / 8589934592L;
                long j9 = (j8 * 8589934592L) + j6;
                j6 += (j8 + 1) * 8589934592L;
                if (j9 >= jK) {
                    j6 = j9;
                }
            }
            return a(h(j6));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j6;
        j6 = this.f24862a;
        if (j6 == Long.MAX_VALUE || j6 == 9223372036854775806L) {
            j6 = -9223372036854775807L;
        }
        return j6;
    }

    public synchronized long e() {
        long j6;
        try {
            j6 = this.f24864c;
        } catch (Throwable th) {
            throw th;
        }
        return j6 != -9223372036854775807L ? j6 + this.f24863b : d();
    }

    public synchronized long f() {
        return this.f24863b;
    }

    public synchronized boolean g() {
        return this.f24863b != -9223372036854775807L;
    }

    public synchronized void i(long j6) {
        this.f24862a = j6;
        this.f24863b = j6 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f24864c = -9223372036854775807L;
    }

    public synchronized void j(boolean z6, long j6, long j7) throws InterruptedException, TimeoutException {
        try {
            com.google.common.base.p.y(this.f24862a == 9223372036854775806L);
            if (g()) {
                return;
            }
            if (z6) {
                this.f24865d.set(Long.valueOf(j6));
            } else {
                long jElapsedRealtime = 0;
                long j8 = j7;
                while (!g()) {
                    if (j7 == 0) {
                        wait();
                    } else {
                        com.google.common.base.p.y(j8 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j8);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j7 && !g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j7 + " milliseconds");
                        }
                        j8 = j7 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
