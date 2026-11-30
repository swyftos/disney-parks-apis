package q8;

import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class i0 {
    private final int a;
    private boolean d;
    private boolean e;
    private boolean f;
    private final h6.l0 b = new h6.l0(0);
    private long g = -9223372036854775807L;
    private long h = -9223372036854775807L;
    private long i = -9223372036854775807L;
    private final h6.c0 c = new h6.c0();

    i0(int i) {
        this.a = i;
    }

    private int a(j7.r rVar) {
        this.c.c0(q0.f);
        this.d = true;
        rVar.resetPeekPosition();
        return 0;
    }

    private int f(j7.r rVar, j7.m0 m0Var, int i) throws IOException {
        int iMin = (int) Math.min(this.a, rVar.getLength());
        long j = 0;
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.c.b0(iMin);
        rVar.resetPeekPosition();
        rVar.peekFully(this.c.f(), 0, iMin);
        this.g = g(this.c, i);
        this.e = true;
        return 0;
    }

    private long g(h6.c0 c0Var, int i) {
        int iJ = c0Var.j();
        for (int iG = c0Var.g(); iG < iJ; iG++) {
            if (c0Var.f()[iG] == 71) {
                long jC = m0.c(c0Var, iG, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(j7.r rVar, j7.m0 m0Var, int i) throws IOException {
        long length = rVar.getLength();
        int iMin = (int) Math.min(this.a, length);
        long j = length - ((long) iMin);
        if (rVar.getPosition() != j) {
            m0Var.a = j;
            return 1;
        }
        this.c.b0(iMin);
        rVar.resetPeekPosition();
        rVar.peekFully(this.c.f(), 0, iMin);
        this.h = i(this.c, i);
        this.f = true;
        return 0;
    }

    private long i(h6.c0 c0Var, int i) {
        int iG = c0Var.g();
        int iJ = c0Var.j();
        for (int i2 = iJ - 188; i2 >= iG; i2--) {
            if (m0.b(c0Var.f(), iG, iJ, i2)) {
                long jC = m0.c(c0Var, i2, i);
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

    public h6.l0 c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public int e(j7.r rVar, j7.m0 m0Var, int i) throws IOException {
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
