package S0;

import K0.C0405l;
import N0.C0574a;
import N0.InterfaceC0576c;
import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: renamed from: S0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0619o0 implements InterfaceC0590a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0576c f4072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K0.E.b f4073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K0.E.c f4074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseArray<InterfaceC0592b.a> f4076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private N0.l<InterfaceC0592b> f4077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private K0.A f4078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private N0.i f4079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4080i;

    /* JADX INFO: renamed from: S0.o0$a */
    /* JADX INFO: compiled from: DefaultAnalyticsCollector.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K0.E.b f4081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v5.t<androidx.media3.exoplayer.source.r.b> f4082b = v5.t.z();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v5.u<androidx.media3.exoplayer.source.r.b, K0.E> f4083c = v5.u.l();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.exoplayer.source.r.b f4084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.media3.exoplayer.source.r.b f4085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.media3.exoplayer.source.r.b f4086f;

        public a(K0.E.b bVar) {
            this.f4081a = bVar;
        }

        private void b(v5.u.a<androidx.media3.exoplayer.source.r.b, K0.E> aVar, androidx.media3.exoplayer.source.r.b bVar, K0.E e5) {
            if (bVar == null) {
                return;
            }
            if (e5.b(bVar.f11312a) != -1) {
                aVar.f(bVar, e5);
                return;
            }
            K0.E e6 = (K0.E) this.f4083c.get(bVar);
            if (e6 != null) {
                aVar.f(bVar, e6);
            }
        }

        private static androidx.media3.exoplayer.source.r.b c(K0.A a5, v5.t<androidx.media3.exoplayer.source.r.b> tVar, androidx.media3.exoplayer.source.r.b bVar, K0.E.b bVar2) {
            K0.E eP0 = a5.p0();
            int iA0 = a5.A0();
            Object objM = eP0.q() ? null : eP0.m(iA0);
            int iD = (a5.X() || eP0.q()) ? -1 : eP0.f(iA0, bVar2).d(N0.G.L0(a5.R0()) - bVar2.n());
            for (int i5 = 0; i5 < tVar.size(); i5++) {
                androidx.media3.exoplayer.source.r.b bVar3 = (androidx.media3.exoplayer.source.r.b) tVar.get(i5);
                if (i(bVar3, objM, a5.X(), a5.j0(), a5.E0(), iD)) {
                    return bVar3;
                }
            }
            if (tVar.isEmpty() && bVar != null && i(bVar, objM, a5.X(), a5.j0(), a5.E0(), iD)) {
                return bVar;
            }
            return null;
        }

        private static boolean i(androidx.media3.exoplayer.source.r.b bVar, Object obj, boolean z4, int i5, int i6, int i7) {
            if (!bVar.f11312a.equals(obj)) {
                return false;
            }
            if (z4 && bVar.f11313b == i5 && bVar.f11314c == i6) {
                return true;
            }
            return !z4 && bVar.f11313b == -1 && bVar.f11316e == i7;
        }

        private void m(K0.E e5) {
            v5.u.a<androidx.media3.exoplayer.source.r.b, K0.E> aVarA = v5.u.a();
            if (this.f4082b.isEmpty()) {
                b(aVarA, this.f4085e, e5);
                if (!u5.k.a(this.f4086f, this.f4085e)) {
                    b(aVarA, this.f4086f, e5);
                }
                if (!u5.k.a(this.f4084d, this.f4085e) && !u5.k.a(this.f4084d, this.f4086f)) {
                    b(aVarA, this.f4084d, e5);
                }
            } else {
                for (int i5 = 0; i5 < this.f4082b.size(); i5++) {
                    b(aVarA, (androidx.media3.exoplayer.source.r.b) this.f4082b.get(i5), e5);
                }
                if (!this.f4082b.contains(this.f4084d)) {
                    b(aVarA, this.f4084d, e5);
                }
            }
            this.f4083c = aVarA.c();
        }

        public androidx.media3.exoplayer.source.r.b d() {
            return this.f4084d;
        }

        public androidx.media3.exoplayer.source.r.b e() {
            if (this.f4082b.isEmpty()) {
                return null;
            }
            return (androidx.media3.exoplayer.source.r.b) v5.w.d(this.f4082b);
        }

        public K0.E f(androidx.media3.exoplayer.source.r.b bVar) {
            return (K0.E) this.f4083c.get(bVar);
        }

        public androidx.media3.exoplayer.source.r.b g() {
            return this.f4085e;
        }

        public androidx.media3.exoplayer.source.r.b h() {
            return this.f4086f;
        }

        public void j(K0.A a5) {
            this.f4084d = c(a5, this.f4082b, this.f4085e, this.f4081a);
        }

        public void k(List<androidx.media3.exoplayer.source.r.b> list, androidx.media3.exoplayer.source.r.b bVar, K0.A a5) {
            this.f4082b = v5.t.v(list);
            if (!list.isEmpty()) {
                this.f4085e = list.get(0);
                this.f4086f = (androidx.media3.exoplayer.source.r.b) C0574a.e(bVar);
            }
            if (this.f4084d == null) {
                this.f4084d = c(a5, this.f4082b, this.f4085e, this.f4081a);
            }
            m(a5.p0());
        }

        public void l(K0.A a5) {
            this.f4084d = c(a5, this.f4082b, this.f4085e, this.f4081a);
            m(a5.p0());
        }
    }

    public C0619o0(InterfaceC0576c interfaceC0576c) {
        this.f4072a = (InterfaceC0576c) C0574a.e(interfaceC0576c);
        this.f4077f = new N0.l<>(N0.G.R(), interfaceC0576c, new N0.l.b() { // from class: S0.u
            @Override // N0.l.b
            public final void a(Object obj, K0.q qVar) {
                C0619o0.v1((InterfaceC0592b) obj, qVar);
            }
        });
        K0.E.b bVar = new K0.E.b();
        this.f4073b = bVar;
        this.f4074c = new K0.E.c();
        this.f4075d = new a(bVar);
        this.f4076e = new SparseArray<>();
    }

    private InterfaceC0592b.a D1(androidx.media3.exoplayer.source.r.b bVar) {
        C0574a.e(this.f4078g);
        K0.E eF = bVar == null ? null : this.f4075d.f(bVar);
        if (bVar != null && eF != null) {
            return C1(eF, eF.h(bVar.f11312a, this.f4073b).f1572c, bVar);
        }
        int iK0 = this.f4078g.K0();
        K0.E eP0 = this.f4078g.p0();
        if (iK0 >= eP0.p()) {
            eP0 = K0.E.f1561a;
        }
        return C1(eP0, iK0, null);
    }

    private InterfaceC0592b.a E1() {
        return D1(this.f4075d.e());
    }

    private InterfaceC0592b.a F1(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        C0574a.e(this.f4078g);
        if (bVar != null) {
            return this.f4075d.f(bVar) != null ? D1(bVar) : C1(K0.E.f1561a, i5, bVar);
        }
        K0.E eP0 = this.f4078g.p0();
        if (i5 >= eP0.p()) {
            eP0 = K0.E.f1561a;
        }
        return C1(eP0, i5, null);
    }

    private InterfaceC0592b.a G1() {
        return D1(this.f4075d.g());
    }

    private InterfaceC0592b.a H1() {
        return D1(this.f4075d.h());
    }

    private InterfaceC0592b.a I1(PlaybackException playbackException) {
        androidx.media3.exoplayer.source.r.b bVar;
        return (!(playbackException instanceof ExoPlaybackException) || (bVar = ((ExoPlaybackException) playbackException).f10076o) == null) ? B1() : D1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J1() {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 1028, new N0.l.a() { // from class: S0.P
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).S(aVarB1);
            }
        });
        this.f4077f.i();
    }

    public static /* synthetic */ void T0(InterfaceC0592b.a aVar, boolean z4, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.o0(aVar, z4);
        interfaceC0592b.p0(aVar, z4);
    }

    public static /* synthetic */ void j1(InterfaceC0592b.a aVar, String str, long j5, long j6, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.T(aVar, str, j5);
        interfaceC0592b.f0(aVar, str, j6, j5);
    }

    public static /* synthetic */ void t0(InterfaceC0592b.a aVar, K0.L l5, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.M(aVar, l5);
        interfaceC0592b.h(aVar, l5.f1736a, l5.f1737b, l5.f1738c, l5.f1739d);
    }

    public static /* synthetic */ void u0(InterfaceC0592b.a aVar, String str, long j5, long j6, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.D(aVar, str, j5);
        interfaceC0592b.u(aVar, str, j6, j5);
    }

    public static /* synthetic */ void u1(InterfaceC0592b.a aVar, int i5, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.c(aVar);
        interfaceC0592b.x(aVar, i5);
    }

    public static /* synthetic */ void v0(InterfaceC0592b.a aVar, int i5, K0.A.e eVar, K0.A.e eVar2, InterfaceC0592b interfaceC0592b) {
        interfaceC0592b.E(aVar, i5);
        interfaceC0592b.y(aVar, eVar, eVar2, i5);
    }

    @Override // S0.InterfaceC0590a
    public final void A(final long j5, final int i5) {
        final InterfaceC0592b.a aVarG1 = G1();
        K1(aVarG1, 1021, new N0.l.a() { // from class: S0.v
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).s0(aVarG1, j5, i5);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void B(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1001, new N0.l.a() { // from class: S0.W
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).Z(aVarF1, iVar, jVar);
            }
        });
    }

    protected final InterfaceC0592b.a B1() {
        return D1(this.f4075d.d());
    }

    @Override // S0.InterfaceC0590a
    public final void C(List<androidx.media3.exoplayer.source.r.b> list, androidx.media3.exoplayer.source.r.b bVar) {
        this.f4075d.k(list, bVar, (K0.A) C0574a.e(this.f4078g));
    }

    @RequiresNonNull({"player"})
    protected final InterfaceC0592b.a C1(K0.E e5, int i5, androidx.media3.exoplayer.source.r.b bVar) {
        androidx.media3.exoplayer.source.r.b bVar2 = e5.q() ? null : bVar;
        long jC = this.f4072a.c();
        boolean z4 = e5.equals(this.f4078g.p0()) && i5 == this.f4078g.K0();
        long jB = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z4) {
                jB = this.f4078g.G0();
            } else if (!e5.q()) {
                jB = e5.n(i5, this.f4074c).b();
            }
        } else if (z4 && this.f4078g.j0() == bVar2.f11313b && this.f4078g.E0() == bVar2.f11314c) {
            jB = this.f4078g.R0();
        }
        return new InterfaceC0592b.a(jC, e5, i5, bVar2, jB, this.f4078g.p0(), this.f4078g.K0(), this.f4075d.d(), this.f4078g.R0(), this.f4078g.Z());
    }

    @Override // S0.InterfaceC0590a
    public void D(InterfaceC0592b interfaceC0592b) {
        C0574a.e(interfaceC0592b);
        this.f4077f.c(interfaceC0592b);
    }

    @Override // b1.d.a
    public final void E(final int i5, final long j5, final long j6) {
        final InterfaceC0592b.a aVarE1 = E1();
        K1(aVarE1, 1006, new N0.l.a() { // from class: S0.a0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).U(aVarE1, i5, j5, j6);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void F() {
        if (this.f4080i) {
            return;
        }
        final InterfaceC0592b.a aVarB1 = B1();
        this.f4080i = true;
        K1(aVarB1, -1, new N0.l.a() { // from class: S0.D
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).j(aVarB1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void G(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1002, new N0.l.a() { // from class: S0.U
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).c0(aVarF1, iVar, jVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void H(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1023, new N0.l.a() { // from class: S0.j0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).H(aVarF1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void I(int i5, androidx.media3.exoplayer.source.r.b bVar, final int i6) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1022, new N0.l.a() { // from class: S0.c0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.u1(aVarF1, i6, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void K(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1026, new N0.l.a() { // from class: S0.h0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).s(aVarF1);
            }
        });
    }

    protected final void K1(InterfaceC0592b.a aVar, int i5, N0.l.a<InterfaceC0592b> aVar2) {
        this.f4076e.put(i5, aVar);
        this.f4077f.k(i5, aVar2);
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void L(int i5, androidx.media3.exoplayer.source.r.b bVar, final Exception exc) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1024, new N0.l.a() { // from class: S0.d0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).i0(aVarF1, exc);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void M(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1025, new N0.l.a() { // from class: S0.i0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).L(aVarF1);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void N(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar, final IOException iOException, final boolean z4) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1003, new N0.l.a() { // from class: S0.T
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).j0(aVarF1, iVar, jVar, iOException, z4);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public void O(final K0.A a5, Looper looper) {
        C0574a.g(this.f4078g == null || this.f4075d.f4082b.isEmpty());
        this.f4078g = (K0.A) C0574a.e(a5);
        this.f4079h = this.f4072a.e(looper, null);
        this.f4077f = this.f4077f.e(looper, new N0.l.b() { // from class: S0.g
            @Override // N0.l.b
            public final void a(Object obj, K0.q qVar) {
                InterfaceC0592b interfaceC0592b = (InterfaceC0592b) obj;
                interfaceC0592b.o(a5, new InterfaceC0592b.C0045b(qVar, this.f4038a.f4076e));
            }
        });
    }

    @Override // K0.A.d
    public final void P(final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 8, new N0.l.a() { // from class: S0.I
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).a0(aVarB1, i5);
            }
        });
    }

    @Override // K0.A.d
    public final void Q(final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 6, new N0.l.a() { // from class: S0.m
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).d0(aVarB1, i5);
            }
        });
    }

    @Override // K0.A.d
    public final void S(final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 4, new N0.l.a() { // from class: S0.z
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).R(aVarB1, i5);
            }
        });
    }

    @Override // K0.A.d
    public final void T(final boolean z4) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 9, new N0.l.a() { // from class: S0.Z
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).O(aVarB1, z4);
            }
        });
    }

    @Override // K0.A.d
    public final void U(K0.E e5, final int i5) {
        this.f4075d.l((K0.A) C0574a.e(this.f4078g));
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 0, new N0.l.a() { // from class: S0.n0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).K(aVarB1, i5);
            }
        });
    }

    @Override // K0.A.d
    public final void V(final K0.u uVar, final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 1, new N0.l.a() { // from class: S0.d
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).p(aVarB1, uVar, i5);
            }
        });
    }

    @Override // K0.A.d
    public void W(final C0405l c0405l) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 29, new N0.l.a() { // from class: S0.A
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).n(aVarB1, c0405l);
            }
        });
    }

    @Override // K0.A.d
    public void X(final int i5, final boolean z4) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 30, new N0.l.a() { // from class: S0.r
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).b(aVarB1, i5, z4);
            }
        });
    }

    @Override // K0.A.d
    public void Z(final K0.A.b bVar) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 13, new N0.l.a() { // from class: S0.m0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).G(aVarB1, bVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public void a() {
        ((N0.i) C0574a.i(this.f4079h)).h(new Runnable() { // from class: S0.H
            @Override // java.lang.Runnable
            public final void run() {
                this.f3958a.J1();
            }
        });
    }

    @Override // K0.A.d
    public final void a0(final PlaybackException playbackException) {
        final InterfaceC0592b.a aVarI1 = I1(playbackException);
        K1(aVarI1, 10, new N0.l.a() { // from class: S0.w
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).A(aVarI1, playbackException);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public void b(final AudioSink.a aVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1031, new N0.l.a() { // from class: S0.C
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).g0(aVarH1, aVar);
            }
        });
    }

    @Override // K0.A.d
    public final void b0(final int i5, final int i6) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 24, new N0.l.a() { // from class: S0.N
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).B(aVarH1, i5, i6);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public void c(final AudioSink.a aVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1032, new N0.l.a() { // from class: S0.e0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).Q(aVarH1, aVar);
            }
        });
    }

    @Override // K0.A.d
    public final void d(final boolean z4) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 23, new N0.l.a() { // from class: S0.S
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).a(aVarH1, z4);
            }
        });
    }

    @Override // K0.A.d
    public final void d0(final boolean z4) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 3, new N0.l.a() { // from class: S0.k0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.T0(aVarB1, z4, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void e(final Exception exc) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1014, new N0.l.a() { // from class: S0.M
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).d(aVarH1, exc);
            }
        });
    }

    @Override // K0.A.d
    public final void e0(final K0.A.e eVar, final K0.A.e eVar2, final int i5) {
        if (i5 == 1) {
            this.f4080i = false;
        }
        this.f4075d.j((K0.A) C0574a.e(this.f4078g));
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 11, new N0.l.a() { // from class: S0.F
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.v0(aVarB1, i5, eVar, eVar2, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // K0.A.d
    public final void f(final K0.L l5) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 25, new N0.l.a() { // from class: S0.X
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.t0(aVarH1, l5, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // K0.A.d
    public void f0(final K0.H h5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 19, new N0.l.a() { // from class: S0.b0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).C(aVarB1, h5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void g(final R0.b bVar) {
        final InterfaceC0592b.a aVarG1 = G1();
        K1(aVarG1, 1013, new N0.l.a() { // from class: S0.x
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).l0(aVarG1, bVar);
            }
        });
    }

    @Override // K0.A.d
    public final void g0(final boolean z4, final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, -1, new N0.l.a() { // from class: S0.h
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).b0(aVarB1, z4, i5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void h(final String str) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1019, new N0.l.a() { // from class: S0.o
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).e0(aVarH1, str);
            }
        });
    }

    @Override // K0.A.d
    public void h0(final PlaybackException playbackException) {
        final InterfaceC0592b.a aVarI1 = I1(playbackException);
        K1(aVarI1, 10, new N0.l.a() { // from class: S0.q
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).q0(aVarI1, playbackException);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void i(final K0.r rVar, final R0.c cVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1009, new N0.l.a() { // from class: S0.E
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).w(aVarH1, rVar, cVar);
            }
        });
    }

    @Override // K0.A.d
    public final void i0(final boolean z4, final int i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 5, new N0.l.a() { // from class: S0.s
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).h0(aVarB1, z4, i5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void j(final String str, final long j5, final long j6) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1016, new N0.l.a() { // from class: S0.L
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.u0(aVarH1, str, j6, j5, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void j0(int i5, androidx.media3.exoplayer.source.r.b bVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1027, new N0.l.a() { // from class: S0.f0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).N(aVarF1);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void k(final R0.b bVar) {
        final InterfaceC0592b.a aVarG1 = G1();
        K1(aVarG1, 1020, new N0.l.a() { // from class: S0.y
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).z(aVarG1, bVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void k0(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.j jVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1004, new N0.l.a() { // from class: S0.O
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).X(aVarF1, jVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void l(final String str) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1012, new N0.l.a() { // from class: S0.l0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).P(aVarH1, str);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void m(final String str, final long j5, final long j6) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1008, new N0.l.a() { // from class: S0.l
            @Override // N0.l.a
            public final void invoke(Object obj) {
                C0619o0.j1(aVarH1, str, j6, j5, (InterfaceC0592b) obj);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void m0(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
        final InterfaceC0592b.a aVarF1 = F1(i5, bVar);
        K1(aVarF1, 1000, new N0.l.a() { // from class: S0.Q
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).F(aVarF1, iVar, jVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void n(final K0.r rVar, final R0.c cVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1017, new N0.l.a() { // from class: S0.B
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).t(aVarH1, rVar, cVar);
            }
        });
    }

    @Override // K0.A.d
    public void n0(final K0.I i5) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 2, new N0.l.a() { // from class: S0.n
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).Y(aVarB1, i5);
            }
        });
    }

    @Override // K0.A.d
    public void o(final M0.b bVar) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 27, new N0.l.a() { // from class: S0.J
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).k(aVarB1, bVar);
            }
        });
    }

    @Override // K0.A.d
    public void o0(final K0.w wVar) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 14, new N0.l.a() { // from class: S0.V
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).r0(aVarB1, wVar);
            }
        });
    }

    @Override // K0.A.d
    public void p(final List<M0.a> list) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 27, new N0.l.a() { // from class: S0.t
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).e(aVarB1, list);
            }
        });
    }

    @Override // K0.A.d
    public void p0(final boolean z4) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 7, new N0.l.a() { // from class: S0.k
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).f(aVarB1, z4);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void q(final long j5) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1010, new N0.l.a() { // from class: S0.j
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).r(aVarH1, j5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void r(final Exception exc) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1030, new N0.l.a() { // from class: S0.e
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).W(aVarH1, exc);
            }
        });
    }

    @Override // K0.A.d
    public final void s(final K0.z zVar) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 12, new N0.l.a() { // from class: S0.c
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).J(aVarB1, zVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void t(final int i5, final long j5) {
        final InterfaceC0592b.a aVarG1 = G1();
        K1(aVarG1, 1018, new N0.l.a() { // from class: S0.p
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).n0(aVarG1, i5, j5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void u(final R0.b bVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1007, new N0.l.a() { // from class: S0.g0
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).m(aVarH1, bVar);
            }
        });
    }

    @Override // K0.A.d
    public final void v(final K0.x xVar) {
        final InterfaceC0592b.a aVarB1 = B1();
        K1(aVarB1, 28, new N0.l.a() { // from class: S0.i
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).i(aVarB1, xVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void w(final Object obj, final long j5) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 26, new N0.l.a() { // from class: S0.Y
            @Override // N0.l.a
            public final void invoke(Object obj2) {
                ((InterfaceC0592b) obj2).l(aVarH1, obj, j5);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void x(final R0.b bVar) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1015, new N0.l.a() { // from class: S0.G
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).v(aVarH1, bVar);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void y(final Exception exc) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1029, new N0.l.a() { // from class: S0.K
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).g(aVarH1, exc);
            }
        });
    }

    @Override // S0.InterfaceC0590a
    public final void z(final int i5, final long j5, final long j6) {
        final InterfaceC0592b.a aVarH1 = H1();
        K1(aVarH1, 1011, new N0.l.a() { // from class: S0.f
            @Override // N0.l.a
            public final void invoke(Object obj) {
                ((InterfaceC0592b) obj).I(aVarH1, i5, j5, j6);
            }
        });
    }

    @Override // K0.A.d
    public void Y() {
    }

    @Override // K0.A.d
    public void R(boolean z4) {
    }

    @Override // K0.A.d
    public void c0(int i5) {
    }

    public static /* synthetic */ void v1(InterfaceC0592b interfaceC0592b, K0.q qVar) {
    }

    @Override // K0.A.d
    public void l0(K0.A a5, K0.A.c cVar) {
    }
}
