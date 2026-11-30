package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class j implements n0 {
    private final long a;
    private final long b;
    private final int c;
    private final long d;
    private final int e;
    private final long f;
    private final boolean g;
    private final boolean h;

    public j(long j, long j2, int i, int i2, boolean z) {
        this(j, j2, i, i2, z, true);
    }

    private long d(long j) {
        long j2 = (j * ((long) this.e)) / 8000000;
        int i = this.c;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.d;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.b + Math.max(jMin, 0L);
    }

    private static long f(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }

    @Override // j7.n0
    public boolean b() {
        return this.h;
    }

    public long e(long j) {
        return f(j, this.b, this.e);
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.f;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        if (this.d == -1 && !this.g) {
            return new n0.a(new o0(0L, this.b));
        }
        long jD = d(j);
        long jE = e(jD);
        o0 o0Var = new o0(jE, jD);
        if (this.d != -1 && jE < j) {
            int i = this.c;
            if (((long) i) + jD < this.a) {
                long j2 = jD + ((long) i);
                return new n0.a(o0Var, new o0(e(j2), j2));
            }
        }
        return new n0.a(o0Var);
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return this.d != -1 || this.g;
    }

    protected j(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            this.d = j - j2;
            this.f = f(j, j2, i);
        }
    }
}
