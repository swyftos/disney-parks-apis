package M0;

/* JADX INFO: compiled from: TimestampAdjuster.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f7394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Long> f7397d = new ThreadLocal<>();

    public B(long j10) {
        i(j10);
    }

    public static long h(long j10) {
        return (j10 * 1000000) / 90000;
    }

    public static long j(long j10) {
        return (j10 * 90000) / 1000000;
    }

    public synchronized long a(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            if (!g()) {
                long jLongValue = this.f7394a;
                if (jLongValue == 9223372036854775806L) {
                    jLongValue = ((Long) C1466a.e(this.f7397d.get())).longValue();
                }
                this.f7395b = jLongValue - j10;
                notifyAll();
            }
            this.f7396c = j10;
            return j10 + this.f7395b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f7396c;
            if (j11 != -9223372036854775807L) {
                long j12 = j(j11);
                long j13 = (4294967296L + j12) / 8589934592L;
                long j14 = ((j13 - 1) * 8589934592L) + j10;
                j10 += j13 * 8589934592L;
                if (Math.abs(j14 - j12) < Math.abs(j10 - j12)) {
                    j10 = j14;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j10) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j11 = this.f7396c;
            if (j11 != -9223372036854775807L) {
                long j12 = j(j11);
                long j13 = j12 / 8589934592L;
                long j14 = (j13 * 8589934592L) + j10;
                j10 += (j13 + 1) * 8589934592L;
                if (j14 >= j12) {
                    j10 = j14;
                }
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j10;
        j10 = this.f7394a;
        if (j10 == Long.MAX_VALUE || j10 == 9223372036854775806L) {
            j10 = -9223372036854775807L;
        }
        return j10;
    }

    public synchronized long e() {
        long j10;
        try {
            j10 = this.f7396c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != -9223372036854775807L ? j10 + this.f7395b : d();
    }

    public synchronized long f() {
        return this.f7395b;
    }

    public synchronized boolean g() {
        return this.f7395b != -9223372036854775807L;
    }

    public synchronized void i(long j10) {
        this.f7394a = j10;
        this.f7395b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f7396c = -9223372036854775807L;
    }
}
