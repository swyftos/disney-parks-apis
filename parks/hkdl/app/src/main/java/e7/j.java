package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    private long b(long j) {
        long j2 = (j * ((long) this.e)) / 8000000;
        int i = this.c;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.d;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.b + Math.max(jMin, 0L);
    }

    private static long k(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }

    @Override // e7.n0
    public n0.a c(long j) {
        if (this.d == -1 && !this.g) {
            return new n0.a(new o0(0L, this.b));
        }
        long jB = b(j);
        long j2 = j(jB);
        o0 o0Var = new o0(j2, jB);
        if (this.d != -1 && j2 < j) {
            int i = this.c;
            if (((long) i) + jB < this.a) {
                long j3 = jB + ((long) i);
                return new n0.a(o0Var, new o0(j(j3), j3));
            }
        }
        return new n0.a(o0Var);
    }

    @Override // e7.n0
    public boolean d() {
        return this.d != -1 || this.g;
    }

    @Override // e7.n0
    public boolean f() {
        return this.h;
    }

    @Override // e7.n0
    public long i() {
        return this.f;
    }

    public long j(long j) {
        return k(j, this.b, this.e);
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
            this.f = k(j, j2, i);
        }
    }
}
