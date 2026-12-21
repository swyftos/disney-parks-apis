package p289w1;

import M0.G;
import M0.m;
import M0.v;
import p042d1.F;
import p042d1.J;
import p042d1.K;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f57921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f57922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f57924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57925e;

    private h(long[] jArr, long[] jArr2, long j10, long j11, int i10) {
        this.f57921a = jArr;
        this.f57922b = jArr2;
        this.f57923c = j10;
        this.f57924d = j11;
        this.f57925e = i10;
    }

    public static h a(long j10, long j11, F.a aVar, v vVar) {
        int iH;
        v vVar2 = vVar;
        vVar2.V(10);
        int iQ = vVar2.q();
        h hVar = null;
        if (iQ <= 0) {
            return null;
        }
        int i10 = aVar.f32497d;
        long jU0 = G.U0(iQ, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iN = vVar2.N();
        int iN2 = vVar2.N();
        int iN3 = vVar2.N();
        vVar2.V(2);
        long j12 = j11 + ((long) aVar.f32496c);
        long[] jArr = new long[iN];
        long[] jArr2 = new long[iN];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iN) {
            h hVar2 = hVar;
            int i12 = iN2;
            long j14 = j12;
            jArr[i11] = (((long) i11) * jU0) / ((long) iN);
            jArr2[i11] = Math.max(j13, j14);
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
            j13 += ((long) iH) * ((long) i12);
            i11++;
            vVar2 = vVar;
            j12 = j14;
            iN2 = i12;
            hVar = hVar2;
            iN = iN;
        }
        if (j10 != -1 && j10 != j13) {
            m.h("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new h(jArr, jArr2, jU0, j13, aVar.f32499f);
    }

    @Override // p042d1.J
    public J.a d(long j10) {
        int iG = G.g(this.f57921a, j10, true, true);
        K k10 = new K(this.f57921a[iG], this.f57922b[iG]);
        if (k10.f32507a >= j10 || iG == this.f57921a.length - 1) {
            return new J.a(k10);
        }
        int i10 = iG + 1;
        return new J.a(k10, new K(this.f57921a[i10], this.f57922b[i10]));
    }

    @Override // p289w1.g
    public long f() {
        return this.f57924d;
    }

    @Override // p042d1.J
    public boolean g() {
        return true;
    }

    @Override // p289w1.g
    public long h(long j10) {
        return this.f57921a[G.g(this.f57922b, j10, true, true)];
    }

    @Override // p289w1.g
    public int l() {
        return this.f57925e;
    }

    @Override // p042d1.J
    public long m() {
        return this.f57923c;
    }
}
