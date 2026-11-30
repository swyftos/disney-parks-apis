package h7;

import e6.m0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class y {
    private final a a;
    private final u b;
    private final v g;
    private long l;
    private final u.a c = new u.a();
    private final h6.k0<m0> d = new h6.k0<>();
    private final h6.k0<Long> e = new h6.k0<>();
    private final h6.v f = new h6.v();
    private long h = -9223372036854775807L;
    private m0 k = m0.e;
    private long i = -9223372036854775807L;
    private long j = -9223372036854775807L;

    interface a {
        void a(long j, long j2, boolean z);

        void b();

        void onVideoSizeChanged(m0 m0Var);
    }

    public y(a aVar, u uVar, v vVar) {
        this.a = aVar;
        this.b = uVar;
        this.g = vVar;
    }

    private void a() {
        this.f.f();
        this.a.b();
    }

    private static <T> T c(h6.k0<T> k0Var) {
        com.google.common.base.s.d(k0Var.l() > 0);
        while (k0Var.l() > 1) {
            k0Var.i();
        }
        return (T) com.google.common.base.s.s(k0Var.i());
    }

    private boolean e(long j) {
        Long lJ = this.e.j(j);
        if (lJ == null || lJ.longValue() == this.l) {
            return false;
        }
        this.l = lJ.longValue();
        return true;
    }

    private boolean f(long j) {
        m0 m0VarJ = this.d.j(j);
        if (m0VarJ == null || m0VarJ.equals(m0.e) || m0VarJ.equals(this.k)) {
            return false;
        }
        this.k = m0VarJ;
        return true;
    }

    private void k(boolean z) {
        long jF = this.f.f();
        if (f(jF)) {
            this.a.onVideoSizeChanged(this.k);
        }
        this.a.a(z ? h6.g.a.nanoTime() : this.c.g(), jF, this.b.g());
    }

    public void b() {
        this.f.b();
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.j = -9223372036854775807L;
        if (this.e.l() > 0) {
            this.l = ((Long) c(this.e)).longValue();
        }
        if (this.d.l() > 0) {
            this.d.a(0L, (m0) c(this.d));
        }
    }

    public boolean d() {
        long j = this.j;
        return j != -9223372036854775807L && this.i == j;
    }

    public void g(long j) {
        this.f.a(j);
        this.h = j;
        this.j = -9223372036854775807L;
    }

    public void h(int i, long j) {
        if (this.f.e()) {
            this.b.j(i);
            this.l = j;
        } else {
            h6.k0<Long> k0Var = this.e;
            long j2 = this.h;
            k0Var.a(j2 == -9223372036854775807L ? -4611686018427387904L : j2 + 1, Long.valueOf(j));
        }
    }

    public void i(int i, int i2) {
        h6.k0<m0> k0Var = this.d;
        long j = this.h;
        k0Var.a(j == -9223372036854775807L ? 0L : j + 1, new m0(i, i2));
    }

    public void j(long j, long j2) throws androidx.media3.exoplayer.m {
        while (!this.f.e()) {
            long jD = this.f.d();
            if (e(jD)) {
                this.b.j(2);
            }
            int iC = this.b.c(jD, j, j2, this.l, false, false, this.c);
            if (iC != 5 && iC != 4) {
                this.g.b(jD, this.c.f());
            }
            if (iC == 0 || iC == 1) {
                this.i = jD;
                k(iC == 0);
            } else if (iC == 2 || iC == 3) {
                this.i = jD;
                a();
            } else {
                if (iC != 4) {
                    if (iC != 5) {
                        throw new IllegalStateException(String.valueOf(iC));
                    }
                    return;
                }
                this.i = jD;
            }
        }
    }

    public void l() {
        if (this.h == -9223372036854775807L) {
            this.h = Long.MIN_VALUE;
            this.i = Long.MIN_VALUE;
        }
        this.j = this.h;
    }
}
