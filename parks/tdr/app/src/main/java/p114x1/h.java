package p114x1;

import N0.G;
import N0.m;
import N0.v;
import p023e1.F;
import p023e1.J;
import p023e1.K;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f21345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f21346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f21348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21349e;

    private h(long[] jArr, long[] jArr2, long j5, long j6, int i5) {
        this.f21345a = jArr;
        this.f21346b = jArr2;
        this.f21347c = j5;
        this.f21348d = j6;
        this.f21349e = i5;
    }

    public static h a(long j5, long j6, F.a aVar, v vVar) {
        int iH;
        v vVar2 = vVar;
        vVar2.V(10);
        int iQ = vVar2.q();
        h hVar = null;
        if (iQ <= 0) {
            return null;
        }
        int i5 = aVar.f16990d;
        long jU0 = G.U0(iQ, ((long) (i5 >= 32000 ? 1152 : 576)) * 1000000, i5);
        int iN = vVar2.N();
        int iN2 = vVar2.N();
        int iN3 = vVar2.N();
        vVar2.V(2);
        long j7 = j6 + ((long) aVar.f16989c);
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        int i6 = 0;
        long j8 = j6;
        while (i6 < iN) {
            h hVar2 = hVar;
            int i7 = iN2;
            long j9 = j7;
            jArr[i6] = (((long) i6) * jU0) / ((long) iN);
            jArr2[i6] = Math.max(j8, j9);
            if (iN3 == 1) {
                iH = vVar2.H();
            } else if (iN3 == 2) {
                iH = vVar2.N();
            } else if (iN3 == 3) {
                iH = vVar2.K();
            } else {
                if (iN3 != 4) {
                    return hVar2;
                }
                iH = vVar2.L();
            }
            j8 += ((long) iH) * ((long) i7);
            i6++;
            vVar2 = vVar;
            j7 = j9;
            iN2 = i7;
            hVar = hVar2;
            iN = iN;
        }
        if (j5 != -1 && j5 != j8) {
            m.h("VbriSeeker", "VBRI data size mismatch: " + j5 + ", " + j8);
        }
        return new h(jArr, jArr2, jU0, j8, aVar.f16992f);
    }

    @Override // p023e1.J
    public J.a d(long j5) {
        int iG = G.g(this.f21345a, j5, true, true);
        K k5 = new K(this.f21345a[iG], this.f21346b[iG]);
        if (k5.f17000a >= j5 || iG == this.f21345a.length - 1) {
            return new J.a(k5);
        }
        int i5 = iG + 1;
        return new J.a(k5, new K(this.f21345a[i5], this.f21346b[i5]));
    }

    @Override // p114x1.g
    public long g() {
        return this.f21348d;
    }

    @Override // p023e1.J
    public boolean i() {
        return true;
    }

    @Override // p114x1.g
    public long j(long j5) {
        return this.f21345a[G.g(this.f21346b, j5, true, true)];
    }

    @Override // p114x1.g
    public int l() {
        return this.f21349e;
    }

    @Override // p023e1.J
    public long m() {
        return this.f21347c;
    }
}
