package x7;

import e7.j0;
import e7.n0;
import e7.o0;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class j implements i {
    private final long[] a;
    private final long[] b;
    private final long c;
    private final long d;
    private final long e;
    private final int f;

    private j(long[] jArr, long[] jArr2, long j, long j2, long j3, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
    }

    public static j b(long j, long j2, j0.a aVar, e0 e0Var) {
        int iQ;
        e0Var.g0(6);
        int iZ = e0Var.z();
        long j3 = j2 + ((long) aVar.c);
        long jMax = ((long) iZ) + j3;
        int iZ2 = e0Var.z();
        if (iZ2 <= 0) {
            return null;
        }
        long jJ1 = t0.j1((((long) iZ2) * ((long) aVar.g)) - 1, aVar.d);
        int iY = e0Var.Y();
        int iY2 = e0Var.Y();
        int iY3 = e0Var.Y();
        e0Var.g0(2);
        int i = iY2;
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        int i2 = 0;
        long j4 = j2 + ((long) aVar.c);
        while (i2 < iY) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i2] = (((long) i2) * jJ1) / ((long) iY);
            jArr3[i2] = j4;
            if (iY3 == 1) {
                iQ = e0Var.Q();
            } else if (iY3 == 2) {
                iQ = e0Var.Y();
            } else if (iY3 == 3) {
                iQ = e0Var.T();
            } else {
                if (iY3 != 4) {
                    return null;
                }
                iQ = e0Var.U();
            }
            int i3 = i2;
            int i4 = i;
            j4 += ((long) iQ) * ((long) i4);
            i = i4;
            i2 = i3 + 1;
            iY = iY;
            jArr = jArr4;
            jArr2 = jArr3;
        }
        long[] jArr5 = jArr2;
        long[] jArr6 = jArr;
        if (j != -1 && j != jMax) {
            v.h("VbriSeeker", "VBRI data size mismatch: " + j + ", " + jMax);
        }
        if (jMax != j4) {
            v.h("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j4 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j4);
        }
        return new j(jArr6, jArr5, jJ1, j3, jMax, aVar.f);
    }

    @Override // x7.i
    public long a(long j) {
        return this.a[t0.h(this.b, j, true, true)];
    }

    @Override // e7.n0
    public n0.a c(long j) {
        int iH = t0.h(this.a, j, true, true);
        o0 o0Var = new o0(this.a[iH], this.b[iH]);
        if (o0Var.a >= j || iH == this.a.length - 1) {
            return new n0.a(o0Var);
        }
        int i = iH + 1;
        return new n0.a(o0Var, new o0(this.a[i], this.b[i]));
    }

    @Override // e7.n0
    public boolean d() {
        return true;
    }

    @Override // x7.i
    public long e() {
        return this.d;
    }

    @Override // x7.i
    public long g() {
        return this.e;
    }

    @Override // x7.i
    public int h() {
        return this.f;
    }

    @Override // e7.n0
    public long i() {
        return this.c;
    }
}
