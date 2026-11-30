package g6;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class s1 implements g6.a {
    private final z5.i a;
    private final x5.d0.b b;
    private final x5.d0.c c;
    private final a d;
    private final SparseArray<b.a> e;
    private z5.u<b> f = new z5.u<>(z5.t0.Y());
    private x5.z g;
    private z5.r h;
    private boolean i;

    private static final class a {
        private final x5.d0.b a;
        private com.google.common.collect.j0<z6.d0.b> b = com.google.common.collect.j0.w();
        private com.google.common.collect.l0<z6.d0.b, x5.d0> c = com.google.common.collect.l0.n();
        private z6.d0.b d;
        private z6.d0.b e;
        private z6.d0.b f;

        public a(x5.d0.b bVar) {
            this.a = bVar;
        }

        private void b(com.google.common.collect.l0.a<z6.d0.b, x5.d0> aVar, z6.d0.b bVar, x5.d0 d0Var) {
            if (bVar == null) {
                return;
            }
            if (d0Var.b(bVar.a) != -1) {
                aVar.g(bVar, d0Var);
                return;
            }
            x5.d0 d0Var2 = (x5.d0) this.c.get(bVar);
            if (d0Var2 != null) {
                aVar.g(bVar, d0Var2);
            }
        }

        private static z6.d0.b c(x5.z zVar, com.google.common.collect.j0<z6.d0.b> j0Var, z6.d0.b bVar, x5.d0.b bVar2) {
            x5.d0 d0VarT = zVar.T();
            int iW = zVar.w();
            Object objM = d0VarT.q() ? null : d0VarT.m(iW);
            int iD = (zVar.h() || d0VarT.q()) ? -1 : d0VarT.f(iW, bVar2).d(z5.t0.U0(zVar.getCurrentPosition()) - bVar2.o());
            for (int i = 0; i < j0Var.size(); i++) {
                z6.d0.b bVar3 = (z6.d0.b) j0Var.get(i);
                if (i(bVar3, objM, zVar.h(), zVar.o(), zVar.z(), iD)) {
                    return bVar3;
                }
            }
            if (j0Var.isEmpty() && bVar != null && i(bVar, objM, zVar.h(), zVar.o(), zVar.z(), iD)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(z6.d0.b bVar, Object obj, boolean z, int i, int i2, int i3) {
            if (!bVar.a.equals(obj)) {
                return false;
            }
            if (z && bVar.b == i && bVar.c == i2) {
                return true;
            }
            return !z && bVar.b == -1 && bVar.e == i3;
        }

        private void m(x5.d0 d0Var) {
            com.google.common.collect.l0.a<z6.d0.b, x5.d0> aVarB = com.google.common.collect.l0.b();
            if (this.b.isEmpty()) {
                b(aVarB, this.e, d0Var);
                if (!Objects.equals(this.f, this.e)) {
                    b(aVarB, this.f, d0Var);
                }
                if (!Objects.equals(this.d, this.e) && !Objects.equals(this.d, this.f)) {
                    b(aVarB, this.d, d0Var);
                }
            } else {
                for (int i = 0; i < this.b.size(); i++) {
                    b(aVarB, (z6.d0.b) this.b.get(i), d0Var);
                }
                if (!this.b.contains(this.d)) {
                    b(aVarB, this.d, d0Var);
                }
            }
            this.c = aVarB.d();
        }

        public z6.d0.b d() {
            return this.d;
        }

        public z6.d0.b e() {
            if (this.b.isEmpty()) {
                return null;
            }
            return (z6.d0.b) com.google.common.collect.r0.h(this.b);
        }

        public x5.d0 f(z6.d0.b bVar) {
            return (x5.d0) this.c.get(bVar);
        }

        public z6.d0.b g() {
            return this.e;
        }

        public z6.d0.b h() {
            return this.f;
        }

        public void j(x5.z zVar) {
            this.d = c(zVar, this.b, this.e, this.a);
        }

        public void k(List<z6.d0.b> list, z6.d0.b bVar, x5.z zVar) {
            this.b = com.google.common.collect.j0.q(list);
            if (!list.isEmpty()) {
                this.e = list.get(0);
                this.f = (z6.d0.b) com.google.common.base.p.s(bVar);
            }
            if (this.d == null) {
                this.d = c(zVar, this.b, this.e, this.a);
            }
            m(zVar.T());
        }

        public void l(x5.z zVar) {
            this.d = c(zVar, this.b, this.e, this.a);
            m(zVar.T());
        }
    }

    public s1(z5.i iVar) {
        this.a = (z5.i) com.google.common.base.p.s(iVar);
        x5.d0.b bVar = new x5.d0.b();
        this.b = bVar;
        this.c = new x5.d0.c();
        this.d = new a(bVar);
        this.e = new SparseArray<>();
    }

    public static /* synthetic */ void A0(b.a aVar, l6.h0 h0Var, b bVar) {
        bVar.onDrmKeysLoaded(aVar);
        bVar.onDrmKeysLoaded(aVar, h0Var);
    }

    public static /* synthetic */ void D(b.a aVar, String str, long j, long j2, b bVar) {
        bVar.onVideoDecoderInitialized(aVar, str, j);
        bVar.onVideoDecoderInitialized(aVar, str, j2, j);
    }

    public static /* synthetic */ void E(b.a aVar, int i, b bVar) {
        bVar.onDrmSessionAcquired(aVar);
        bVar.onDrmSessionAcquired(aVar, i);
    }

    public static /* synthetic */ void N(b.a aVar, x5.m0 m0Var, b bVar) {
        bVar.onVideoSizeChanged(aVar, m0Var);
        bVar.onVideoSizeChanged(aVar, m0Var.a, m0Var.b, 0, m0Var.d);
    }

    public static /* synthetic */ void O(b.a aVar, z6.y yVar, z6.b0 b0Var, int i, b bVar) {
        bVar.onLoadStarted(aVar, yVar, b0Var);
        bVar.onLoadStarted(aVar, yVar, b0Var, i);
    }

    private b.a S0(z6.d0.b bVar) {
        com.google.common.base.p.s(this.g);
        x5.d0 d0VarF = bVar == null ? null : this.d.f(bVar);
        if (bVar != null && d0VarF != null) {
            return R0(d0VarF, d0VarF.h(bVar.a, this.b).c, bVar);
        }
        int iJ0 = this.g.j0();
        x5.d0 d0VarT = this.g.T();
        if (iJ0 >= d0VarT.p()) {
            d0VarT = x5.d0.a;
        }
        return R0(d0VarT, iJ0, null);
    }

    private b.a T0() {
        return S0(this.d.e());
    }

    private b.a U0(int i, z6.d0.b bVar) {
        com.google.common.base.p.s(this.g);
        if (bVar != null) {
            return this.d.f(bVar) != null ? S0(bVar) : R0(x5.d0.a, i, bVar);
        }
        x5.d0 d0VarT = this.g.T();
        if (i >= d0VarT.p()) {
            d0VarT = x5.d0.a;
        }
        return R0(d0VarT, i, null);
    }

    private b.a V0() {
        return S0(this.d.g());
    }

    private b.a W0() {
        return S0(this.d.h());
    }

    private b.a X0(x5.x xVar) {
        z6.d0.b bVar;
        return (!(xVar instanceof androidx.media3.exoplayer.m) || (bVar = ((androidx.media3.exoplayer.m) xVar).o) == null) ? Q0() : S0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0() {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 1028, new z5.u.a() { // from class: g6.r1
            public final void invoke(Object obj) {
                ((b) obj).onPlayerReleased(aVarQ0);
            }
        });
        this.f.h();
    }

    public static /* synthetic */ void c0(b.a aVar, boolean z, b bVar) {
        bVar.onLoadingChanged(aVar, z);
        bVar.onIsLoadingChanged(aVar, z);
    }

    public static /* synthetic */ void l0(b.a aVar, int i, x5.z.e eVar, x5.z.e eVar2, b bVar) {
        bVar.onPositionDiscontinuity(aVar, i);
        bVar.onPositionDiscontinuity(aVar, eVar, eVar2, i);
    }

    public static /* synthetic */ void w0(b.a aVar, String str, long j, long j2, b bVar) {
        bVar.onAudioDecoderInitialized(aVar, str, j);
        bVar.onAudioDecoderInitialized(aVar, str, j2, j);
    }

    protected final b.a Q0() {
        return S0(this.d.d());
    }

    protected final b.a R0(x5.d0 d0Var, int i, z6.d0.b bVar) {
        z6.d0.b bVar2 = d0Var.q() ? null : bVar;
        long jElapsedRealtime = this.a.elapsedRealtime();
        boolean z = d0Var.equals(this.g.T()) && i == this.g.j0();
        long jB = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z) {
                jB = this.g.g0();
            } else if (!d0Var.q()) {
                jB = d0Var.n(i, this.c).b();
            }
        } else if (z && this.g.o() == bVar2.b && this.g.z() == bVar2.c) {
            jB = this.g.getCurrentPosition();
        }
        return new b.a(jElapsedRealtime, d0Var, i, bVar2, jB, this.g.T(), this.g.j0(), this.d.d(), this.g.getCurrentPosition(), this.g.i());
    }

    protected final void Z0(b.a aVar, int i, z5.u.a<b> aVar2) {
        this.e.put(i, aVar);
        this.f.j(i, aVar2);
    }

    @Override // l6.t
    public void a(int i, z6.d0.b bVar, final l6.h0 h0Var) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1023, new z5.u.a() { // from class: g6.q0
            public final void invoke(Object obj) {
                s1.A0(aVarU0, h0Var, (b) obj);
            }
        });
    }

    @Override // g6.a
    public void b(final h6.v.a aVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1031, new z5.u.a() { // from class: g6.a1
            public final void invoke(Object obj) {
                ((b) obj).onAudioTrackInitialized(aVarW0, aVar);
            }
        });
    }

    @Override // g6.a
    public final void c(final Exception exc) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1014, new z5.u.a() { // from class: g6.i1
            public final void invoke(Object obj) {
                ((b) obj).onAudioSinkError(aVarW0, exc);
            }
        });
    }

    @Override // g6.a
    public void d(final h6.v.a aVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1032, new z5.u.a() { // from class: g6.n1
            public final void invoke(Object obj) {
                ((b) obj).onAudioTrackReleased(aVarW0, aVar);
            }
        });
    }

    @Override // g6.a
    public final void e(final String str) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1012, new z5.u.a() { // from class: g6.e
            public final void invoke(Object obj) {
                ((b) obj).onAudioDecoderReleased(aVarW0, str);
            }
        });
    }

    @Override // g6.a
    public final void f(final String str, final long j, final long j2) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1008, new z5.u.a() { // from class: g6.q
            public final void invoke(Object obj) {
                s1.w0(aVarW0, str, j2, j, (b) obj);
            }
        });
    }

    @Override // g6.a
    public final void g(final f6.c cVar) {
        final b.a aVarV0 = V0();
        Z0(aVarV0, 1013, new z5.u.a() { // from class: g6.v0
            public final void invoke(Object obj) {
                ((b) obj).onAudioDisabled(aVarV0, cVar);
            }
        });
    }

    @Override // g6.a
    public final void h(final Exception exc) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1029, new z5.u.a() { // from class: g6.h0
            public final void invoke(Object obj) {
                ((b) obj).onAudioCodecError(aVarW0, exc);
            }
        });
    }

    @Override // g6.a
    public final void i(final f6.c cVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1007, new z5.u.a() { // from class: g6.p0
            public final void invoke(Object obj) {
                ((b) obj).onAudioEnabled(aVarW0, cVar);
            }
        });
    }

    @Override // g6.a
    public final void j(final androidx.media3.common.a aVar, final f6.d dVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1009, new z5.u.a() { // from class: g6.e1
            public final void invoke(Object obj) {
                ((b) obj).onAudioInputFormatChanged(aVarW0, aVar, dVar);
            }
        });
    }

    @Override // g6.a
    public final void k(final long j) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1010, new z5.u.a() { // from class: g6.m1
            public final void invoke(Object obj) {
                ((b) obj).onAudioPositionAdvancing(aVarW0, j);
            }
        });
    }

    @Override // g6.a
    public final void l(final int i, final long j, final long j2) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1011, new z5.u.a() { // from class: g6.l1
            public final void invoke(Object obj) {
                ((b) obj).onAudioUnderrun(aVarW0, i, j, j2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.upstream.d.a
    public final void m(final int i, final long j, final long j2) {
        final b.a aVarT0 = T0();
        Z0(aVarT0, 1006, new z5.u.a() { // from class: g6.m0
            public final void invoke(Object obj) {
                ((b) obj).onBandwidthEstimate(aVarT0, i, j, j2);
            }
        });
    }

    @Override // l6.t
    public final void n(int i, z6.d0.b bVar) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1026, new z5.u.a() { // from class: g6.x0
            public final void invoke(Object obj) {
                ((b) obj).onDrmKeysRemoved(aVarU0);
            }
        });
    }

    @Override // l6.t
    public final void o(int i, z6.d0.b bVar, final Exception exc) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, BmLocated.HALF_TOP, new z5.u.a() { // from class: g6.y0
            public final void invoke(Object obj) {
                ((b) obj).onDrmSessionManagerError(aVarU0, exc);
            }
        });
    }

    public final void onAudioAttributesChanged(final x5.c cVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 20, new z5.u.a() { // from class: g6.m
            public final void invoke(Object obj) {
                ((b) obj).onAudioAttributesChanged(aVarW0, cVar);
            }
        });
    }

    public final void onAudioSessionIdChanged(final int i) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 21, new z5.u.a() { // from class: g6.c1
            public final void invoke(Object obj) {
                ((b) obj).onAudioSessionIdChanged(aVarW0, i);
            }
        });
    }

    public void onAvailableCommandsChanged(final x5.z.b bVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 13, new z5.u.a() { // from class: g6.f
            public final void invoke(Object obj) {
                ((b) obj).onAvailableCommandsChanged(aVarQ0, bVar);
            }
        });
    }

    public void onCues(final List<y5.a> list) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 27, new z5.u.a() { // from class: g6.w
            public final void invoke(Object obj) {
                ((b) obj).onCues(aVarQ0, (List<y5.a>) list);
            }
        });
    }

    public void onDeviceInfoChanged(final x5.k kVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 29, new z5.u.a() { // from class: g6.w0
            public final void invoke(Object obj) {
                ((b) obj).onDeviceInfoChanged(aVarQ0, kVar);
            }
        });
    }

    public void onDeviceVolumeChanged(final int i, final boolean z) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 30, new z5.u.a() { // from class: g6.s0
            public final void invoke(Object obj) {
                ((b) obj).onDeviceVolumeChanged(aVarQ0, i, z);
            }
        });
    }

    @Override // z6.l0
    public final void onDownstreamFormatChanged(int i, z6.d0.b bVar, final z6.b0 b0Var) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1004, new z5.u.a() { // from class: g6.n0
            public final void invoke(Object obj) {
                ((b) obj).onDownstreamFormatChanged(aVarU0, b0Var);
            }
        });
    }

    @Override // g6.a
    public final void onDroppedFrames(final int i, final long j) {
        final b.a aVarV0 = V0();
        Z0(aVarV0, 1018, new z5.u.a() { // from class: g6.r0
            public final void invoke(Object obj) {
                ((b) obj).onDroppedVideoFrames(aVarV0, i, j);
            }
        });
    }

    public void onEvents(x5.z zVar, x5.z.c cVar) {
    }

    public final void onIsLoadingChanged(final boolean z) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 3, new z5.u.a() { // from class: g6.d
            public final void invoke(Object obj) {
                s1.c0(aVarQ0, z, (b) obj);
            }
        });
    }

    public void onIsPlayingChanged(final boolean z) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 7, new z5.u.a() { // from class: g6.p
            public final void invoke(Object obj) {
                ((b) obj).onIsPlayingChanged(aVarQ0, z);
            }
        });
    }

    @Override // z6.l0
    public final void onLoadCanceled(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1002, new z5.u.a() { // from class: g6.z
            public final void invoke(Object obj) {
                ((b) obj).onLoadCanceled(aVarU0, yVar, b0Var);
            }
        });
    }

    @Override // z6.l0
    public final void onLoadCompleted(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1001, new z5.u.a() { // from class: g6.d0
            public final void invoke(Object obj) {
                ((b) obj).onLoadCompleted(aVarU0, yVar, b0Var);
            }
        });
    }

    @Override // z6.l0
    public final void onLoadError(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var, final IOException iOException, final boolean z) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1003, new z5.u.a() { // from class: g6.k
            public final void invoke(Object obj) {
                ((b) obj).onLoadError(aVarU0, yVar, b0Var, iOException, z);
            }
        });
    }

    @Override // z6.l0
    public final void onLoadStarted(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var, final int i2) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1000, new z5.u.a() { // from class: g6.p1
            public final void invoke(Object obj) {
                s1.O(aVarU0, yVar, b0Var, i2, (b) obj);
            }
        });
    }

    public void onLoadingChanged(boolean z) {
    }

    public final void onMediaItemTransition(final x5.r rVar, final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 1, new z5.u.a() { // from class: g6.h
            public final void invoke(Object obj) {
                ((b) obj).onMediaItemTransition(aVarQ0, rVar, i);
            }
        });
    }

    public void onMediaMetadataChanged(final x5.t tVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 14, new z5.u.a() { // from class: g6.o1
            public final void invoke(Object obj) {
                ((b) obj).onMediaMetadataChanged(aVarQ0, tVar);
            }
        });
    }

    public final void onMetadata(final x5.u uVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 28, new z5.u.a() { // from class: g6.o
            public final void invoke(Object obj) {
                ((b) obj).onMetadata(aVarQ0, uVar);
            }
        });
    }

    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 5, new z5.u.a() { // from class: g6.u
            public final void invoke(Object obj) {
                ((b) obj).onPlayWhenReadyChanged(aVarQ0, z, i);
            }
        });
    }

    public final void onPlaybackParametersChanged(final x5.y yVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 12, new z5.u.a() { // from class: g6.j0
            public final void invoke(Object obj) {
                ((b) obj).onPlaybackParametersChanged(aVarQ0, yVar);
            }
        });
    }

    public final void onPlaybackStateChanged(final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 4, new z5.u.a() { // from class: g6.b0
            public final void invoke(Object obj) {
                ((b) obj).onPlaybackStateChanged(aVarQ0, i);
            }
        });
    }

    public final void onPlaybackSuppressionReasonChanged(final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 6, new z5.u.a() { // from class: g6.r
            public final void invoke(Object obj) {
                ((b) obj).onPlaybackSuppressionReasonChanged(aVarQ0, i);
            }
        });
    }

    public final void onPlayerError(final x5.x xVar) {
        final b.a aVarX0 = X0(xVar);
        Z0(aVarX0, 10, new z5.u.a() { // from class: g6.a0
            public final void invoke(Object obj) {
                ((b) obj).onPlayerError(aVarX0, xVar);
            }
        });
    }

    public void onPlayerErrorChanged(final x5.x xVar) {
        final b.a aVarX0 = X0(xVar);
        Z0(aVarX0, 10, new z5.u.a() { // from class: g6.t
            public final void invoke(Object obj) {
                ((b) obj).onPlayerErrorChanged(aVarX0, xVar);
            }
        });
    }

    public final void onPlayerStateChanged(final boolean z, final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, -1, new z5.u.a() { // from class: g6.l
            public final void invoke(Object obj) {
                ((b) obj).onPlayerStateChanged(aVarQ0, z, i);
            }
        });
    }

    public void onPositionDiscontinuity(int i) {
    }

    @Override // g6.a
    public final void onRenderedFirstFrame(final Object obj, final long j) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 26, new z5.u.a() { // from class: g6.h1
            public final void invoke(Object obj2) {
                ((b) obj2).onRenderedFirstFrame(aVarW0, obj, j);
            }
        });
    }

    public final void onRepeatModeChanged(final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 8, new z5.u.a() { // from class: g6.f0
            public final void invoke(Object obj) {
                ((b) obj).onRepeatModeChanged(aVarQ0, i);
            }
        });
    }

    public final void onShuffleModeEnabledChanged(final boolean z) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 9, new z5.u.a() { // from class: g6.j1
            public final void invoke(Object obj) {
                ((b) obj).onShuffleModeChanged(aVarQ0, z);
            }
        });
    }

    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 23, new z5.u.a() { // from class: g6.k1
            public final void invoke(Object obj) {
                ((b) obj).onSkipSilenceEnabledChanged(aVarW0, z);
            }
        });
    }

    public final void onSurfaceSizeChanged(final int i, final int i2) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 24, new z5.u.a() { // from class: g6.l0
            public final void invoke(Object obj) {
                ((b) obj).onSurfaceSizeChanged(aVarW0, i, i2);
            }
        });
    }

    public final void onTimelineChanged(x5.d0 d0Var, final int i) {
        this.d.l((x5.z) com.google.common.base.p.s(this.g));
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 0, new z5.u.a() { // from class: g6.g
            public final void invoke(Object obj) {
                ((b) obj).onTimelineChanged(aVarQ0, i);
            }
        });
    }

    public void onTrackSelectionParametersChanged(final x5.g0 g0Var) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 19, new z5.u.a() { // from class: g6.q1
            public final void invoke(Object obj) {
                ((b) obj).onTrackSelectionParametersChanged(aVarQ0, g0Var);
            }
        });
    }

    public void onTracksChanged(final x5.h0 h0Var) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 2, new z5.u.a() { // from class: g6.u0
            public final void invoke(Object obj) {
                ((b) obj).onTracksChanged(aVarQ0, h0Var);
            }
        });
    }

    @Override // z6.l0
    public final void onUpstreamDiscarded(int i, z6.d0.b bVar, final z6.b0 b0Var) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1005, new z5.u.a() { // from class: g6.g0
            public final void invoke(Object obj) {
                ((b) obj).onUpstreamDiscarded(aVarU0, b0Var);
            }
        });
    }

    @Override // g6.a
    public final void onVideoCodecError(final Exception exc) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1030, new z5.u.a() { // from class: g6.j
            public final void invoke(Object obj) {
                ((b) obj).onVideoCodecError(aVarW0, exc);
            }
        });
    }

    @Override // g6.a
    public final void onVideoDecoderInitialized(final String str, final long j, final long j2) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1016, new z5.u.a() { // from class: g6.i0
            public final void invoke(Object obj) {
                s1.D(aVarW0, str, j2, j, (b) obj);
            }
        });
    }

    @Override // g6.a
    public final void onVideoDecoderReleased(final String str) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1019, new z5.u.a() { // from class: g6.s
            public final void invoke(Object obj) {
                ((b) obj).onVideoDecoderReleased(aVarW0, str);
            }
        });
    }

    @Override // g6.a
    public final void onVideoDisabled(final f6.c cVar) {
        final b.a aVarV0 = V0();
        Z0(aVarV0, 1020, new z5.u.a() { // from class: g6.o0
            public final void invoke(Object obj) {
                ((b) obj).onVideoDisabled(aVarV0, cVar);
            }
        });
    }

    @Override // g6.a
    public final void onVideoEnabled(final f6.c cVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1015, new z5.u.a() { // from class: g6.g1
            public final void invoke(Object obj) {
                ((b) obj).onVideoEnabled(aVarW0, cVar);
            }
        });
    }

    @Override // g6.a
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final b.a aVarV0 = V0();
        Z0(aVarV0, 1021, new z5.u.a() { // from class: g6.t0
            public final void invoke(Object obj) {
                ((b) obj).onVideoFrameProcessingOffset(aVarV0, j, i);
            }
        });
    }

    @Override // g6.a
    public final void onVideoInputFormatChanged(final androidx.media3.common.a aVar, final f6.d dVar) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1017, new z5.u.a() { // from class: g6.z0
            public final void invoke(Object obj) {
                ((b) obj).onVideoInputFormatChanged(aVarW0, aVar, dVar);
            }
        });
    }

    public final void onVideoSizeChanged(final x5.m0 m0Var) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 25, new z5.u.a() { // from class: g6.d1
            public final void invoke(Object obj) {
                s1.N(aVarW0, m0Var, (b) obj);
            }
        });
    }

    public final void onVolumeChanged(final float f) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 22, new z5.u.a() { // from class: g6.i
            public final void invoke(Object obj) {
                ((b) obj).onVolumeChanged(aVarW0, f);
            }
        });
    }

    @Override // g6.a
    public void p(b bVar) {
        this.f.i(bVar);
    }

    @Override // l6.t
    public final void r(int i, z6.d0.b bVar) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1025, new z5.u.a() { // from class: g6.b1
            public final void invoke(Object obj) {
                ((b) obj).onDrmKeysRestored(aVarU0);
            }
        });
    }

    @Override // g6.a
    public void release() {
        ((z5.r) com.google.common.base.p.s(this.h)).j(new Runnable() { // from class: g6.y
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Y0();
            }
        });
    }

    @Override // g6.a
    public void s(b bVar) {
        com.google.common.base.p.s(bVar);
        this.f.c(bVar);
    }

    @Override // g6.a
    public final void t() {
        if (this.i) {
            return;
        }
        final b.a aVarQ0 = Q0();
        this.i = true;
        Z0(aVarQ0, -1, new z5.u.a() { // from class: g6.c
            public final void invoke(Object obj) {
                ((b) obj).onSeekStarted(aVarQ0);
            }
        });
    }

    @Override // g6.a
    public final void u(List<z6.d0.b> list, z6.d0.b bVar) {
        this.d.k(list, bVar, (x5.z) com.google.common.base.p.s(this.g));
    }

    @Override // g6.a
    public void v(final int i) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 1034, new z5.u.a() { // from class: g6.x
            public final void invoke(Object obj) {
                ((b) obj).onDroppedSeeksWhileScrubbing(aVarQ0, i);
            }
        });
    }

    @Override // g6.a
    public void w(final x5.z zVar, Looper looper) {
        com.google.common.base.p.y(this.g == null || this.d.b.isEmpty());
        this.g = (x5.z) com.google.common.base.p.s(zVar);
        this.h = this.a.c(looper, (Handler.Callback) null);
        this.f = this.f.d(looper, this.a, new z5.u.b() { // from class: g6.n
            public final void a(Object obj, x5.n nVar) {
                b bVar = (b) obj;
                bVar.onEvents(zVar, new b.C0176b(nVar, this.a.e));
            }
        });
    }

    @Override // l6.t
    public final void x(int i, z6.d0.b bVar, final int i2) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1022, new z5.u.a() { // from class: g6.c0
            public final void invoke(Object obj) {
                s1.E(aVarU0, i2, (b) obj);
            }
        });
    }

    @Override // g6.a
    public void y(final int i, final int i2, final boolean z) {
        final b.a aVarW0 = W0();
        Z0(aVarW0, 1033, new z5.u.a() { // from class: g6.v
            public final void invoke(Object obj) {
                ((b) obj).onRendererReadyChanged(aVarW0, i, i2, z);
            }
        });
    }

    @Override // l6.t
    public final void z(int i, z6.d0.b bVar) {
        final b.a aVarU0 = U0(i, bVar);
        Z0(aVarU0, 1027, new z5.u.a() { // from class: g6.k0
            public final void invoke(Object obj) {
                ((b) obj).onDrmSessionReleased(aVarU0);
            }
        });
    }

    public final void onPositionDiscontinuity(final x5.z.e eVar, final x5.z.e eVar2, final int i) {
        if (i == 1) {
            this.i = false;
        }
        this.d.j((x5.z) com.google.common.base.p.s(this.g));
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 11, new z5.u.a() { // from class: g6.e0
            public final void invoke(Object obj) {
                s1.l0(aVarQ0, i, eVar, eVar2, (b) obj);
            }
        });
    }

    public void onCues(final y5.c cVar) {
        final b.a aVarQ0 = Q0();
        Z0(aVarQ0, 27, new z5.u.a() { // from class: g6.f1
            public final void invoke(Object obj) {
                ((b) obj).onCues(aVarQ0, cVar);
            }
        });
    }

    public void onRenderedFirstFrame() {
    }
}
