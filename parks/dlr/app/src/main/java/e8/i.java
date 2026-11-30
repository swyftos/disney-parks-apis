package e8;

import h6.c0;
import h6.q0;
import j7.m0;
import j7.n0;
import j7.r;
import j7.s;
import j7.u0;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
abstract class i {
    private u0 b;
    private s c;
    private g d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private long k;
    private boolean l;
    private boolean m;
    private final e a = new e();
    private b j = new b();

    static class b {
        androidx.media3.common.a a;
        g b;

        b() {
        }
    }

    private static final class c implements g {
        private c() {
        }

        @Override // e8.g
        public long a(r rVar) {
            return -1L;
        }

        @Override // e8.g
        public n0 createSeekMap() {
            return new n0.b(-9223372036854775807L);
        }

        @Override // e8.g
        public void startSeek(long j) {
        }
    }

    private void a() {
        com.google.common.base.s.s(this.b);
        q0.i(this.c);
    }

    private boolean i(r rVar) throws IOException {
        while (this.a.d(rVar)) {
            this.k = rVar.getPosition() - this.f;
            if (!h(this.a.c(), this.f, this.j)) {
                return true;
            }
            this.f = rVar.getPosition();
        }
        this.h = 3;
        return false;
    }

    private int j(r rVar) throws IOException {
        if (!i(rVar)) {
            return -1;
        }
        androidx.media3.common.a aVar = this.j.a;
        this.i = aVar.H;
        if (!this.m) {
            this.b.d(aVar);
            this.m = true;
        }
        g gVar = this.j.b;
        if (gVar != null) {
            this.d = gVar;
        } else if (rVar.getLength() == -1) {
            this.d = new c();
        } else {
            f fVarB = this.a.b();
            this.d = new e8.a(this, this.f, rVar.getLength(), fVarB.h + fVarB.i, fVarB.c, (fVarB.b & 4) != 0);
        }
        this.h = 2;
        this.a.f();
        return 0;
    }

    private int k(r rVar, m0 m0Var) throws IOException {
        long jA = this.d.a(rVar);
        if (jA >= 0) {
            m0Var.a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.l) {
            n0 n0Var = (n0) com.google.common.base.s.s(this.d.createSeekMap());
            this.c.e(n0Var);
            this.b.b(n0Var.getDurationUs());
            this.l = true;
        }
        if (this.k <= 0 && !this.a.d(rVar)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        c0 c0VarC = this.a.c();
        long jF = f(c0VarC);
        if (jF >= 0) {
            long j = this.g;
            if (j + jF >= this.e) {
                long jB = b(j);
                this.b.e(c0VarC, c0VarC.j());
                this.b.c(jB, 1, c0VarC.j(), 0, null);
                this.e = -1L;
            }
        }
        this.g += jF;
        return 0;
    }

    protected long b(long j) {
        return (j * 1000000) / ((long) this.i);
    }

    protected long c(long j) {
        return (((long) this.i) * j) / 1000000;
    }

    void d(s sVar, u0 u0Var) {
        this.c = sVar;
        this.b = u0Var;
        l(true);
    }

    protected void e(long j) {
        this.g = j;
    }

    protected abstract long f(c0 c0Var);

    final int g(r rVar, m0 m0Var) throws IOException {
        a();
        int i = this.h;
        if (i == 0) {
            return j(rVar);
        }
        if (i == 1) {
            rVar.skipFully((int) this.f);
            this.h = 2;
            return 0;
        }
        if (i == 2) {
            q0.i(this.d);
            return k(rVar, m0Var);
        }
        if (i == 3) {
            return -1;
        }
        throw new IllegalStateException();
    }

    protected abstract boolean h(c0 c0Var, long j, b bVar) throws IOException;

    protected void l(boolean z) {
        if (z) {
            this.j = new b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    final void m(long j, long j2) {
        this.a.e();
        if (j == 0) {
            l(!this.l);
        } else if (this.h != 0) {
            this.e = c(j2);
            ((g) q0.i(this.d)).startSeek(this.e);
            this.h = 2;
        }
    }
}
