package c8;

import h6.c0;
import h6.q0;
import h6.t;
import j7.j0;
import j7.n0;
import j7.o0;

/* JADX INFO: loaded from: classes13.dex */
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

    public static j d(long j, long j2, j0.a aVar, c0 c0Var) {
        int iQ;
        c0Var.g0(6);
        int iZ = c0Var.z();
        long j3 = j2 + ((long) aVar.c);
        long jMax = ((long) iZ) + j3;
        int iZ2 = c0Var.z();
        if (iZ2 <= 0) {
            return null;
        }
        long jI1 = q0.i1((((long) iZ2) * ((long) aVar.g)) - 1, aVar.d);
        int iY = c0Var.Y();
        int iY2 = c0Var.Y();
        int iY3 = c0Var.Y();
        c0Var.g0(2);
        int i = iY2;
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        int i2 = 0;
        long j4 = j2 + ((long) aVar.c);
        while (i2 < iY) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i2] = (((long) i2) * jI1) / ((long) iY);
            jArr3[i2] = j4;
            if (iY3 == 1) {
                iQ = c0Var.Q();
            } else if (iY3 == 2) {
                iQ = c0Var.Y();
            } else if (iY3 == 3) {
                iQ = c0Var.T();
            } else {
                if (iY3 != 4) {
                    return null;
                }
                iQ = c0Var.U();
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
            t.h("VbriSeeker", "VBRI data size mismatch: " + j + ", " + jMax);
        }
        if (jMax != j4) {
            t.h("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j4 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j4);
        }
        return new j(jArr6, jArr5, jI1, j3, jMax, aVar.f);
    }

    @Override // c8.i
    public long a() {
        return this.d;
    }

    @Override // c8.i
    public int c() {
        return this.f;
    }

    @Override // c8.i
    public long getDataEndPosition() {
        return this.e;
    }

    @Override // j7.n0
    public long getDurationUs() {
        return this.c;
    }

    @Override // j7.n0
    public n0.a getSeekPoints(long j) {
        int iH = q0.h(this.a, j, true, true);
        o0 o0Var = new o0(this.a[iH], this.b[iH]);
        if (o0Var.a >= j || iH == this.a.length - 1) {
            return new n0.a(o0Var);
        }
        int i = iH + 1;
        return new n0.a(o0Var, new o0(this.a[i], this.b[i]));
    }

    @Override // c8.i
    public long getTimeUs(long j) {
        return this.a[q0.h(this.b, j, true, true)];
    }

    @Override // j7.n0
    public boolean isSeekable() {
        return true;
    }
}
