package m6;

import android.os.Looper;
import android.util.SparseArray;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class s1 implements m6.a {
    private final h6.g a;
    private final e6.d0.b b;
    private final e6.d0.c c;
    private final a d;
    private final SparseArray<b.a> e;
    private h6.s<b> f = new h6.s<>(h6.q0.Y());
    private e6.z g;
    private h6.p h;
    private boolean i;

    private static final class a {
        private final e6.d0.b a;
        private com.google.common.collect.v0<b7.d0.b> b = com.google.common.collect.v0.y();
        private com.google.common.collect.x0<b7.d0.b, e6.d0> c = com.google.common.collect.x0.p();
        private b7.d0.b d;
        private b7.d0.b e;
        private b7.d0.b f;

        public a(e6.d0.b bVar) {
            this.a = bVar;
        }

        private void b(com.google.common.collect.x0.b<b7.d0.b, e6.d0> bVar, b7.d0.b bVar2, e6.d0 d0Var) {
            if (bVar2 == null) {
                return;
            }
            if (d0Var.b(bVar2.a) != -1) {
                bVar.g(bVar2, d0Var);
                return;
            }
            e6.d0 d0Var2 = (e6.d0) this.c.get(bVar2);
            if (d0Var2 != null) {
                bVar.g(bVar2, d0Var2);
            }
        }

        private static b7.d0.b c(e6.z zVar, com.google.common.collect.v0<b7.d0.b> v0Var, b7.d0.b bVar, e6.d0.b bVar2) {
            e6.d0 currentTimeline = zVar.getCurrentTimeline();
            int currentPeriodIndex = zVar.getCurrentPeriodIndex();
            Object objM = currentTimeline.q() ? null : currentTimeline.m(currentPeriodIndex);
            int iD = (zVar.isPlayingAd() || currentTimeline.q()) ? -1 : currentTimeline.f(currentPeriodIndex, bVar2).d(h6.q0.U0(zVar.getCurrentPosition()) - bVar2.o());
            for (int i = 0; i < v0Var.size(); i++) {
                b7.d0.b bVar3 = (b7.d0.b) v0Var.get(i);
                if (i(bVar3, objM, zVar.isPlayingAd(), zVar.getCurrentAdGroupIndex(), zVar.getCurrentAdIndexInAdGroup(), iD)) {
                    return bVar3;
                }
            }
            if (v0Var.isEmpty() && bVar != null && i(bVar, objM, zVar.isPlayingAd(), zVar.getCurrentAdGroupIndex(), zVar.getCurrentAdIndexInAdGroup(), iD)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(b7.d0.b bVar, Object obj, boolean z, int i, int i2, int i3) {
            if (!bVar.a.equals(obj)) {
                return false;
            }
            if (z && bVar.b == i && bVar.c == i2) {
                return true;
            }
            return !z && bVar.b == -1 && bVar.e == i3;
        }

        private void m(e6.d0 d0Var) {
            com.google.common.collect.x0.b<b7.d0.b, e6.d0> bVarB = com.google.common.collect.x0.b();
            if (this.b.isEmpty()) {
                b(bVarB, this.e, d0Var);
                if (!Objects.equals(this.f, this.e)) {
                    b(bVarB, this.f, d0Var);
                }
                if (!Objects.equals(this.d, this.e) && !Objects.equals(this.d, this.f)) {
                    b(bVarB, this.d, d0Var);
                }
            } else {
                for (int i = 0; i < this.b.size(); i++) {
                    b(bVarB, (b7.d0.b) this.b.get(i), d0Var);
                }
                if (!this.b.contains(this.d)) {
                    b(bVarB, this.d, d0Var);
                }
            }
            this.c = bVarB.d();
        }

        public b7.d0.b d() {
            return this.d;
        }

        public b7.d0.b e() {
            if (this.b.isEmpty()) {
                return null;
            }
            return (b7.d0.b) com.google.common.collect.h1.i(this.b);
        }

        public e6.d0 f(b7.d0.b bVar) {
            return (e6.d0) this.c.get(bVar);
        }

        public b7.d0.b g() {
            return this.e;
        }

        public b7.d0.b h() {
            return this.f;
        }

        public void j(e6.z zVar) {
            this.d = c(zVar, this.b, this.e, this.a);
        }

        public void k(List<b7.d0.b> list, b7.d0.b bVar, e6.z zVar) {
            this.b = com.google.common.collect.v0.r(list);
            if (!list.isEmpty()) {
                this.e = list.get(0);
                this.f = (b7.d0.b) com.google.common.base.s.s(bVar);
            }
            if (this.d == null) {
                this.d = c(zVar, this.b, this.e, this.a);
            }
            m(zVar.getCurrentTimeline());
        }

        public void l(e6.z zVar) {
            this.d = c(zVar, this.b, this.e, this.a);
            m(zVar.getCurrentTimeline());
        }
    }

    public s1(h6.g gVar) {
        this.a = (h6.g) com.google.common.base.s.s(gVar);
        e6.d0.b bVar = new e6.d0.b();
        this.b = bVar;
        this.c = new e6.d0.c();
        this.d = new a(bVar);
        this.e = new SparseArray<>();
    }

    public static /* synthetic */ void I(b.a aVar, e6.m0 m0Var, b bVar) {
        bVar.o(aVar, m0Var);
        bVar.b(aVar, m0Var.a, m0Var.b, 0, m0Var.d);
    }

    public static /* synthetic */ void J(b.a aVar, b7.y yVar, b7.b0 b0Var, int i, b bVar) {
        bVar.s0(aVar, yVar, b0Var);
        bVar.y0(aVar, yVar, b0Var, i);
    }

    private b.a M0(b7.d0.b bVar) {
        com.google.common.base.s.s(this.g);
        e6.d0 d0VarF = bVar == null ? null : this.d.f(bVar);
        if (bVar != null && d0VarF != null) {
            return N0(d0VarF, d0VarF.h(bVar.a, this.b).c, bVar);
        }
        int currentMediaItemIndex = this.g.getCurrentMediaItemIndex();
        e6.d0 currentTimeline = this.g.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.p()) {
            currentTimeline = e6.d0.a;
        }
        return N0(currentTimeline, currentMediaItemIndex, null);
    }

    private b.a O0() {
        return M0(this.d.e());
    }

    private b.a P0(int i, b7.d0.b bVar) {
        com.google.common.base.s.s(this.g);
        if (bVar != null) {
            return this.d.f(bVar) != null ? M0(bVar) : N0(e6.d0.a, i, bVar);
        }
        e6.d0 currentTimeline = this.g.getCurrentTimeline();
        if (i >= currentTimeline.p()) {
            currentTimeline = e6.d0.a;
        }
        return N0(currentTimeline, i, null);
    }

    private b.a Q0() {
        return M0(this.d.g());
    }

    private b.a R0() {
        return M0(this.d.h());
    }

    private b.a S0(e6.x xVar) {
        b7.d0.b bVar;
        return (!(xVar instanceof androidx.media3.exoplayer.m) || (bVar = ((androidx.media3.exoplayer.m) xVar).o) == null) ? L0() : M0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        final b.a aVarL0 = L0();
        U0(aVarL0, 1028, new h6.s.a() { // from class: m6.f0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).M(aVarL0);
            }
        });
        this.f.h();
    }

    public static /* synthetic */ void X(b.a aVar, boolean z, b bVar) {
        bVar.L(aVar, z);
        bVar.r0(aVar, z);
    }

    public static /* synthetic */ void g0(b.a aVar, int i, e6.z.e eVar, e6.z.e eVar2, b bVar) {
        bVar.A(aVar, i);
        bVar.m(aVar, eVar, eVar2, i);
    }

    public static /* synthetic */ void r0(b.a aVar, String str, long j, long j2, b bVar) {
        bVar.u0(aVar, str, j);
        bVar.t(aVar, str, j2, j);
    }

    public static /* synthetic */ void v0(b.a aVar, q6.h0 h0Var, b bVar) {
        bVar.n0(aVar);
        bVar.k(aVar, h0Var);
    }

    public static /* synthetic */ void y(b.a aVar, String str, long j, long j2, b bVar) {
        bVar.l0(aVar, str, j);
        bVar.r(aVar, str, j2, j);
    }

    public static /* synthetic */ void z(b.a aVar, int i, b bVar) {
        bVar.y(aVar);
        bVar.I(aVar, i);
    }

    protected final b.a L0() {
        return M0(this.d.d());
    }

    protected final b.a N0(e6.d0 d0Var, int i, b7.d0.b bVar) {
        b7.d0.b bVar2 = d0Var.q() ? null : bVar;
        long jElapsedRealtime = this.a.elapsedRealtime();
        boolean z = d0Var.equals(this.g.getCurrentTimeline()) && i == this.g.getCurrentMediaItemIndex();
        long jB = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z) {
                jB = this.g.getContentPosition();
            } else if (!d0Var.q()) {
                jB = d0Var.n(i, this.c).b();
            }
        } else if (z && this.g.getCurrentAdGroupIndex() == bVar2.b && this.g.getCurrentAdIndexInAdGroup() == bVar2.c) {
            jB = this.g.getCurrentPosition();
        }
        return new b.a(jElapsedRealtime, d0Var, i, bVar2, jB, this.g.getCurrentTimeline(), this.g.getCurrentMediaItemIndex(), this.d.d(), this.g.getCurrentPosition(), this.g.getTotalBufferedDuration());
    }

    protected final void U0(b.a aVar, int i, h6.s.a<b> aVar2) {
        this.e.put(i, aVar);
        this.f.j(i, aVar2);
    }

    @Override // m6.a
    public void a(final n6.v.a aVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1032, new h6.s.a() { // from class: m6.n1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).P(aVarR0, aVar);
            }
        });
    }

    @Override // m6.a
    public void b(final n6.v.a aVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1031, new h6.s.a() { // from class: m6.t0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).q0(aVarR0, aVar);
            }
        });
    }

    @Override // m6.a
    public final void c(final androidx.media3.common.a aVar, final l6.d dVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1009, new h6.s.a() { // from class: m6.x0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).g(aVarR0, aVar, dVar);
            }
        });
    }

    @Override // m6.a
    public final void d(final l6.c cVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1007, new h6.s.a() { // from class: m6.g0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).H(aVarR0, cVar);
            }
        });
    }

    @Override // m6.a
    public final void e(final l6.c cVar) {
        final b.a aVarQ0 = Q0();
        U0(aVarQ0, 1013, new h6.s.a() { // from class: m6.n0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).W(aVarQ0, cVar);
            }
        });
    }

    @Override // m6.a
    public final void f(final l6.c cVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1015, new h6.s.a() { // from class: m6.y0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).J(aVarR0, cVar);
            }
        });
    }

    @Override // m6.a
    public final void g(final androidx.media3.common.a aVar, final l6.d dVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1017, new h6.s.a() { // from class: m6.s0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).h0(aVarR0, aVar, dVar);
            }
        });
    }

    @Override // m6.a
    public final void h(final l6.c cVar) {
        final b.a aVarQ0 = Q0();
        U0(aVarQ0, 1020, new h6.s.a() { // from class: m6.d0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).g0(aVarQ0, cVar);
            }
        });
    }

    @Override // q6.t
    public final void i(int i, b7.d0.b bVar) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1025, new h6.s.a() { // from class: m6.m1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).x(aVarP0);
            }
        });
    }

    @Override // m6.a
    public void j(b bVar) {
        com.google.common.base.s.s(bVar);
        this.f.c(bVar);
    }

    @Override // q6.t
    public final void k(int i, b7.d0.b bVar, final Exception exc) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1024, new h6.s.a() { // from class: m6.q0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).x0(aVarP0, exc);
            }
        });
    }

    @Override // m6.a
    public final void l(List<b7.d0.b> list, b7.d0.b bVar) {
        this.d.k(list, bVar, (e6.z) com.google.common.base.s.s(this.g));
    }

    @Override // q6.t
    public void m(int i, b7.d0.b bVar, final q6.h0 h0Var) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1023, new h6.s.a() { // from class: m6.k1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.v0(aVarP0, h0Var, (b) obj);
            }
        });
    }

    @Override // m6.a
    public final void n() {
        if (this.i) {
            return;
        }
        final b.a aVarL0 = L0();
        this.i = true;
        U0(aVarL0, -1, new h6.s.a() { // from class: m6.u
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).K(aVarL0);
            }
        });
    }

    @Override // q6.t
    public final void o(int i, b7.d0.b bVar) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1026, new h6.s.a() { // from class: m6.l1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).z(aVarP0);
            }
        });
    }

    @Override // e6.z.d
    public final void onAudioAttributesChanged(final e6.c cVar) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 20, new h6.s.a() { // from class: m6.g
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).X(aVarR0, cVar);
            }
        });
    }

    @Override // m6.a
    public final void onAudioCodecError(final Exception exc) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1029, new h6.s.a() { // from class: m6.z
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).C(aVarR0, exc);
            }
        });
    }

    @Override // m6.a
    public final void onAudioDecoderInitialized(final String str, final long j, final long j2) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1008, new h6.s.a() { // from class: m6.j
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.r0(aVarR0, str, j2, j, (b) obj);
            }
        });
    }

    @Override // m6.a
    public final void onAudioDecoderReleased(final String str) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1012, new h6.s.a() { // from class: m6.f1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).a(aVarR0, str);
            }
        });
    }

    @Override // m6.a
    public final void onAudioPositionAdvancing(final long j) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1010, new h6.s.a() { // from class: m6.j1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).z0(aVarR0, j);
            }
        });
    }

    @Override // e6.z.d
    public final void onAudioSessionIdChanged(final int i) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 21, new h6.s.a() { // from class: m6.v0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).N(aVarR0, i);
            }
        });
    }

    @Override // m6.a
    public final void onAudioSinkError(final Exception exc) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1014, new h6.s.a() { // from class: m6.c1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).u(aVarR0, exc);
            }
        });
    }

    @Override // m6.a
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1011, new h6.s.a() { // from class: m6.i1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).E(aVarR0, i, j, j2);
            }
        });
    }

    @Override // e6.z.d
    public void onAvailableCommandsChanged(final e6.z.b bVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 13, new h6.s.a() { // from class: m6.o1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).D(aVarL0, bVar);
            }
        });
    }

    @Override // f7.d.a
    public final void onBandwidthSample(final int i, final long j, final long j2) {
        final b.a aVarO0 = O0();
        U0(aVarO0, 1006, new h6.s.a() { // from class: m6.e1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).p(aVarO0, i, j, j2);
            }
        });
    }

    @Override // e6.z.d
    public void onCues(final List<g6.a> list) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 27, new h6.s.a() { // from class: m6.q
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).p0(aVarL0, list);
            }
        });
    }

    @Override // e6.z.d
    public void onDeviceInfoChanged(final e6.k kVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 29, new h6.s.a() { // from class: m6.p0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).l(aVarL0, kVar);
            }
        });
    }

    @Override // e6.z.d
    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 30, new h6.s.a() { // from class: m6.k0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).F(aVarL0, i, z);
            }
        });
    }

    @Override // b7.l0
    public final void onDownstreamFormatChanged(int i, b7.d0.b bVar, final b7.b0 b0Var) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1004, new h6.s.a() { // from class: m6.c0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).B(aVarP0, b0Var);
            }
        });
    }

    @Override // m6.a
    public final void onDroppedFrames(final int i, final long j) {
        final b.a aVarQ0 = Q0();
        U0(aVarQ0, 1018, new h6.s.a() { // from class: m6.i0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).S(aVarQ0, i, j);
            }
        });
    }

    @Override // e6.z.d
    public void onEvents(e6.z zVar, e6.z.c cVar) {
    }

    @Override // e6.z.d
    public final void onIsLoadingChanged(final boolean z) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 3, new h6.s.a() { // from class: m6.u0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.X(aVarL0, z, (b) obj);
            }
        });
    }

    @Override // e6.z.d
    public void onIsPlayingChanged(final boolean z) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 7, new h6.s.a() { // from class: m6.i
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).v(aVarL0, z);
            }
        });
    }

    @Override // b7.l0
    public final void onLoadCanceled(int i, b7.d0.b bVar, final b7.y yVar, final b7.b0 b0Var) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1002, new h6.s.a() { // from class: m6.m0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).j(aVarP0, yVar, b0Var);
            }
        });
    }

    @Override // b7.l0
    public final void onLoadCompleted(int i, b7.d0.b bVar, final b7.y yVar, final b7.b0 b0Var) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1001, new h6.s.a() { // from class: m6.r0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).i0(aVarP0, yVar, b0Var);
            }
        });
    }

    @Override // b7.l0
    public final void onLoadError(int i, b7.d0.b bVar, final b7.y yVar, final b7.b0 b0Var, final IOException iOException, final boolean z) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1003, new h6.s.a() { // from class: m6.h0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).d(aVarP0, yVar, b0Var, iOException, z);
            }
        });
    }

    @Override // b7.l0
    public final void onLoadStarted(int i, b7.d0.b bVar, final b7.y yVar, final b7.b0 b0Var, final int i2) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, new h6.s.a() { // from class: m6.e0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.J(aVarP0, yVar, b0Var, i2, (b) obj);
            }
        });
    }

    @Override // e6.z.d
    public void onLoadingChanged(boolean z) {
    }

    @Override // e6.z.d
    public final void onMediaItemTransition(final e6.r rVar, final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 1, new h6.s.a() { // from class: m6.q1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).U(aVarL0, rVar, i);
            }
        });
    }

    @Override // e6.z.d
    public void onMediaMetadataChanged(final e6.t tVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 14, new h6.s.a() { // from class: m6.j0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).k0(aVarL0, tVar);
            }
        });
    }

    @Override // e6.z.d
    public final void onMetadata(final e6.u uVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 28, new h6.s.a() { // from class: m6.h
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).e(aVarL0, uVar);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 5, new h6.s.a() { // from class: m6.o
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).Q(aVarL0, z, i);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlaybackParametersChanged(final e6.y yVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 12, new h6.s.a() { // from class: m6.c
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).j0(aVarL0, yVar);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlaybackStateChanged(final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 4, new h6.s.a() { // from class: m6.t
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).Z(aVarL0, i);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 6, new h6.s.a() { // from class: m6.k
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).R(aVarL0, i);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlayerError(final e6.x xVar) {
        final b.a aVarS0 = S0(xVar);
        U0(aVarS0, 10, new h6.s.a() { // from class: m6.s
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).b0(aVarS0, xVar);
            }
        });
    }

    @Override // e6.z.d
    public void onPlayerErrorChanged(final e6.x xVar) {
        final b.a aVarS0 = S0(xVar);
        U0(aVarS0, 10, new h6.s.a() { // from class: m6.m
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).G(aVarS0, xVar);
            }
        });
    }

    @Override // e6.z.d
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, -1, new h6.s.a() { // from class: m6.f
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).w0(aVarL0, z, i);
            }
        });
    }

    @Override // e6.z.d
    public void onPositionDiscontinuity(int i) {
    }

    @Override // m6.a
    public final void onRenderedFirstFrame(final Object obj, final long j) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 26, new h6.s.a() { // from class: m6.z0
            @Override // h6.s.a
            public final void invoke(Object obj2) {
                ((b) obj2).t0(aVarR0, obj, j);
            }
        });
    }

    @Override // e6.z.d
    public final void onRepeatModeChanged(final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 8, new h6.s.a() { // from class: m6.x
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).n(aVarL0, i);
            }
        });
    }

    @Override // e6.z.d
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 9, new h6.s.a() { // from class: m6.d1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).a0(aVarL0, z);
            }
        });
    }

    @Override // e6.z.d
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 23, new h6.s.a() { // from class: m6.h1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).w(aVarR0, z);
            }
        });
    }

    @Override // e6.z.d
    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 24, new h6.s.a() { // from class: m6.b0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).q(aVarR0, i, i2);
            }
        });
    }

    @Override // e6.z.d
    public final void onTimelineChanged(e6.d0 d0Var, final int i) {
        this.d.l((e6.z) com.google.common.base.s.s(this.g));
        final b.a aVarL0 = L0();
        U0(aVarL0, 0, new h6.s.a() { // from class: m6.p1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).f(aVarL0, i);
            }
        });
    }

    @Override // e6.z.d
    public void onTrackSelectionParametersChanged(final e6.g0 g0Var) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 19, new h6.s.a() { // from class: m6.g1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).c0(aVarL0, g0Var);
            }
        });
    }

    @Override // e6.z.d
    public void onTracksChanged(final e6.h0 h0Var) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 2, new h6.s.a() { // from class: m6.n
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).V(aVarL0, h0Var);
            }
        });
    }

    @Override // b7.l0
    public final void onUpstreamDiscarded(int i, b7.d0.b bVar, final b7.b0 b0Var) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1005, new h6.s.a() { // from class: m6.a1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).o0(aVarP0, b0Var);
            }
        });
    }

    @Override // m6.a
    public final void onVideoCodecError(final Exception exc) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1030, new h6.s.a() { // from class: m6.d
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).Y(aVarR0, exc);
            }
        });
    }

    @Override // m6.a
    public final void onVideoDecoderInitialized(final String str, final long j, final long j2) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1016, new h6.s.a() { // from class: m6.a0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.y(aVarR0, str, j2, j, (b) obj);
            }
        });
    }

    @Override // m6.a
    public final void onVideoDecoderReleased(final String str) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1019, new h6.s.a() { // from class: m6.l
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).A0(aVarR0, str);
            }
        });
    }

    @Override // m6.a
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final b.a aVarQ0 = Q0();
        U0(aVarQ0, 1021, new h6.s.a() { // from class: m6.l0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).O(aVarQ0, j, i);
            }
        });
    }

    @Override // e6.z.d
    public final void onVideoSizeChanged(final e6.m0 m0Var) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 25, new h6.s.a() { // from class: m6.w0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.I(aVarR0, m0Var, (b) obj);
            }
        });
    }

    @Override // e6.z.d
    public final void onVolumeChanged(final float f) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 22, new h6.s.a() { // from class: m6.r1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).v0(aVarR0, f);
            }
        });
    }

    @Override // m6.a
    public void p(final int i) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 1034, new h6.s.a() { // from class: m6.r
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).f0(aVarL0, i);
            }
        });
    }

    @Override // q6.t
    public final void r(int i, b7.d0.b bVar) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1027, new h6.s.a() { // from class: m6.b1
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).d0(aVarP0);
            }
        });
    }

    @Override // m6.a
    public void release() {
        ((h6.p) com.google.common.base.s.s(this.h)).post(new Runnable() { // from class: m6.w
            @Override // java.lang.Runnable
            public final void run() {
                this.a.T0();
            }
        });
    }

    @Override // m6.a
    public void s(final int i, final int i2, final boolean z) {
        final b.a aVarR0 = R0();
        U0(aVarR0, 1033, new h6.s.a() { // from class: m6.p
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).s(aVarR0, i, i2, z);
            }
        });
    }

    @Override // m6.a
    public void t(final e6.z zVar, Looper looper) {
        com.google.common.base.s.y(this.g == null || this.d.b.isEmpty());
        this.g = (e6.z) com.google.common.base.s.s(zVar);
        this.h = this.a.createHandler(looper, null);
        this.f = this.f.d(looper, this.a, new h6.s.b() { // from class: m6.e
            @Override // h6.s.b
            public final void a(Object obj, e6.n nVar) {
                b bVar = (b) obj;
                bVar.h(zVar, new b.C0256b(nVar, this.a.e));
            }
        });
    }

    @Override // q6.t
    public final void u(int i, b7.d0.b bVar, final int i2) {
        final b.a aVarP0 = P0(i, bVar);
        U0(aVarP0, 1022, new h6.s.a() { // from class: m6.o0
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.z(aVarP0, i2, (b) obj);
            }
        });
    }

    @Override // e6.z.d
    public final void onPositionDiscontinuity(final e6.z.e eVar, final e6.z.e eVar2, final int i) {
        if (i == 1) {
            this.i = false;
        }
        this.d.j((e6.z) com.google.common.base.s.s(this.g));
        final b.a aVarL0 = L0();
        U0(aVarL0, 11, new h6.s.a() { // from class: m6.v
            @Override // h6.s.a
            public final void invoke(Object obj) {
                s1.g0(aVarL0, i, eVar, eVar2, (b) obj);
            }
        });
    }

    @Override // e6.z.d
    public void onCues(final g6.c cVar) {
        final b.a aVarL0 = L0();
        U0(aVarL0, 27, new h6.s.a() { // from class: m6.y
            @Override // h6.s.a
            public final void invoke(Object obj) {
                ((b) obj).e0(aVarL0, cVar);
            }
        });
    }

    @Override // e6.z.d
    public void onRenderedFirstFrame() {
    }
}
