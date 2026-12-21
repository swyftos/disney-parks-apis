package J0;

import java.util.List;
import p267u5.AbstractC5173t;

/* JADX INFO: renamed from: J0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BasePlayer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC0887f implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final E.c f3351a = new E.c();

    protected AbstractC0887f() {
    }

    private int d() {
        int iW = W();
        if (iW == 1) {
            return 0;
        }
        return iW;
    }

    private void e(int i10) {
        g(-1, -9223372036854775807L, i10, false);
    }

    private void f(int i10) {
        g(J0(), -9223372036854775807L, i10, true);
    }

    private void h(long j10, int i10) {
        g(J0(), j10, i10, false);
    }

    private void i(int i10, int i11) {
        g(i10, -9223372036854775807L, i11, false);
    }

    private void j(int i10) {
        int iB = b();
        if (iB == -1) {
            e(i10);
        } else if (iB == J0()) {
            f(i10);
        } else {
            i(iB, i10);
        }
    }

    private void k(long j10, int i10) {
        long jR0 = R0() + j10;
        long jN0 = n0();
        if (jN0 != -9223372036854775807L) {
            jR0 = Math.min(jR0, jN0);
        }
        h(Math.max(jR0, 0L), i10);
    }

    private void l(int i10) {
        int iC = c();
        if (iC == -1) {
            e(i10);
        } else if (iC == J0()) {
            f(i10);
        } else {
            i(iC, i10);
        }
    }

    @Override // J0.A
    public final boolean C0() {
        return c() != -1;
    }

    @Override // J0.A
    public final boolean G0() {
        E eO0 = o0();
        return !eO0.q() && eO0.n(J0(), this.f3351a).f3155h;
    }

    @Override // J0.A
    public final void H0(u uVar) {
        q(AbstractC5173t.C(uVar));
    }

    @Override // J0.A
    public final boolean I0() {
        return Q() == 3 && v0() && l0() == 0;
    }

    @Override // J0.A
    public final void L(long j10) {
        h(j10, 5);
    }

    @Override // J0.A
    public final void O0() {
        k(E0(), 12);
    }

    @Override // J0.A
    public final void P0() {
        k(-S0(), 11);
    }

    @Override // J0.A
    public final boolean T0() {
        E eO0 = o0();
        return !eO0.q() && eO0.n(J0(), this.f3351a).f();
    }

    @Override // J0.A
    public final void Z() {
        i(J0(), 4);
    }

    public final int b() {
        E eO0 = o0();
        if (eO0.q()) {
            return -1;
        }
        return eO0.e(J0(), d(), L0());
    }

    public final int c() {
        E eO0 = o0();
        if (eO0.q()) {
            return -1;
        }
        return eO0.l(J0(), d(), L0());
    }

    @Override // J0.A
    public final void c0() {
        if (o0().q() || X()) {
            e(7);
            return;
        }
        boolean zC0 = C0();
        if (T0() && !G0()) {
            if (zC0) {
                l(7);
                return;
            } else {
                e(7);
                return;
            }
        }
        if (!zC0 || R0() > x0()) {
            h(0L, 7);
        } else {
            l(7);
        }
    }

    @Override // J0.A
    public final boolean f0() {
        return b() != -1;
    }

    public abstract void g(int i10, long j10, int i11, boolean z10);

    @Override // J0.A
    public final boolean j0(int i10) {
        return u0().b(i10);
    }

    @Override // J0.A
    public final boolean k0() {
        E eO0 = o0();
        return !eO0.q() && eO0.n(J0(), this.f3351a).f3156i;
    }

    @Override // J0.A
    public final void m() {
        d0(false);
    }

    public final void q(List<u> list) {
        a0(list, true);
    }

    @Override // J0.A
    public final void r0() {
        if (o0().q() || X()) {
            e(9);
            return;
        }
        if (f0()) {
            j(9);
        } else if (T0() && k0()) {
            i(J0(), 9);
        } else {
            e(9);
        }
    }

    @Override // J0.A
    public final void t0(int i10, long j10) {
        g(i10, j10, 10, false);
    }

    @Override // J0.A
    public final void y() {
        d0(true);
    }

    @Override // J0.A
    public final long y0() {
        E eO0 = o0();
        if (eO0.q()) {
            return -9223372036854775807L;
        }
        return eO0.n(J0(), this.f3351a).d();
    }
}
