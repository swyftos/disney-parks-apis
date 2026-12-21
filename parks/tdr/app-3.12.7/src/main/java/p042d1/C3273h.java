package p042d1;

/* JADX INFO: renamed from: d1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C3273h implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f32618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f32620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f32621g;

    public C3273h(long j10, long j11, int i10, int i11, boolean z10) {
        this.f32615a = j10;
        this.f32616b = j11;
        this.f32617c = i11 == -1 ? 1 : i11;
        this.f32619e = i10;
        this.f32621g = z10;
        if (j10 == -1) {
            this.f32618d = -1L;
            this.f32620f = -9223372036854775807L;
        } else {
            this.f32618d = j10 - j11;
            this.f32620f = c(j10, j11, i10);
        }
    }

    private long a(long j10) {
        long j11 = (j10 * ((long) this.f32619e)) / 8000000;
        int i10 = this.f32617c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f32618d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f32616b + Math.max(jMin, 0L);
    }

    private static long c(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public long b(long j10) {
        return c(j10, this.f32616b, this.f32619e);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        if (this.f32618d == -1 && !this.f32621g) {
            return new J.a(new K(0L, this.f32616b));
        }
        long jA = a(j10);
        long jB = b(jA);
        K k10 = new K(jB, jA);
        if (this.f32618d != -1 && jB < j10) {
            int i10 = this.f32617c;
            if (((long) i10) + jA < this.f32615a) {
                long j11 = jA + ((long) i10);
                return new J.a(k10, new K(b(j11), j11));
            }
        }
        return new J.a(k10);
    }

    @Override // p042d1.J
    public boolean g() {
        return this.f32618d != -1 || this.f32621g;
    }

    @Override // p042d1.J
    public long m() {
        return this.f32620f;
    }
}
