package p114x1;

import N0.C0574a;
import N0.G;
import p023e1.F;
import p023e1.J;
import p023e1.K;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f21360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f21361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f21362g;

    private j(long j5, int i5, long j6, int i6) {
        this(j5, i5, j6, i6, -1L, null);
    }

    public static j a(i iVar, long j5) {
        long[] jArr;
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j6 = iVar.f21352c;
        if (j6 == -1 || (jArr = iVar.f21355f) == null) {
            F.a aVar = iVar.f21350a;
            return new j(j5, aVar.f16989c, jA, aVar.f16992f);
        }
        F.a aVar2 = iVar.f21350a;
        return new j(j5, aVar2.f16989c, jA, aVar2.f16992f, j6, jArr);
    }

    private long b(int i5) {
        return (this.f21358c * ((long) i5)) / 100;
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        if (!i()) {
            return new J.a(new K(0L, this.f21356a + ((long) this.f21357b)));
        }
        long jP = G.p(j5, 0L, this.f21358c);
        double d5 = (jP * 100.0d) / this.f21358c;
        double d6 = 0.0d;
        if (d5 > 0.0d) {
            if (d5 >= 100.0d) {
                d6 = 256.0d;
            } else {
                int i5 = (int) d5;
                long[] jArr = (long[]) C0574a.i(this.f21362g);
                double d7 = jArr[i5];
                d6 = d7 + ((d5 - ((double) i5)) * ((i5 == 99 ? 256.0d : jArr[i5 + 1]) - d7));
            }
        }
        return new J.a(new K(jP, this.f21356a + G.p(Math.round((d6 / 256.0d) * this.f21360e), this.f21357b, this.f21360e - 1)));
    }

    @Override // p114x1.g
    public long g() {
        return this.f21361f;
    }

    @Override // p023e1.J
    public boolean i() {
        return this.f21362g != null;
    }

    @Override // p114x1.g
    public long j(long j5) {
        long j6 = j5 - this.f21356a;
        if (!i() || j6 <= this.f21357b) {
            return 0L;
        }
        long[] jArr = (long[]) C0574a.i(this.f21362g);
        double d5 = (j6 * 256.0d) / this.f21360e;
        int iG = G.g(jArr, (long) d5, true, true);
        long jB = b(iG);
        long j7 = jArr[iG];
        int i5 = iG + 1;
        long jB2 = b(i5);
        long j8 = iG == 99 ? 256L : jArr[i5];
        return jB + Math.round((j7 == j8 ? 0.0d : (d5 - j7) / (j8 - j7)) * (jB2 - jB));
    }

    @Override // p114x1.g
    public int l() {
        return this.f21359d;
    }

    @Override // p023e1.J
    public long m() {
        return this.f21358c;
    }

    private j(long j5, int i5, long j6, int i6, long j7, long[] jArr) {
        this.f21356a = j5;
        this.f21357b = i5;
        this.f21358c = j6;
        this.f21359d = i6;
        this.f21360e = j7;
        this.f21362g = jArr;
        this.f21361f = j7 != -1 ? j5 + j7 : -1L;
    }
}
