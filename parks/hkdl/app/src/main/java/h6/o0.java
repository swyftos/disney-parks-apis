package h6;

import android.media.AudioDeviceInfo;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.i2;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import e6.d;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class o0<T extends e6.d<e6.f, ? extends e6.i, ? extends e6.e>> extends androidx.media3.exoplayer.a implements f6.f0 {
    private T A;
    private e6.f B;
    private e6.i C;
    private l6.m D;
    private l6.m E;
    private int F;
    private boolean G;
    private boolean H;
    private long I;
    private boolean J;
    private boolean K;
    private boolean L;
    private long M;
    private final long[] N;
    private int O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private long S;
    private long T;
    private long U;
    private final u.a s;
    private final v t;
    private final e6.f u;
    private f6.c v;
    private androidx.media3.common.a w;
    private int x;
    private int y;
    private boolean z;

    private final class b implements v.d {
        private b() {
        }

        @Override // h6.v.d
        public void a(long j) {
            o0.this.Q = true;
            o0.this.s.z(j);
        }

        @Override // h6.v.d
        public void b(v.a aVar) {
            o0.this.s.s(aVar);
        }

        @Override // h6.v.d
        public void c(Exception exc) {
            z5.v.d("DecoderAudioRenderer", "Audio sink error", exc);
            o0.this.s.r(exc);
        }

        @Override // h6.v.d
        public void d(v.a aVar) {
            o0.this.s.t(aVar);
        }

        @Override // h6.v.d
        public void e() {
            o0.this.P = true;
        }

        @Override // h6.v.d
        public void f(int i, long j, long j2) {
            o0.this.s.B(i, j, j2);
        }

        @Override // h6.v.d
        public void g() {
            o0.this.j0();
        }

        @Override // h6.v.d
        public void i() {
            o0.this.F0();
        }

        @Override // h6.v.d
        public void onAudioSessionIdChanged(int i) {
            o0.this.s.q(i);
        }

        @Override // h6.v.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            o0.this.s.A(z);
        }
    }

    public o0(Handler handler, u uVar, v vVar) {
        super(1);
        this.s = new u.a(handler, uVar);
        this.t = vVar;
        vVar.p(new b());
        this.u = e6.f.v();
        this.F = 0;
        this.H = true;
        K0(-9223372036854775807L);
        this.N = new long[10];
        this.S = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.U = -9223372036854775807L;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void A0() throws x5.x {
        if (this.F != 0) {
            I0();
            D0();
            return;
        }
        this.B = null;
        e6.i iVar = this.C;
        if (iVar != null) {
            iVar.r();
            this.C = null;
        }
        e6.d dVar = (e6.d) com.google.common.base.p.s(this.A);
        dVar.flush();
        dVar.c(X());
        this.G = false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void D0() throws x5.x {
        e6.b bVarC;
        if (this.A != null) {
            return;
        }
        J0(this.E);
        l6.m mVar = this.D;
        if (mVar != null) {
            bVarC = mVar.c();
            if (bVarC == null && this.D.getError() == null) {
                return;
            }
        } else {
            bVarC = null;
        }
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z5.p0.a("createAudioDecoder");
            T t = (T) x0(this.w, bVarC);
            this.A = t;
            t.c(X());
            z5.p0.b();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            this.s.u(this.A.getName(), jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
            this.v.a++;
        } catch (OutOfMemoryError e) {
            throw R(e, this.w, 4001);
        } catch (e6.e e2) {
            z5.v.d("DecoderAudioRenderer", "Audio codec error", e2);
            this.s.o(e2);
            throw R(e2, this.w, 4001);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private void E0(f6.d0 d0Var) throws x5.x {
        androidx.media3.common.a aVar = (androidx.media3.common.a) com.google.common.base.p.s(d0Var.b);
        L0(d0Var.a);
        androidx.media3.common.a aVar2 = this.w;
        this.w = aVar;
        this.x = aVar.J;
        this.y = aVar.K;
        T t = this.A;
        if (t == null) {
            D0();
            this.s.y(this.w, null);
            return;
        }
        f6.d dVar = this.E != this.D ? new f6.d(t.getName(), aVar2, aVar, 0, BmTrackAnimation.TRACK_MOVE_FORWARD) : w0(t.getName(), aVar2, aVar);
        if (dVar.d == 0) {
            if (this.G) {
                this.F = 1;
            } else {
                I0();
                D0();
                this.H = true;
            }
        }
        this.s.y(this.w, dVar);
    }

    private void G0() throws v.f {
        this.L = true;
        this.t.w();
        this.U = this.T;
    }

    private void H0() {
        this.t.z();
        if (this.O != 0) {
            K0(this.N[0]);
            int i = this.O - 1;
            this.O = i;
            long[] jArr = this.N;
            System.arraycopy(jArr, 1, jArr, 0, i);
        }
    }

    private void I0() {
        this.B = null;
        this.C = null;
        this.F = 0;
        this.G = false;
        this.S = -9223372036854775807L;
        this.T = -9223372036854775807L;
        T t = this.A;
        if (t != null) {
            this.v.b++;
            t.release();
            this.s.v(this.A.getName());
            this.A = null;
        }
        J0(null);
    }

    private void J0(l6.m mVar) {
        l6.m.e(this.D, mVar);
        this.D = mVar;
    }

    private void K0(long j) {
        this.M = j;
        if (j != -9223372036854775807L) {
            this.t.y(j);
        }
    }

    private void L0(l6.m mVar) {
        l6.m.e(this.E, mVar);
        this.E = mVar;
    }

    private void N0() {
        long jX = this.t.x(isEnded());
        if (jX != Long.MIN_VALUE) {
            if (!this.J) {
                jX = Math.max(this.I, jX);
            }
            this.I = jX;
            this.J = false;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean y0() throws x5.x, v.c, v.b, e6.e, v.f {
        if (this.C == null) {
            e6.i iVar = (e6.i) this.A.a();
            this.C = iVar;
            if (iVar == null) {
                return false;
            }
            int i = ((e6.g) iVar).c;
            if (i > 0) {
                this.v.f += i;
                this.t.z();
            }
            if (this.C.m()) {
                H0();
            }
        }
        if (this.C.l()) {
            if (this.F == 2) {
                I0();
                D0();
                this.H = true;
            } else {
                this.C.r();
                this.C = null;
                try {
                    G0();
                } catch (v.f e) {
                    throw S(e, e.c, e.b, 5002);
                }
            }
            return false;
        }
        this.U = -9223372036854775807L;
        if (this.H) {
            this.t.l(C0(this.A).b().d0(this.x).e0(this.y).r0(this.w.l).Z(this.w.m).j0(this.w.a).l0(this.w.b).m0(this.w.c).n0(this.w.d).A0(this.w.e).w0(this.w.f).P(), 0, B0(this.A));
            this.H = false;
        }
        v vVar = this.t;
        e6.i iVar2 = this.C;
        if (!vVar.v(iVar2.f, ((e6.g) iVar2).b, 1)) {
            this.U = ((e6.g) this.C).b;
            return false;
        }
        this.v.e++;
        this.C.r();
        this.C = null;
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    private boolean z0() throws x5.x, e6.e {
        T t = this.A;
        if (t == null || this.F == 2 || this.K) {
            return false;
        }
        if (this.B == null) {
            e6.f fVar = (e6.f) t.d();
            this.B = fVar;
            if (fVar == null) {
                return false;
            }
        }
        if (this.F == 1) {
            this.B.q(4);
            this.A.b(this.B);
            this.B = null;
            this.F = 2;
            return false;
        }
        f6.d0 d0VarV = V();
        int iP0 = p0(d0VarV, this.B, 0);
        if (iP0 == -5) {
            E0(d0VarV);
            return true;
        }
        if (iP0 != -4) {
            if (iP0 != -3) {
                throw new IllegalStateException();
            }
            if (f()) {
                this.T = this.S;
            }
            return false;
        }
        if (this.B.l()) {
            this.K = true;
            this.T = this.S;
            this.A.b(this.B);
            this.B = null;
            return false;
        }
        if (!this.z) {
            this.z = true;
            this.B.f(134217728);
        }
        this.S = this.B.f;
        if (f() || this.B.o()) {
            this.T = this.S;
        }
        this.B.t();
        e6.f fVar2 = this.B;
        fVar2.b = this.w;
        this.A.b(fVar2);
        this.G = true;
        this.v.c++;
        this.B = null;
        return true;
    }

    protected int[] B0(T t) {
        return null;
    }

    protected abstract androidx.media3.common.a C0(T t);

    protected void F0() {
        this.J = true;
    }

    @Override // androidx.media3.exoplayer.h2
    public long L(long j, long j2) {
        boolean z = this.t.r() && this.U != -9223372036854775807L;
        if (!this.R) {
            return (z || this.L) ? 1000000L : 10000L;
        }
        long jH = this.t.h();
        if (this.Q && z && jH != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(jH, this.U - j) / (c() != null ? c().a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    protected abstract int M0(androidx.media3.common.a aVar);

    @Override // androidx.media3.exoplayer.i2
    public final int a(androidx.media3.common.a aVar) {
        if (!x5.v.o(aVar.o)) {
            return i2.H(0);
        }
        int iM0 = M0(aVar);
        return iM0 <= 2 ? i2.H(iM0) : i2.t(iM0, 8, 32);
    }

    @Override // f6.f0
    public abstract x5.y c();

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.h2
    public void d(long j, long j2) throws x5.x {
        if (this.L) {
            try {
                this.t.w();
                this.U = this.T;
                return;
            } catch (v.f e) {
                throw S(e, e.c, e.b, 5002);
            }
        }
        if (this.w == null) {
            f6.d0 d0VarV = V();
            this.u.g();
            int iP0 = p0(d0VarV, this.u, 2);
            if (iP0 != -5) {
                if (iP0 == -4) {
                    com.google.common.base.p.y(this.u.l());
                    this.K = true;
                    try {
                        G0();
                        return;
                    } catch (v.f e2) {
                        throw R(e2, null, 5002);
                    }
                }
                return;
            }
            E0(d0VarV);
        }
        D0();
        if (this.A != null) {
            try {
                z5.p0.a("drainAndFeed");
                while (y0()) {
                }
                while (z0()) {
                }
                z5.p0.b();
                this.v.c();
            } catch (v.b e3) {
                throw R(e3, e3.a, 5001);
            } catch (v.c e4) {
                throw S(e4, e4.c, e4.b, 5001);
            } catch (v.f e5) {
                throw S(e5, e5.c, e5.b, 5002);
            } catch (e6.e e6) {
                z5.v.d("DecoderAudioRenderer", "Audio codec error", e6);
                this.s.o(e6);
                throw R(e6, this.w, 4003);
            }
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void e0() {
        this.w = null;
        this.H = true;
        K0(-9223372036854775807L);
        this.P = false;
        this.Q = false;
        this.U = -9223372036854775807L;
        try {
            L0(null);
            I0();
            this.t.reset();
        } finally {
            this.s.w(this.v);
        }
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void f0(boolean z, boolean z2) {
        f6.c cVar = new f6.c();
        this.v = cVar;
        this.s.x(cVar);
        if (U().b) {
            this.t.m();
        } else {
            this.t.j();
        }
        this.t.g(Z());
        this.t.e(T());
    }

    @Override // f6.f0
    public long h() {
        if (getState() == 2) {
            N0();
        }
        return this.I;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.x */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void h0(long j, boolean z, boolean z2) throws x5.x {
        this.t.flush();
        this.I = j;
        this.U = -9223372036854775807L;
        this.P = false;
        this.Q = false;
        this.J = true;
        this.K = false;
        this.L = false;
        if (this.A != null) {
            A0();
        }
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isEnded() {
        return this.L && this.t.isEnded();
    }

    @Override // androidx.media3.exoplayer.h2
    public boolean isReady() {
        return this.t.r();
    }

    @Override // f6.f0
    public boolean k() {
        boolean z = this.P;
        this.P = false;
        return z;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.f2.b
    public void l(int i, Object obj) {
        if (i == 2) {
            this.t.d(((Float) obj).floatValue());
            return;
        }
        if (i == 3) {
            this.t.n((x5.c) obj);
            return;
        }
        if (i == 6) {
            this.t.u((x5.d) obj);
            return;
        }
        if (i == 12) {
            this.t.setPreferredDevice((AudioDeviceInfo) obj);
            return;
        }
        if (i == 9) {
            this.t.A(((Boolean) obj).booleanValue());
            return;
        }
        if (i == 10) {
            this.t.s(((Integer) obj).intValue());
            return;
        }
        if (i == 19) {
            this.t.k(((Integer) com.google.common.base.p.s(obj)).intValue());
        } else if (i != 20) {
            super.l(i, obj);
        } else {
            this.t.t((f) com.google.common.base.p.s(obj));
        }
    }

    @Override // androidx.media3.exoplayer.a
    protected void l0() {
        this.t.play();
        this.R = true;
    }

    @Override // androidx.media3.exoplayer.a
    protected void m0() {
        N0();
        this.t.pause();
        this.R = false;
        this.Q = false;
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.m] */
    @Override // androidx.media3.exoplayer.a
    protected void n0(androidx.media3.common.a[] aVarArr, long j, long j2, z6.d0.b bVar) {
        super.n0(aVarArr, j, j2, bVar);
        this.z = false;
        if (this.M == -9223372036854775807L) {
            K0(j2);
            return;
        }
        int i = this.O;
        if (i == this.N.length) {
            z5.v.h("DecoderAudioRenderer", "Too many stream changes, so dropping offset: " + this.N[this.O - 1]);
        } else {
            this.O = i + 1;
        }
        this.N[this.O - 1] = j2;
    }

    protected f6.d w0(String str, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        return new f6.d(str, aVar, aVar2, 0, 1);
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.h2
    public f6.f0 x() {
        return this;
    }

    protected abstract T x0(androidx.media3.common.a aVar, e6.b bVar) throws e6.e;
}
