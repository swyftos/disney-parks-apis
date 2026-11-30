package x5;

import java.util.List;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class e implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d0.c f23012b = new d0.c();

    protected e() {
    }

    private void A0(long j6, int i6) {
        long currentPosition = getCurrentPosition() + j6;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        x0(Math.max(currentPosition, 0L), i6);
    }

    private void B0(int i6) {
        int iS0 = s0();
        if (iS0 == -1) {
            u0(i6);
        } else if (iS0 == j0()) {
            v0(i6);
        } else {
            y0(iS0, i6);
        }
    }

    private int t0() {
        int iD = D();
        if (iD == 1) {
            return 0;
        }
        return iD;
    }

    private void u0(int i6) {
        w0(-1, -9223372036854775807L, i6, false);
    }

    private void v0(int i6) {
        w0(j0(), -9223372036854775807L, i6, true);
    }

    private void x0(long j6, int i6) {
        w0(j0(), j6, i6, false);
    }

    private void y0(int i6, int i7) {
        w0(i6, -9223372036854775807L, i7, false);
    }

    private void z0(int i6) {
        int iR0 = r0();
        if (iR0 == -1) {
            u0(i6);
        } else if (iR0 == j0()) {
            v0(i6);
        } else {
            y0(iR0, i6);
        }
    }

    @Override // x5.z
    public final boolean B() {
        d0 d0VarT = T();
        return !d0VarT.q() && d0VarT.n(j0(), this.f23012b).f23003h;
    }

    public final void C0(List<r> list) {
        k(list, true);
    }

    @Override // x5.z
    public final void F() {
        A0(A(), 12);
    }

    @Override // x5.z
    public final boolean G() {
        d0 d0VarT = T();
        return !d0VarT.q() && d0VarT.n(j0(), this.f23012b).f();
    }

    @Override // x5.z
    public final int H() {
        if (!p(16)) {
            return 0;
        }
        long bufferedPosition = getBufferedPosition();
        long duration = getDuration();
        if (bufferedPosition == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return t0.o(t0.f1(bufferedPosition, duration), 0, 100);
    }

    @Override // x5.z
    public final void I() {
        y0(j0(), 4);
    }

    @Override // x5.z
    @Deprecated
    public final int K() {
        return j0();
    }

    @Override // x5.z
    public final void L() {
        if (T().q() || h()) {
            u0(7);
            return;
        }
        boolean zC0 = c0();
        if (G() && !B()) {
            if (zC0) {
                B0(7);
                return;
            } else {
                u0(7);
                return;
            }
        }
        if (!zC0 || getCurrentPosition() > u()) {
            x0(0L, 7);
        } else {
            B0(7);
        }
    }

    @Override // x5.z
    public final void Q(r rVar) {
        C0(com.google.common.collect.j0.x(rVar));
    }

    @Override // x5.z
    public final boolean R() {
        d0 d0VarT = T();
        return !d0VarT.q() && d0VarT.n(j0(), this.f23012b).f23004i;
    }

    @Override // x5.z
    public final void V() {
        if (T().q() || h()) {
            u0(9);
            return;
        }
        if (n()) {
            z0(9);
        } else if (G() && R()) {
            y0(j0(), 9);
        } else {
            u0(9);
        }
    }

    @Override // x5.z
    public final void Y(int i6, long j6) {
        w0(i6, j6, 10, false);
    }

    @Override // x5.z
    public final boolean c0() {
        return s0() != -1;
    }

    @Override // x5.z
    public final boolean isPlaying() {
        return i0() == 3 && r() && S() == 0;
    }

    @Override // x5.z
    public final boolean n() {
        return r0() != -1;
    }

    @Override // x5.z
    public final void o0() {
        A0(-q0(), 11);
    }

    @Override // x5.z
    public final boolean p(int i6) {
        return Z().b(i6);
    }

    @Override // x5.z
    public final void pause() {
        M(false);
    }

    @Override // x5.z
    public final void play() {
        M(true);
    }

    public final int r0() {
        d0 d0VarT = T();
        if (d0VarT.q()) {
            return -1;
        }
        return d0VarT.e(j0(), t0(), n0());
    }

    public final int s0() {
        d0 d0VarT = T();
        if (d0VarT.q()) {
            return -1;
        }
        return d0VarT.l(j0(), t0(), n0());
    }

    @Override // x5.z
    public final void seekTo(long j6) {
        x0(j6, 5);
    }

    @Override // x5.z
    public final long v() {
        d0 d0VarT = T();
        if (d0VarT.q()) {
            return -9223372036854775807L;
        }
        return d0VarT.n(j0(), this.f23012b).d();
    }

    protected abstract void w0(int i6, long j6, int i7, boolean z6);
}
