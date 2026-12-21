package p289w1;

import M0.C1466a;
import M0.G;
import p042d1.F;
import p042d1.J;
import p042d1.K;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f57932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f57936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f57937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f57938g;

    private j(long j10, int i10, long j11, int i11) {
        this(j10, i10, j11, i11, -1L, null);
    }

    public static j a(i iVar, long j10) {
        long[] jArr;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j11 = iVar.f57928c;
        if (j11 == -1 || (jArr = iVar.f57931f) == null) {
            F.a aVar = iVar.f57926a;
            return new j(j10, aVar.f32496c, jA, aVar.f32499f);
        }
        F.a aVar2 = iVar.f57926a;
        return new j(j10, aVar2.f32496c, jA, aVar2.f32499f, j11, jArr);
    }

    private long b(int i10) {
        return (this.f57934c * ((long) i10)) / 100;
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        if (!g()) {
            return new J.a(new K(0L, this.f57932a + ((long) this.f57933b)));
        }
        long jP = G.p(j10, 0L, this.f57934c);
        double d10 = (jP * 100.0d) / this.f57934c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) C1466a.i(this.f57938g);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new J.a(new K(jP, this.f57932a + G.p(Math.round((d11 / 256.0d) * this.f57936e), this.f57933b, this.f57936e - 1)));
    }

    @Override // p289w1.g
    public long f() {
        return this.f57937f;
    }

    @Override // p042d1.J
    public boolean g() {
        return this.f57938g != null;
    }

    @Override // p289w1.g
    public long h(long j10) {
        long j11 = j10 - this.f57932a;
        if (!g() || j11 <= this.f57933b) {
            return 0L;
        }
        long[] jArr = (long[]) C1466a.i(this.f57938g);
        double d10 = (j11 * 256.0d) / this.f57936e;
        int iG = G.g(jArr, (long) d10, true, true);
        long jB = b(iG);
        long j12 = jArr[iG];
        int i10 = iG + 1;
        long jB2 = b(i10);
        long j13 = iG == 99 ? 256L : jArr[i10];
        return jB + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jB2 - jB));
    }

    @Override // p289w1.g
    public int l() {
        return this.f57935d;
    }

    @Override // p042d1.J
    public long m() {
        return this.f57934c;
    }

    private j(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f57932a = j10;
        this.f57933b = i10;
        this.f57934c = j11;
        this.f57935d = i11;
        this.f57936e = j12;
        this.f57938g = jArr;
        this.f57937f = j12 != -1 ? j10 + j12 : -1L;
    }
}
