package K0;

import java.util.List;

/* JADX INFO: renamed from: K0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0399f implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final E.c f1796a = new E.c();

    protected AbstractC0399f() {
    }

    private int d() {
        int iW = W();
        if (iW == 1) {
            return 0;
        }
        return iW;
    }

    private void e(int i5) {
        g(-1, -9223372036854775807L, i5, false);
    }

    private void f(int i5) {
        g(K0(), -9223372036854775807L, i5, true);
    }

    private void h(long j5, int i5) {
        g(K0(), j5, i5, false);
    }

    private void i(int i5, int i6) {
        g(i5, -9223372036854775807L, i6, false);
    }

    private void j(int i5) {
        int iB = b();
        if (iB == -1) {
            e(i5);
        } else if (iB == K0()) {
            f(i5);
        } else {
            i(iB, i5);
        }
    }

    private void k(long j5, int i5) {
        long jR0 = R0() + j5;
        long jO0 = o0();
        if (jO0 != -9223372036854775807L) {
            jR0 = Math.min(jR0, jO0);
        }
        h(Math.max(jR0, 0L), i5);
    }

    private void l(int i5) {
        int iC = c();
        if (iC == -1) {
            e(i5);
        } else if (iC == K0()) {
            f(i5);
        } else {
            i(iC, i5);
        }
    }

    @Override // K0.A
    public final boolean D0() {
        return c() != -1;
    }

    @Override // K0.A
    public final boolean H0() {
        E eP0 = p0();
        return !eP0.q() && eP0.n(K0(), this.f1796a).f1600h;
    }

    @Override // K0.A
    public final void I0(u uVar) {
        p(v5.t.C(uVar));
    }

    @Override // K0.A
    public final boolean J0() {
        return Q() == 3 && w0() && n0() == 0;
    }

    @Override // K0.A
    public final void L(long j5) {
        h(j5, 5);
    }

    @Override // K0.A
    public final void O0() {
        k(F0(), 12);
    }

    @Override // K0.A
    public final void P0() {
        k(-S0(), 11);
    }

    @Override // K0.A
    public final boolean T0() {
        E eP0 = p0();
        return !eP0.q() && eP0.n(K0(), this.f1796a).f();
    }

    public final int b() {
        E eP0 = p0();
        if (eP0.q()) {
            return -1;
        }
        return eP0.e(K0(), d(), M0());
    }

    @Override // K0.A
    public final void b0() {
        i(K0(), 4);
    }

    public final int c() {
        E eP0 = p0();
        if (eP0.q()) {
            return -1;
        }
        return eP0.l(K0(), d(), M0());
    }

    @Override // K0.A
    public final void e0() {
        if (p0().q() || X()) {
            e(7);
            return;
        }
        boolean zD0 = D0();
        if (T0() && !H0()) {
            if (zD0) {
                l(7);
                return;
            } else {
                e(7);
                return;
            }
        }
        if (!zD0 || R0() > y0()) {
            h(0L, 7);
        } else {
            l(7);
        }
    }

    public abstract void g(int i5, long j5, int i6, boolean z4);

    @Override // K0.A
    public final boolean h0() {
        return b() != -1;
    }

    @Override // K0.A
    public final boolean k0(int i5) {
        return v0().b(i5);
    }

    @Override // K0.A
    public final void m() {
        f0(false);
    }

    @Override // K0.A
    public final boolean m0() {
        E eP0 = p0();
        return !eP0.q() && eP0.n(K0(), this.f1796a).f1601i;
    }

    public final void p(List<u> list) {
        c0(list, true);
    }

    @Override // K0.A
    public final void s0() {
        if (p0().q() || X()) {
            e(9);
            return;
        }
        if (h0()) {
            j(9);
        } else if (T0() && m0()) {
            i(K0(), 9);
        } else {
            e(9);
        }
    }

    @Override // K0.A
    public final void u0(int i5, long j5) {
        g(i5, j5, 10, false);
    }

    @Override // K0.A
    public final void y() {
        f0(true);
    }

    @Override // K0.A
    public final long z0() {
        E eP0 = p0();
        if (eP0.q()) {
            return -9223372036854775807L;
        }
        return eP0.n(K0(), this.f1796a).d();
    }
}
