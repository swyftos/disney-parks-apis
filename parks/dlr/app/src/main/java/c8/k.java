package c8;

import e6.u;
import h6.c0;
import h6.q0;
import j7.j0;

/* JADX INFO: loaded from: classes13.dex */
final class k {
    public final j0.a a;
    public final long b;
    public final long c;
    public final h d;
    public final int e;
    public final int f;
    public final long[] g;

    private k(j0.a aVar, long j, long j2, long[] jArr, h hVar, int i, int i2) {
        this.a = new j0.a(aVar);
        this.b = j;
        this.c = j2;
        this.g = jArr;
        this.d = hVar;
        this.e = i;
        this.f = i2;
    }

    public static k c(j0.a aVar, c0 c0Var) {
        long[] jArr;
        int i;
        int i2;
        int iZ = c0Var.z();
        int iU = (iZ & 1) != 0 ? c0Var.U() : -1;
        long jS = (iZ & 2) != 0 ? c0Var.S() : -1L;
        h hVarB = null;
        if ((iZ & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = c0Var.Q();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZ & 8) != 0) {
            c0Var.g0(4);
        }
        if (c0Var.a() >= 24) {
            c0Var.g0(11);
            hVarB = h.b(c0Var.y(), c0Var.Y(), c0Var.Y());
            c0Var.g0(2);
            int iT = c0Var.T();
            i2 = iT & 4095;
            i = (16773120 & iT) >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new k(aVar, iU, jS, jArr, hVarB, i, i2);
    }

    public long a() {
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        j0.a aVar = this.a;
        return q0.i1((j * ((long) aVar.g)) - 1, aVar.d);
    }

    public u b() {
        h hVar = this.d;
        if (hVar != null) {
            return new u(hVar);
        }
        return null;
    }
}
