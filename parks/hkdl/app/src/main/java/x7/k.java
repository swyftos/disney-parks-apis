package x7;

import e7.j0;
import x5.u;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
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

    public static k c(j0.a aVar, e0 e0Var) {
        long[] jArr;
        int i;
        int i2;
        int iZ = e0Var.z();
        int iU = (iZ & 1) != 0 ? e0Var.U() : -1;
        long jS = (iZ & 2) != 0 ? e0Var.S() : -1L;
        h hVarD = null;
        if ((iZ & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = e0Var.Q();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZ & 8) != 0) {
            e0Var.g0(4);
        }
        if (e0Var.a() >= 24) {
            e0Var.g0(11);
            hVarD = h.d(e0Var.y(), e0Var.Y(), e0Var.Y());
            e0Var.g0(2);
            int iT = e0Var.T();
            i2 = iT & 4095;
            i = (16773120 & iT) >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new k(aVar, iU, jS, jArr, hVarD, i, i2);
    }

    public long a() {
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        j0.a aVar = this.a;
        return t0.j1((j * ((long) aVar.g)) - 1, aVar.d);
    }

    public u b() {
        h hVar = this.d;
        if (hVar != null) {
            return new u(new u.a[]{hVar});
        }
        return null;
    }
}
