package l8;

import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class i0 {
    private final int a;
    private boolean d;
    private boolean e;
    private boolean f;
    private final z5.o0 b = new z5.o0(0);
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;
    private long i = -9223372036854775807L;
    private final z5.e0 c = new z5.e0();

    i0(int i) {
        this.a = i;
    }

    private int a(e7.r rVar) {
        this.c.c0(t0.f);
        this.d = true;
        rVar.i();
        return 0;
    }

    private int f(e7.r rVar, e7.m0 m0Var, int i) throws IOException {
        int iMin = (int) Math.min(this.a, rVar.getLength());
        long j = 0;
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.c.b0(iMin);
        rVar.i();
        rVar.f(this.c.f(), 0, iMin);
        this.g = g(this.c, i);
        this.e = true;
        return 0;
    }

    private long g(z5.e0 e0Var, int i) {
        int iJ = e0Var.j();
        for (int iG = e0Var.g(); iG < iJ; iG++) {
            if (e0Var.f()[iG] == 71) {
                long jC = m0.c(e0Var, iG, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(e7.r rVar, e7.m0 m0Var, int i) throws IOException {
        long length = rVar.getLength();
        int iMin = (int) Math.min(this.a, length);
        long j = length - ((long) iMin);
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.c.b0(iMin);
        rVar.i();
        rVar.f(this.c.f(), 0, iMin);
        this.h = i(this.c, i);
        this.f = true;
        return 0;
    }

    private long i(z5.e0 e0Var, int i) {
        int iG = e0Var.g();
        int iJ = e0Var.j();
        for (int i2 = iJ - 188; i2 >= iG; i2--) {
            if (m0.b(e0Var.f(), iG, iJ, i2)) {
                long jC = m0.c(e0Var, i2, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.i;
    }

    public z5.o0 c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public int e(e7.r rVar, e7.m0 m0Var, int i) throws IOException {
        if (i <= 0) {
            return a(rVar);
        }
        if (!this.f) {
            return h(rVar, m0Var, i);
        }
        if (this.h == -9223372036854775807L) {
            return a(rVar);
        }
        if (!this.e) {
            return f(rVar, m0Var, i);
        }
        long j = this.g;
        if (j == -9223372036854775807L) {
            return a(rVar);
        }
        this.i = this.b.c(this.h) - this.b.b(j);
        return a(rVar);
    }
}
