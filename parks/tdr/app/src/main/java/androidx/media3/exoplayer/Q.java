package androidx.media3.exoplayer;

import N0.C0574a;
import N0.InterfaceC0576c;
import S0.InterfaceC0590a;
import S0.u1;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ExoPlayerImplInternal.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class Q implements Handler.Callback, androidx.media3.exoplayer.source.q.a, a1.C.a, l0.d, C0875g.a, n0.a {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final long f10129q0 = N0.G.h1(10000);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private e f10130A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f10131B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f10132C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f10133D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f10134E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f10136G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f10137H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private boolean f10138I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f10139J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f10140V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f10141W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f10142X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private h f10143Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private long f10144Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0[] f10145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<p0> f10146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q0[] f10147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p002a1.C f10148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p002a1.D f10149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S f10150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p008b1.d f10151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final N0.i f10152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final HandlerThread f10153i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private long f10154i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Looper f10155j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f10156j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final K0.E.c f10157k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f10158k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final K0.E.b f10159l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ExoPlaybackException f10160l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f10161m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private long f10162m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f10163n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final C0875g f10165o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ExoPlayer.c f10166o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayList<d> f10167p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC0576c f10169q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final f f10170r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final X f10171s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final l0 f10172t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final R0.n f10173u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f10174v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final u1 f10175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f10176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private R0.r f10177y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private m0 f10178z;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f10164n0 = -9223372036854775807L;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private long f10135F = -9223372036854775807L;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private K0.E f10168p0 = K0.E.f1561a;

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    class a implements p0.a {
        a() {
        }

        @Override // androidx.media3.exoplayer.p0.a
        public void a() {
            Q.this.f10140V = true;
        }

        @Override // androidx.media3.exoplayer.p0.a
        public void b() {
            if (Q.this.f10176x || Q.this.f10141W) {
                Q.this.f10152h.i(2);
            }
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<l0.c> f10180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Y0.r f10181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f10183d;

        /* synthetic */ b(List list, Y0.r rVar, int i5, long j5, a aVar) {
            this(list, rVar, i5, j5);
        }

        private b(List<l0.c> list, Y0.r rVar, int i5, long j5) {
            this.f10180a = list;
            this.f10181b = rVar;
            this.f10182c = i5;
            this.f10183d = j5;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Y0.r f10187d;
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n0 f10188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f10190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f10191d;

        public d(n0 n0Var) {
            this.f10188a = n0Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            Object obj = this.f10191d;
            if ((obj == null) != (dVar.f10191d == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i5 = this.f10189b - dVar.f10189b;
            return i5 != 0 ? i5 : N0.G.m(this.f10190c, dVar.f10190c);
        }

        public void b(int i5, long j5, Object obj) {
            this.f10189b = i5;
            this.f10190c = j5;
            this.f10191d = obj;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m0 f10193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10194c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10195d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10196e;

        public e(m0 m0Var) {
            this.f10193b = m0Var;
        }

        public void b(int i5) {
            this.f10192a |= i5 > 0;
            this.f10194c += i5;
        }

        public void c(m0 m0Var) {
            this.f10192a |= this.f10193b != m0Var;
            this.f10193b = m0Var;
        }

        public void d(int i5) {
            if (this.f10195d && this.f10196e != 5) {
                C0574a.a(i5 == 5);
                return;
            }
            this.f10192a = true;
            this.f10195d = true;
            this.f10196e = i5;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    public interface f {
        void a(e eVar);
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.b f10197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f10200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f10201e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f10202f;

        public g(androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, boolean z4, boolean z5, boolean z6) {
            this.f10197a = bVar;
            this.f10198b = j5;
            this.f10199c = j6;
            this.f10200d = z4;
            this.f10201e = z5;
            this.f10202f = z6;
        }
    }

    /* JADX INFO: compiled from: ExoPlayerImplInternal.java */
    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K0.E f10203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10205c;

        public h(K0.E e5, int i5, long j5) {
            this.f10203a = e5;
            this.f10204b = i5;
            this.f10205c = j5;
        }
    }

    public Q(p0[] p0VarArr, p002a1.C c5, p002a1.D d5, S s5, p008b1.d dVar, int i5, boolean z4, InterfaceC0590a interfaceC0590a, R0.r rVar, R0.n nVar, long j5, boolean z5, boolean z6, Looper looper, InterfaceC0576c interfaceC0576c, f fVar, u1 u1Var, Looper looper2, ExoPlayer.c cVar) {
        this.f10170r = fVar;
        this.f10145a = p0VarArr;
        this.f10148d = c5;
        this.f10149e = d5;
        this.f10150f = s5;
        this.f10151g = dVar;
        this.f10137H = i5;
        this.f10138I = z4;
        this.f10177y = rVar;
        this.f10173u = nVar;
        this.f10174v = j5;
        this.f10162m0 = j5;
        this.f10132C = z5;
        this.f10176x = z6;
        this.f10169q = interfaceC0576c;
        this.f10175w = u1Var;
        this.f10166o0 = cVar;
        this.f10161m = s5.b(u1Var);
        this.f10163n = s5.e(u1Var);
        m0 m0VarK = m0.k(d5);
        this.f10178z = m0VarK;
        this.f10130A = new e(m0VarK);
        this.f10147c = new q0[p0VarArr.length];
        q0.a aVarD = c5.d();
        for (int i6 = 0; i6 < p0VarArr.length; i6++) {
            p0VarArr[i6].m(i6, u1Var, interfaceC0576c);
            this.f10147c[i6] = p0VarArr[i6].J();
            if (aVarD != null) {
                this.f10147c[i6].K(aVarD);
            }
        }
        this.f10165o = new C0875g(this, interfaceC0576c);
        this.f10167p = new ArrayList<>();
        this.f10146b = v5.U.h();
        this.f10157k = new K0.E.c();
        this.f10159l = new K0.E.b();
        c5.e(this, dVar);
        this.f10158k0 = true;
        N0.i iVarE = interfaceC0576c.e(looper, null);
        this.f10171s = new X(interfaceC0590a, iVarE, new U.a() { // from class: androidx.media3.exoplayer.P
            @Override // androidx.media3.exoplayer.U.a
            public final U a(V v4, long j6) {
                return this.f10128a.q(v4, j6);
            }
        }, cVar);
        this.f10172t = new l0(this, interfaceC0590a, iVarE, u1Var);
        if (looper2 != null) {
            this.f10153i = null;
            this.f10155j = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.f10153i = handlerThread;
            handlerThread.start();
            this.f10155j = handlerThread.getLooper();
        }
        this.f10152h = interfaceC0576c.e(this.f10155j, this);
    }

    private v5.t<K0.x> A(p002a1.x[] xVarArr) {
        v5.t.a aVar = new v5.t.a();
        boolean z4 = false;
        for (p002a1.x xVar : xVarArr) {
            if (xVar != null) {
                K0.x xVar2 = xVar.a(0).f1905k;
                if (xVar2 == null) {
                    aVar.h(new K0.x(new K0.x.b[0]));
                } else {
                    aVar.h(xVar2);
                    z4 = true;
                }
            }
        }
        return z4 ? aVar.k() : v5.t.z();
    }

    private static boolean A0(d dVar, K0.E e5, K0.E e6, int i5, boolean z4, K0.E.c cVar, K0.E.b bVar) {
        Object obj = dVar.f10191d;
        if (obj == null) {
            Pair<Object, Long> pairD0 = D0(e5, new h(dVar.f10188a.h(), dVar.f10188a.d(), dVar.f10188a.f() == Long.MIN_VALUE ? -9223372036854775807L : N0.G.L0(dVar.f10188a.f())), false, i5, z4, cVar, bVar);
            if (pairD0 == null) {
                return false;
            }
            dVar.b(e5.b(pairD0.first), ((Long) pairD0.second).longValue(), pairD0.first);
            if (dVar.f10188a.f() == Long.MIN_VALUE) {
                z0(e5, dVar, cVar, bVar);
            }
            return true;
        }
        int iB = e5.b(obj);
        if (iB == -1) {
            return false;
        }
        if (dVar.f10188a.f() == Long.MIN_VALUE) {
            z0(e5, dVar, cVar, bVar);
            return true;
        }
        dVar.f10189b = iB;
        e6.h(dVar.f10191d, bVar);
        if (bVar.f1575f && e6.n(bVar.f1572c, cVar).f1606n == e6.b(dVar.f10191d)) {
            Pair<Object, Long> pairJ = e5.j(cVar, bVar, e5.h(dVar.f10191d, bVar).f1572c, dVar.f10190c + bVar.n());
            dVar.b(e5.b(pairJ.first), ((Long) pairJ.second).longValue(), pairJ.first);
        }
        return true;
    }

    private long B() {
        m0 m0Var = this.f10178z;
        return D(m0Var.f10778a, m0Var.f10779b.f11312a, m0Var.f10796s);
    }

    private void B0(K0.E e5, K0.E e6) {
        if (e5.q() && e6.q()) {
            return;
        }
        int size = this.f10167p.size() - 1;
        while (size >= 0) {
            K0.E e7 = e5;
            K0.E e8 = e6;
            if (!A0(this.f10167p.get(size), e7, e8, this.f10137H, this.f10138I, this.f10157k, this.f10159l)) {
                this.f10167p.get(size).f10188a.k(false);
                this.f10167p.remove(size);
            }
            size--;
            e5 = e7;
            e6 = e8;
        }
        Collections.sort(this.f10167p);
    }

    private static K0.r[] C(p002a1.x xVar) {
        int length = xVar != null ? xVar.length() : 0;
        K0.r[] rVarArr = new K0.r[length];
        for (int i5 = 0; i5 < length; i5++) {
            rVarArr[i5] = xVar.a(i5);
        }
        return rVarArr;
    }

    private static g C0(K0.E e5, m0 m0Var, h hVar, X x4, int i5, boolean z4, K0.E.c cVar, K0.E.b bVar) {
        int i6;
        long j5;
        int iA;
        long jLongValue;
        boolean z5;
        boolean z6;
        boolean z7;
        int iA2;
        boolean z8;
        K0.E e6;
        K0.E.b bVar2;
        long j6;
        int i7;
        long jLongValue2;
        int iA3;
        boolean z9;
        boolean z10;
        boolean z11;
        if (e5.q()) {
            return new g(m0.l(), 0L, -9223372036854775807L, false, true, false);
        }
        androidx.media3.exoplayer.source.r.b bVar3 = m0Var.f10779b;
        Object obj = bVar3.f11312a;
        boolean zX = X(m0Var, bVar);
        long jG = (m0Var.f10779b.b() || zX) ? m0Var.f10780c : m0Var.f10796s;
        if (hVar != null) {
            i6 = -1;
            j5 = -9223372036854775807L;
            Pair<Object, Long> pairD0 = D0(e5, hVar, true, i5, z4, cVar, bVar);
            if (pairD0 == null) {
                iA3 = e5.a(z4);
                jLongValue2 = jG;
                z9 = false;
                z10 = false;
                z11 = true;
            } else {
                if (hVar.f10205c == -9223372036854775807L) {
                    iA3 = e5.h(pairD0.first, bVar).f1572c;
                    jLongValue2 = jG;
                    z9 = false;
                } else {
                    obj = pairD0.first;
                    jLongValue2 = ((Long) pairD0.second).longValue();
                    iA3 = -1;
                    z9 = true;
                }
                z10 = m0Var.f10782e == 4;
                z11 = false;
            }
            iA = iA3;
            jG = jLongValue2;
            z7 = z9;
            z5 = z10;
            z6 = z11;
        } else {
            i6 = -1;
            j5 = -9223372036854775807L;
            if (m0Var.f10778a.q()) {
                iA = e5.a(z4);
            } else if (e5.b(obj) == -1) {
                int iE0 = E0(cVar, bVar, i5, z4, obj, m0Var.f10778a, e5);
                if (iE0 == -1) {
                    iA2 = e5.a(z4);
                    z8 = true;
                } else {
                    iA2 = iE0;
                    z8 = false;
                }
                iA = iA2;
                obj = obj;
                jG = jG;
                z6 = z8;
                z5 = false;
                z7 = false;
            } else if (jG == -9223372036854775807L) {
                iA = e5.h(obj, bVar).f1572c;
                obj = obj;
            } else if (zX) {
                m0Var.f10778a.h(bVar3.f11312a, bVar);
                if (m0Var.f10778a.n(bVar.f1572c, cVar).f1606n == m0Var.f10778a.b(bVar3.f11312a)) {
                    Pair<Object, Long> pairJ = e5.j(cVar, bVar, e5.h(obj, bVar).f1572c, bVar.n() + jG);
                    obj = pairJ.first;
                    jLongValue = ((Long) pairJ.second).longValue();
                } else {
                    obj = obj;
                    jLongValue = jG;
                }
                jG = jLongValue;
                iA = -1;
                z5 = false;
                z6 = false;
                z7 = true;
            } else {
                obj = obj;
                iA = -1;
                z5 = false;
                z6 = false;
                z7 = false;
            }
            z5 = false;
            z6 = false;
            z7 = false;
        }
        if (iA != i6) {
            bVar2 = bVar;
            Pair<Object, Long> pairJ2 = e5.j(cVar, bVar2, iA, -9223372036854775807L);
            e6 = e5;
            obj = pairJ2.first;
            jG = ((Long) pairJ2.second).longValue();
            j6 = j5;
        } else {
            e6 = e5;
            bVar2 = bVar;
            j6 = jG;
        }
        androidx.media3.exoplayer.source.r.b bVarK = x4.K(e6, obj, jG);
        int i8 = bVarK.f11316e;
        boolean z12 = bVar3.f11312a.equals(obj) && !bVar3.b() && !bVarK.b() && (i8 == i6 || ((i7 = bVar3.f11316e) != i6 && i8 >= i7));
        long j7 = j6;
        androidx.media3.exoplayer.source.r.b bVar4 = bVarK;
        boolean zT = T(zX, bVar3, jG, bVar4, e6.h(obj, bVar2), j7);
        if (z12 || zT) {
            bVar4 = bVar3;
        }
        if (bVar4.b()) {
            if (bVar4.equals(bVar3)) {
                jG = m0Var.f10796s;
            } else {
                e6.h(bVar4.f11312a, bVar2);
                jG = bVar4.f11314c == bVar2.k(bVar4.f11313b) ? bVar2.g() : 0L;
            }
        }
        return new g(bVar4, jG, j7, z5, z6, z7);
    }

    private long D(K0.E e5, Object obj, long j5) {
        e5.n(e5.h(obj, this.f10159l).f1572c, this.f10157k);
        K0.E.c cVar = this.f10157k;
        if (cVar.f1598f != -9223372036854775807L && cVar.f()) {
            K0.E.c cVar2 = this.f10157k;
            if (cVar2.f1601i) {
                return N0.G.L0(cVar2.a() - this.f10157k.f1598f) - (j5 + this.f10159l.n());
            }
        }
        return -9223372036854775807L;
    }

    private static Pair<Object, Long> D0(K0.E e5, h hVar, boolean z4, int i5, boolean z5, K0.E.c cVar, K0.E.b bVar) {
        K0.E e6;
        int iE0;
        K0.E e7 = hVar.f10203a;
        if (e5.q()) {
            return null;
        }
        if (e7.q()) {
            e6 = e7;
            e6 = e5;
        }
        try {
            e6 = e7;
            Pair<Object, Long> pairJ = e6.j(cVar, bVar, hVar.f10204b, hVar.f10205c);
            K0.E e8 = e6;
            if (e5.equals(e8)) {
                return pairJ;
            }
            if (e5.b(pairJ.first) != -1) {
                return (e8.h(pairJ.first, bVar).f1575f && e8.n(bVar.f1572c, cVar).f1606n == e8.b(pairJ.first)) ? e5.j(cVar, bVar, e5.h(pairJ.first, bVar).f1572c, hVar.f10205c) : pairJ;
            }
            if (z4 && (iE0 = E0(cVar, bVar, i5, z5, pairJ.first, e8, e5)) != -1) {
                return e5.j(cVar, bVar, iE0, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private long E() {
        U u4 = this.f10171s.u();
        if (u4 == null) {
            return 0L;
        }
        long jM = u4.m();
        if (!u4.f10225d) {
            return jM;
        }
        int i5 = 0;
        while (true) {
            p0[] p0VarArr = this.f10145a;
            if (i5 >= p0VarArr.length) {
                return jM;
            }
            if (V(p0VarArr[i5]) && this.f10145a[i5].j() == u4.f10224c[i5]) {
                long jQ = this.f10145a[i5].Q();
                if (jQ == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                jM = Math.max(jQ, jM);
            }
            i5++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    static int E0(K0.E.c cVar, K0.E.b bVar, int i5, boolean z4, Object obj, K0.E e5, K0.E e6) {
        K0.E.b bVar2;
        Object obj2 = e5.n(e5.h(obj, bVar).f1572c, cVar).f1593a;
        int i6 = 0;
        for (int i7 = 0; i7 < e6.p(); i7++) {
            if (e6.n(i7, cVar).f1593a.equals(obj2)) {
                return i7;
            }
        }
        int iB = e5.b(obj);
        int i8 = e5.i();
        int iD = iB;
        int iB2 = -1;
        while (i6 < i8 && iB2 == -1) {
            K0.E.c cVar2 = cVar;
            bVar2 = bVar;
            int i9 = i5;
            boolean z5 = z4;
            K0.E e7 = e5;
            iD = e7.d(iD, bVar2, cVar2, i9, z5);
            if (iD == -1) {
                if (iB2 == -1) {
                    return -1;
                }
                return e6.f(iB2, bVar2).f1572c;
            }
            iB2 = e6.b(e7.m(iD));
            i6++;
            e5 = e7;
            bVar = bVar2;
            cVar = cVar2;
            i5 = i9;
            z4 = z5;
        }
        bVar2 = bVar;
        if (iB2 == -1) {
            return -1;
        }
        return e6.f(iB2, bVar2).f1572c;
    }

    private Pair<androidx.media3.exoplayer.source.r.b, Long> F(K0.E e5) {
        if (e5.q()) {
            return Pair.create(m0.l(), 0L);
        }
        Pair<Object, Long> pairJ = e5.j(this.f10157k, this.f10159l, e5.a(this.f10138I), -9223372036854775807L);
        androidx.media3.exoplayer.source.r.b bVarK = this.f10171s.K(e5, pairJ.first, 0L);
        long jLongValue = ((Long) pairJ.second).longValue();
        if (bVarK.b()) {
            e5.h(bVarK.f11312a, this.f10159l);
            jLongValue = bVarK.f11314c == this.f10159l.k(bVarK.f11313b) ? this.f10159l.g() : 0L;
        }
        return Pair.create(bVarK, Long.valueOf(jLongValue));
    }

    private void F0(long j5) {
        long jMin = (this.f10178z.f10782e != 3 || (!this.f10176x && k1())) ? f10129q0 : 1000L;
        if (this.f10176x && k1()) {
            for (p0 p0Var : this.f10145a) {
                if (V(p0Var)) {
                    jMin = Math.min(jMin, N0.G.h1(p0Var.H(this.f10144Z, this.f10154i0)));
                }
            }
        }
        this.f10152h.j(2, j5 + jMin);
    }

    private long H() {
        return I(this.f10178z.f10794q);
    }

    private void H0(boolean z4) throws ExoPlaybackException {
        androidx.media3.exoplayer.source.r.b bVar = this.f10171s.t().f10227f.f10237a;
        long jK0 = K0(bVar, this.f10178z.f10796s, true, false);
        if (jK0 != this.f10178z.f10796s) {
            m0 m0Var = this.f10178z;
            this.f10178z = Q(bVar, jK0, m0Var.f10780c, m0Var.f10781d, z4, 5);
        }
    }

    private long I(long j5) {
        U uM = this.f10171s.m();
        if (uM == null) {
            return 0L;
        }
        return Math.max(0L, j5 - uM.z(this.f10144Z));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #1 {all -> 0x00a4, blocks: (B:22:0x0097, B:24:0x00a1, B:30:0x00ad, B:32:0x00b3, B:33:0x00b6, B:35:0x00be, B:39:0x00d0, B:43:0x00d8), top: B:91:0x0097 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void I0(h hVar) throws Throwable {
        long jLongValue;
        androidx.media3.exoplayer.source.r.b bVarK;
        long j5;
        boolean z4;
        long j6;
        androidx.media3.exoplayer.source.r.b bVar;
        long j7;
        androidx.media3.exoplayer.source.r.b bVar2;
        U uT;
        long jK;
        m0 m0Var;
        int i5;
        int i6;
        long j8;
        androidx.media3.exoplayer.source.r.b bVar3;
        long j9;
        boolean z5;
        long jJ0;
        androidx.media3.exoplayer.source.r.b bVar4;
        long j10;
        Q q5 = this;
        q5.f10130A.b(1);
        Pair<Object, Long> pairD0 = D0(q5.f10178z.f10778a, hVar, true, q5.f10137H, q5.f10138I, q5.f10157k, q5.f10159l);
        try {
            if (pairD0 != null) {
                Object obj = pairD0.first;
                jLongValue = ((Long) pairD0.second).longValue();
                long j11 = hVar.f10205c == -9223372036854775807L ? -9223372036854775807L : jLongValue;
                bVarK = q5.f10171s.K(q5.f10178z.f10778a, obj, jLongValue);
                if (bVarK.b()) {
                    q5.f10178z.f10778a.h(bVarK.f11312a, q5.f10159l);
                    jLongValue = q5.f10159l.k(bVarK.f11313b) == bVarK.f11314c ? q5.f10159l.g() : 0L;
                    z4 = true;
                    j6 = j11;
                } else {
                    j5 = 0;
                    z4 = hVar.f10205c == -9223372036854775807L;
                    j6 = j11;
                }
                if (q5.f10178z.f10778a.q()) {
                    if (pairD0 == null) {
                        if (q5.f10178z.f10782e != 1) {
                            q5.h1(4);
                        }
                        q5.w0(false, true, false, true);
                    } else {
                        if (bVarK.equals(q5.f10178z.f10779b)) {
                            try {
                                uT = q5.f10171s.t();
                                if (uT == null && uT.f10225d && jLongValue != j5) {
                                    jK = uT.f10222a.k(jLongValue, q5.f10177y);
                                } else {
                                    jK = jLongValue;
                                }
                                bVar2 = bVarK;
                                try {
                                    if (N0.G.h1(jK) != N0.G.h1(q5.f10178z.f10796s) && ((i5 = (m0Var = q5.f10178z).f10782e) == 2 || i5 == 3)) {
                                        long j12 = m0Var.f10796s;
                                        i6 = 2;
                                        z4 = z4;
                                        j8 = j12;
                                        bVar3 = bVar2;
                                        j9 = j12;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z4 = z4;
                                    bVar = bVar2;
                                    j7 = jLongValue;
                                    q5.f10178z = q5.Q(bVar, j7, j6, j7, z4, 2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z4 = z4;
                                bVar2 = bVarK;
                            }
                        } else {
                            bVar2 = bVarK;
                            jK = jLongValue;
                        }
                        try {
                            if (q5.f10178z.f10782e == 4) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            jJ0 = q5.J0(bVar2, jK, z5);
                            z4 |= jLongValue != jJ0;
                            try {
                                m0 m0Var2 = q5.f10178z;
                                K0.E e5 = m0Var2.f10778a;
                                bVar4 = bVar2;
                                j10 = j6;
                                try {
                                    q5.w1(e5, bVar4, e5, m0Var2.f10779b, j10, true);
                                    bVar3 = bVar4;
                                    j6 = j10;
                                    j9 = jJ0;
                                    i6 = 2;
                                    j8 = j9;
                                    q5 = this;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bVar = bVar4;
                                    j6 = j10;
                                    j7 = jJ0;
                                    q5.f10178z = q5.Q(bVar, j7, j6, j7, z4, 2);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                bVar = bVar2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bVar = bVar2;
                            j7 = jLongValue;
                            q5.f10178z = q5.Q(bVar, j7, j6, j7, z4, 2);
                            throw th;
                        }
                    }
                    q5.f10178z = q5.Q(bVar3, j9, j6, j8, z4, i6);
                    return;
                }
                q5.f10143Y = hVar;
                z4 = z4;
                bVar3 = bVarK;
                j9 = jLongValue;
                i6 = 2;
                j8 = j9;
                q5 = this;
                q5.f10178z = q5.Q(bVar3, j9, j6, j8, z4, i6);
                return;
            }
            Pair<androidx.media3.exoplayer.source.r.b, Long> pairF = q5.F(q5.f10178z.f10778a);
            bVarK = (androidx.media3.exoplayer.source.r.b) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            z4 = !q5.f10178z.f10778a.q();
            j6 = -9223372036854775807L;
            if (q5.f10178z.f10778a.q()) {
                if (pairD0 == null) {
                    if (q5.f10178z.f10782e != 1) {
                        q5.h1(4);
                    }
                    q5.w0(false, true, false, true);
                } else {
                    if (bVarK.equals(q5.f10178z.f10779b)) {
                        uT = q5.f10171s.t();
                        if (uT == null) {
                            jK = jLongValue;
                        } else {
                            jK = jLongValue;
                        }
                        bVar2 = bVarK;
                        if (N0.G.h1(jK) != N0.G.h1(q5.f10178z.f10796s)) {
                        }
                    } else {
                        bVar2 = bVarK;
                        jK = jLongValue;
                    }
                    if (q5.f10178z.f10782e == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    jJ0 = q5.J0(bVar2, jK, z5);
                    z4 |= jLongValue != jJ0;
                    m0 m0Var3 = q5.f10178z;
                    K0.E e6 = m0Var3.f10778a;
                    bVar4 = bVar2;
                    j10 = j6;
                    q5.w1(e6, bVar4, e6, m0Var3.f10779b, j10, true);
                    bVar3 = bVar4;
                    j6 = j10;
                    j9 = jJ0;
                    i6 = 2;
                    j8 = j9;
                    q5 = this;
                }
                q5.f10178z = q5.Q(bVar3, j9, j6, j8, z4, i6);
                return;
            }
            q5.f10143Y = hVar;
            z4 = z4;
            bVar3 = bVarK;
            j9 = jLongValue;
            i6 = 2;
            j8 = j9;
            q5 = this;
            q5.f10178z = q5.Q(bVar3, j9, j6, j8, z4, i6);
            return;
        } catch (Throwable th6) {
            th = th6;
            z4 = z4;
            bVar = bVarK;
        }
        j5 = 0;
    }

    private void J(androidx.media3.exoplayer.source.q qVar) {
        if (this.f10171s.B(qVar)) {
            this.f10171s.E(this.f10144Z);
            Y();
        }
    }

    private long J0(androidx.media3.exoplayer.source.r.b bVar, long j5, boolean z4) throws ExoPlaybackException {
        return K0(bVar, j5, this.f10171s.t() != this.f10171s.u(), z4);
    }

    private void K(IOException iOException, int i5) {
        ExoPlaybackException exoPlaybackExceptionC = ExoPlaybackException.c(iOException, i5);
        U uT = this.f10171s.t();
        if (uT != null) {
            exoPlaybackExceptionC = exoPlaybackExceptionC.a(uT.f10227f.f10237a);
        }
        N0.m.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionC);
        p1(false, false);
        this.f10178z = this.f10178z.f(exoPlaybackExceptionC);
    }

    private long K0(androidx.media3.exoplayer.source.r.b bVar, long j5, boolean z4, boolean z5) throws ExoPlaybackException {
        q1();
        x1(false, true);
        if (z5 || this.f10178z.f10782e == 3) {
            h1(2);
        }
        U uT = this.f10171s.t();
        U uK = uT;
        while (uK != null && !bVar.equals(uK.f10227f.f10237a)) {
            uK = uK.k();
        }
        if (z4 || uT != uK || (uK != null && uK.A(j5) < 0)) {
            for (p0 p0Var : this.f10145a) {
                t(p0Var);
            }
            if (uK != null) {
                while (this.f10171s.t() != uK) {
                    this.f10171s.b();
                }
                this.f10171s.H(uK);
                uK.y(1000000000000L);
                w();
            }
        }
        if (uK != null) {
            this.f10171s.H(uK);
            if (!uK.f10225d) {
                uK.f10227f = uK.f10227f.b(j5);
            } else if (uK.f10226e) {
                j5 = uK.f10222a.g(j5);
                uK.f10222a.t(j5 - this.f10161m, this.f10163n);
            }
            y0(j5);
            Y();
        } else {
            this.f10171s.f();
            y0(j5);
        }
        L(false);
        this.f10152h.i(2);
        return j5;
    }

    private void L(boolean z4) {
        U uM = this.f10171s.m();
        androidx.media3.exoplayer.source.r.b bVar = uM == null ? this.f10178z.f10779b : uM.f10227f.f10237a;
        boolean zEquals = this.f10178z.f10788k.equals(bVar);
        if (!zEquals) {
            this.f10178z = this.f10178z.c(bVar);
        }
        m0 m0Var = this.f10178z;
        m0Var.f10794q = uM == null ? m0Var.f10796s : uM.j();
        this.f10178z.f10795r = H();
        if ((!zEquals || z4) && uM != null && uM.f10225d) {
            s1(uM.f10227f.f10237a, uM.o(), uM.p());
        }
    }

    private void L0(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.f() == -9223372036854775807L) {
            M0(n0Var);
            return;
        }
        if (this.f10178z.f10778a.q()) {
            this.f10167p.add(new d(n0Var));
            return;
        }
        d dVar = new d(n0Var);
        K0.E e5 = this.f10178z.f10778a;
        if (!A0(dVar, e5, e5, this.f10137H, this.f10138I, this.f10157k, this.f10159l)) {
            n0Var.k(false);
        } else {
            this.f10167p.add(dVar);
            Collections.sort(this.f10167p);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0194  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:82:0x0151  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    private void M(K0.E e5, boolean z4) throws Throwable {
        int i5;
        K0.E e6;
        long j5;
        Object obj;
        boolean z5;
        int i6;
        e5 = e5;
        g gVarC0 = C0(e5, this.f10178z, this.f10143Y, this.f10171s, this.f10137H, this.f10138I, this.f10157k, this.f10159l);
        androidx.media3.exoplayer.source.r.b bVar = gVarC0.f10197a;
        long j6 = gVarC0.f10199c;
        boolean z6 = gVarC0.f10200d;
        long jJ0 = gVarC0.f10198b;
        int i7 = 1;
        boolean z7 = (this.f10178z.f10779b.equals(bVar) && jJ0 == this.f10178z.f10796s) ? false : true;
        try {
            if (gVarC0.f10201e) {
                if (this.f10178z.f10782e != 1) {
                    h1(4);
                }
                w0(false, false, false, true);
            }
            for (p0 p0Var : this.f10145a) {
                p0Var.P(e5);
            }
            try {
                if (z7) {
                    i5 = 4;
                    i7 = -1;
                    if (!e5.q()) {
                        for (U uT = this.f10171s.t(); uT != null; uT = uT.k()) {
                            if (uT.f10227f.f10237a.equals(bVar)) {
                                uT.f10227f = this.f10171s.v(e5, uT.f10227f);
                                uT.B();
                            }
                        }
                        jJ0 = J0(bVar, jJ0, z6);
                    }
                } else {
                    try {
                        try {
                            i5 = 4;
                            i7 = -1;
                            try {
                                e5 = e5;
                                if (!this.f10171s.Q(e5, this.f10144Z, E())) {
                                    H0(false);
                                }
                            } catch (Throwable th) {
                                th = th;
                                e5 = e5;
                                e6 = e5;
                                m0 m0Var = this.f10178z;
                                K0.E e7 = m0Var.f10778a;
                                androidx.media3.exoplayer.source.r.b bVar2 = m0Var.f10779b;
                                if (gVarC0.f10202f) {
                                    j5 = jJ0;
                                } else {
                                    j5 = -9223372036854775807L;
                                }
                                w1(e6, bVar, e7, bVar2, j5, false);
                                if (z7 || j6 != this.f10178z.f10780c) {
                                    m0 m0Var2 = this.f10178z;
                                    obj = m0Var2.f10779b.f11312a;
                                    K0.E e8 = m0Var2.f10778a;
                                    if (z7 || !z4 || e8.q() || e8.h(obj, this.f10159l).f1575f) {
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    long j7 = this.f10178z.f10781d;
                                    if (e6.b(obj) == i7) {
                                        i6 = i5;
                                    } else {
                                        i6 = 3;
                                    }
                                    this.f10178z = Q(bVar, jJ0, j6, j7, z5, i6);
                                }
                                x0();
                                B0(e6, this.f10178z.f10778a);
                                this.f10178z = this.f10178z.j(e6);
                                if (!e6.q()) {
                                    this.f10143Y = null;
                                }
                                L(false);
                                this.f10152h.i(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i5 = 4;
                            i7 = -1;
                            e6 = e5;
                            m0 m0Var3 = this.f10178z;
                            K0.E e9 = m0Var3.f10778a;
                            androidx.media3.exoplayer.source.r.b bVar3 = m0Var3.f10779b;
                            if (gVarC0.f10202f) {
                                j5 = jJ0;
                            } else {
                                j5 = -9223372036854775807L;
                            }
                            w1(e6, bVar, e9, bVar3, j5, false);
                            if (z7) {
                                m0 m0Var4 = this.f10178z;
                                obj = m0Var4.f10779b.f11312a;
                                K0.E e10 = m0Var4.f10778a;
                                if (z7) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                long j8 = this.f10178z.f10781d;
                                if (e6.b(obj) == i7) {
                                    i6 = i5;
                                } else {
                                    i6 = 3;
                                }
                                this.f10178z = Q(bVar, jJ0, j6, j8, z5, i6);
                            } else {
                                m0 m0Var5 = this.f10178z;
                                obj = m0Var5.f10779b.f11312a;
                                K0.E e11 = m0Var5.f10778a;
                                if (z7) {
                                    z5 = false;
                                } else {
                                    z5 = false;
                                }
                                long j9 = this.f10178z.f10781d;
                                if (e6.b(obj) == i7) {
                                    i6 = i5;
                                } else {
                                    i6 = 3;
                                }
                                this.f10178z = Q(bVar, jJ0, j6, j9, z5, i6);
                            }
                            x0();
                            B0(e6, this.f10178z.f10778a);
                            this.f10178z = this.f10178z.j(e6);
                            if (!e6.q()) {
                                this.f10143Y = null;
                            }
                            L(false);
                            this.f10152h.i(2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i5 = 4;
                    }
                }
                m0 m0Var6 = this.f10178z;
                w1(e5, bVar, m0Var6.f10778a, m0Var6.f10779b, gVarC0.f10202f ? jJ0 : -9223372036854775807L, false);
                if (z7 || j6 != this.f10178z.f10780c) {
                    m0 m0Var7 = this.f10178z;
                    Object obj2 = m0Var7.f10779b.f11312a;
                    K0.E e12 = m0Var7.f10778a;
                    this.f10178z = Q(bVar, jJ0, j6, this.f10178z.f10781d, z7 && z4 && !e12.q() && !e12.h(obj2, this.f10159l).f1575f, e5.b(obj2) == i7 ? i5 : 3);
                }
                x0();
                B0(e5, this.f10178z.f10778a);
                this.f10178z = this.f10178z.j(e5);
                if (!e5.q()) {
                    this.f10143Y = null;
                }
                L(false);
                this.f10152h.i(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            i5 = 4;
            i7 = -1;
        }
    }

    private void M0(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.c() != this.f10155j) {
            this.f10152h.c(15, n0Var).a();
            return;
        }
        r(n0Var);
        int i5 = this.f10178z.f10782e;
        if (i5 == 3 || i5 == 2) {
            this.f10152h.i(2);
        }
    }

    private void N(androidx.media3.exoplayer.source.q qVar) throws ExoPlaybackException {
        Q q5;
        if (this.f10171s.B(qVar)) {
            U uM = this.f10171s.m();
            uM.q(this.f10165o.o().f2225a, this.f10178z.f10778a);
            s1(uM.f10227f.f10237a, uM.o(), uM.p());
            if (uM == this.f10171s.t()) {
                y0(uM.f10227f.f10238b);
                w();
                m0 m0Var = this.f10178z;
                androidx.media3.exoplayer.source.r.b bVar = m0Var.f10779b;
                long j5 = uM.f10227f.f10238b;
                q5 = this;
                q5.f10178z = q5.Q(bVar, j5, m0Var.f10780c, j5, false, 5);
            } else {
                q5 = this;
            }
            q5.Y();
        }
    }

    private void N0(final n0 n0Var) {
        Looper looperC = n0Var.c();
        if (looperC.getThread().isAlive()) {
            this.f10169q.e(looperC, null).h(new Runnable() { // from class: androidx.media3.exoplayer.O
                @Override // java.lang.Runnable
                public final void run() {
                    Q.g(this.f10126a, n0Var);
                }
            });
        } else {
            N0.m.h("TAG", "Trying to send message on a dead thread.");
            n0Var.k(false);
        }
    }

    private void O(K0.z zVar, float f5, boolean z4, boolean z5) throws ExoPlaybackException {
        if (z4) {
            if (z5) {
                this.f10130A.b(1);
            }
            this.f10178z = this.f10178z.g(zVar);
        }
        y1(zVar.f2225a);
        for (p0 p0Var : this.f10145a) {
            if (p0Var != null) {
                p0Var.M(f5, zVar.f2225a);
            }
        }
    }

    private void O0(long j5) {
        for (p0 p0Var : this.f10145a) {
            if (p0Var.j() != null) {
                P0(p0Var, j5);
            }
        }
    }

    private void P(K0.z zVar, boolean z4) throws ExoPlaybackException {
        O(zVar, zVar.f2225a, true, z4);
    }

    private void P0(p0 p0Var, long j5) {
        p0Var.r();
        if (p0Var instanceof Z0.i) {
            ((Z0.i) p0Var).H0(j5);
        }
    }

    private m0 Q(androidx.media3.exoplayer.source.r.b bVar, long j5, long j6, long j7, boolean z4, int i5) {
        List list;
        Y0.v vVar;
        p002a1.D d5;
        this.f10158k0 = (!this.f10158k0 && j5 == this.f10178z.f10796s && bVar.equals(this.f10178z.f10779b)) ? false : true;
        x0();
        m0 m0Var = this.f10178z;
        Y0.v vVar2 = m0Var.f10785h;
        p002a1.D d6 = m0Var.f10786i;
        List listZ = m0Var.f10787j;
        if (this.f10172t.t()) {
            U uT = this.f10171s.t();
            Y0.v vVarO = uT == null ? Y0.v.f5324d : uT.o();
            p002a1.D dP = uT == null ? this.f10149e : uT.p();
            List listA = A(dP.f5442c);
            if (uT != null) {
                V v4 = uT.f10227f;
                if (v4.f10239c != j6) {
                    uT.f10227f = v4.a(j6);
                }
            }
            c0();
            vVar = vVarO;
            d5 = dP;
            list = listA;
        } else {
            if (!bVar.equals(this.f10178z.f10779b)) {
                vVar2 = Y0.v.f5324d;
                d6 = this.f10149e;
                listZ = v5.t.z();
            }
            list = listZ;
            vVar = vVar2;
            d5 = d6;
        }
        if (z4) {
            this.f10130A.d(i5);
        }
        return this.f10178z.d(bVar, j5, j6, j7, H(), vVar, d5, list);
    }

    private void Q0(boolean z4, AtomicBoolean atomicBoolean) {
        if (this.f10139J != z4) {
            this.f10139J = z4;
            if (!z4) {
                for (p0 p0Var : this.f10145a) {
                    if (!V(p0Var) && this.f10146b.remove(p0Var)) {
                        p0Var.c();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private boolean R(p0 p0Var, U u4) {
        U uK = u4.k();
        if (u4.f10227f.f10242f && uK.f10225d) {
            return (p0Var instanceof Z0.i) || (p0Var instanceof X0.c) || p0Var.Q() >= uK.n();
        }
        return false;
    }

    private void R0(K0.z zVar) {
        this.f10152h.k(16);
        this.f10165o.z(zVar);
    }

    private boolean S() {
        U u4 = this.f10171s.u();
        if (!u4.f10225d) {
            return false;
        }
        int i5 = 0;
        while (true) {
            p0[] p0VarArr = this.f10145a;
            if (i5 >= p0VarArr.length) {
                return true;
            }
            p0 p0Var = p0VarArr[i5];
            Y0.q qVar = u4.f10224c[i5];
            if (p0Var.j() != qVar || (qVar != null && !p0Var.l() && !R(p0Var, u4))) {
                return false;
            }
            i5++;
        }
    }

    private void S0(b bVar) throws Throwable {
        this.f10130A.b(1);
        if (bVar.f10182c != -1) {
            this.f10143Y = new h(new o0(bVar.f10180a, bVar.f10181b), bVar.f10182c, bVar.f10183d);
        }
        M(this.f10172t.C(bVar.f10180a, bVar.f10181b), false);
    }

    private static boolean T(boolean z4, androidx.media3.exoplayer.source.r.b bVar, long j5, androidx.media3.exoplayer.source.r.b bVar2, K0.E.b bVar3, long j6) {
        if (!z4 && j5 == j6 && bVar.f11312a.equals(bVar2.f11312a)) {
            if (bVar.b() && bVar3.r(bVar.f11313b)) {
                return (bVar3.h(bVar.f11313b, bVar.f11314c) == 4 || bVar3.h(bVar.f11313b, bVar.f11314c) == 2) ? false : true;
            }
            if (bVar2.b() && bVar3.r(bVar2.f11313b)) {
                return true;
            }
        }
        return false;
    }

    private boolean U() {
        U uM = this.f10171s.m();
        return (uM == null || uM.l() == Long.MIN_VALUE) ? false : true;
    }

    private void U0(boolean z4) {
        if (z4 == this.f10141W) {
            return;
        }
        this.f10141W = z4;
        if (z4 || !this.f10178z.f10793p) {
            return;
        }
        this.f10152h.i(2);
    }

    private static boolean V(p0 p0Var) {
        return p0Var.getState() != 0;
    }

    private void V0(boolean z4) throws ExoPlaybackException {
        this.f10132C = z4;
        x0();
        if (!this.f10133D || this.f10171s.u() == this.f10171s.t()) {
            return;
        }
        H0(true);
        L(false);
    }

    private boolean W() {
        U uT = this.f10171s.t();
        long j5 = uT.f10227f.f10241e;
        if (uT.f10225d) {
            return j5 == -9223372036854775807L || this.f10178z.f10796s < j5 || !k1();
        }
        return false;
    }

    private static boolean X(m0 m0Var, K0.E.b bVar) {
        androidx.media3.exoplayer.source.r.b bVar2 = m0Var.f10779b;
        K0.E e5 = m0Var.f10778a;
        return e5.q() || e5.h(bVar2.f11312a, bVar).f1575f;
    }

    private void X0(boolean z4, int i5, boolean z5, int i6) throws ExoPlaybackException {
        this.f10130A.b(z5 ? 1 : 0);
        this.f10178z = this.f10178z.e(z4, i6, i5);
        x1(false, false);
        k0(z4);
        if (!k1()) {
            q1();
            v1();
            return;
        }
        int i7 = this.f10178z.f10782e;
        if (i7 == 3) {
            this.f10165o.e();
            n1();
            this.f10152h.i(2);
        } else if (i7 == 2) {
            this.f10152h.i(2);
        }
    }

    private void Y() {
        boolean zJ1 = j1();
        this.f10136G = zJ1;
        if (zJ1) {
            this.f10171s.m().e(this.f10144Z, this.f10165o.o().f2225a, this.f10135F);
        }
        r1();
    }

    private void Z() {
        this.f10130A.c(this.f10178z);
        if (this.f10130A.f10192a) {
            this.f10170r.a(this.f10130A);
            this.f10130A = new e(this.f10178z);
        }
    }

    private void Z0(K0.z zVar) throws ExoPlaybackException {
        R0(zVar);
        P(this.f10165o.o(), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a0(long j5, long j6) throws ExoPlaybackException {
        if (this.f10167p.isEmpty() || this.f10178z.f10779b.b()) {
            return;
        }
        if (this.f10158k0) {
            j5--;
            this.f10158k0 = false;
        }
        m0 m0Var = this.f10178z;
        int iB = m0Var.f10778a.b(m0Var.f10779b.f11312a);
        int iMin = Math.min(this.f10156j0, this.f10167p.size());
        d dVar = iMin > 0 ? this.f10167p.get(iMin - 1) : null;
        while (dVar != null) {
            int i5 = dVar.f10189b;
            if (i5 <= iB && (i5 != iB || dVar.f10190c <= j5)) {
                break;
            }
            int i6 = iMin - 1;
            dVar = i6 > 0 ? this.f10167p.get(iMin - 2) : null;
            iMin = i6;
        }
        if (iMin < this.f10167p.size()) {
            d dVar2 = this.f10167p.get(iMin);
            while (dVar2 != null && dVar2.f10191d != null) {
                int i7 = dVar2.f10189b;
                if (i7 >= iB && (i7 != iB || dVar2.f10190c > j5)) {
                    break;
                }
                iMin++;
                dVar2 = iMin < this.f10167p.size() ? this.f10167p.get(iMin) : null;
            }
            while (dVar2 != null && dVar2.f10191d != null && dVar2.f10189b == iB) {
                long j7 = dVar2.f10190c;
                if (j7 <= j5 || j7 > j6) {
                    break;
                }
                try {
                    M0(dVar2.f10188a);
                    if (dVar2.f10188a.b() || dVar2.f10188a.j()) {
                        this.f10167p.remove(iMin);
                    } else {
                        iMin++;
                    }
                    dVar2 = iMin < this.f10167p.size() ? this.f10167p.get(iMin) : null;
                } catch (Throwable th) {
                    if (dVar2.f10188a.b() || dVar2.f10188a.j()) {
                        this.f10167p.remove(iMin);
                    }
                    throw th;
                }
            }
            this.f10156j0 = iMin;
        }
    }

    private void a1(ExoPlayer.c cVar) {
        this.f10166o0 = cVar;
        this.f10171s.P(this.f10178z.f10778a, cVar);
    }

    private boolean b0() throws ExoPlaybackException {
        V vS;
        this.f10171s.E(this.f10144Z);
        boolean z4 = false;
        if (this.f10171s.N() && (vS = this.f10171s.s(this.f10144Z, this.f10178z)) != null) {
            U uG = this.f10171s.g(vS);
            uG.f10222a.o(this, vS.f10238b);
            if (this.f10171s.t() == uG) {
                y0(vS.f10238b);
            }
            L(false);
            z4 = true;
        }
        if (!this.f10136G) {
            Y();
            return z4;
        }
        this.f10136G = U();
        r1();
        return z4;
    }

    private void c0() {
        boolean z4;
        U uT = this.f10171s.t();
        if (uT != null) {
            p002a1.D dP = uT.p();
            boolean z5 = false;
            int i5 = 0;
            boolean z6 = false;
            while (true) {
                if (i5 >= this.f10145a.length) {
                    z4 = true;
                    break;
                }
                if (dP.c(i5)) {
                    if (this.f10145a[i5].h() != 1) {
                        z4 = false;
                        break;
                    } else if (dP.f5441b[i5].f3816a != 0) {
                        z6 = true;
                    }
                }
                i5++;
            }
            if (z6 && z4) {
                z5 = true;
            }
            U0(z5);
        }
    }

    private void c1(int i5) throws ExoPlaybackException {
        this.f10137H = i5;
        if (!this.f10171s.R(this.f10178z.f10778a, i5)) {
            H0(true);
        }
        L(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    private void d0() throws ExoPlaybackException {
        boolean z4;
        boolean z5 = false;
        while (this.i1()) {
            if (z5) {
                this.Z();
            }
            U u4 = (U) C0574a.e(this.f10171s.b());
            if (this.f10178z.f10779b.f11312a.equals(u4.f10227f.f10237a.f11312a)) {
                androidx.media3.exoplayer.source.r.b bVar = this.f10178z.f10779b;
                if (bVar.f11313b == -1) {
                    androidx.media3.exoplayer.source.r.b bVar2 = u4.f10227f.f10237a;
                    if (bVar2.f11313b != -1 || bVar.f11316e == bVar2.f11316e) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            V v4 = u4.f10227f;
            androidx.media3.exoplayer.source.r.b bVar3 = v4.f10237a;
            long j5 = v4.f10238b;
            Q q5 = this;
            q5.f10178z = q5.Q(bVar3, j5, v4.f10239c, j5, !z4, 0);
            q5.x0();
            q5.v1();
            if (q5.f10178z.f10782e == 3) {
                q5.n1();
            }
            q5.o();
            z5 = true;
            this = q5;
        }
    }

    private void d1(R0.r rVar) {
        this.f10177y = rVar;
    }

    private void e0(boolean z4) {
        if (this.f10166o0.f10114a != -9223372036854775807L) {
            if (z4 || !this.f10178z.f10778a.equals(this.f10168p0)) {
                K0.E e5 = this.f10178z.f10778a;
                this.f10168p0 = e5;
                this.f10171s.x(e5);
            }
        }
    }

    private void f0() throws ExoPlaybackException {
        U u4 = this.f10171s.u();
        if (u4 == null) {
            return;
        }
        int i5 = 0;
        if (u4.k() != null && !this.f10133D) {
            if (S()) {
                if (u4.k().f10225d || this.f10144Z >= u4.k().n()) {
                    p002a1.D dP = u4.p();
                    U uC = this.f10171s.c();
                    p002a1.D dP2 = uC.p();
                    K0.E e5 = this.f10178z.f10778a;
                    w1(e5, uC.f10227f.f10237a, e5, u4.f10227f.f10237a, -9223372036854775807L, false);
                    if (uC.f10225d && uC.f10222a.h() != -9223372036854775807L) {
                        O0(uC.n());
                        if (uC.r()) {
                            return;
                        }
                        this.f10171s.H(uC);
                        L(false);
                        Y();
                        return;
                    }
                    for (int i6 = 0; i6 < this.f10145a.length; i6++) {
                        boolean zC = dP.c(i6);
                        boolean zC2 = dP2.c(i6);
                        if (zC && !this.f10145a[i6].D()) {
                            boolean z4 = this.f10147c[i6].h() == -2;
                            R0.p pVar = dP.f5441b[i6];
                            R0.p pVar2 = dP2.f5441b[i6];
                            if (!zC2 || !pVar2.equals(pVar) || z4) {
                                P0(this.f10145a[i6], uC.n());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!u4.f10227f.f10245i && !this.f10133D) {
            return;
        }
        while (true) {
            p0[] p0VarArr = this.f10145a;
            if (i5 >= p0VarArr.length) {
                return;
            }
            p0 p0Var = p0VarArr[i5];
            Y0.q qVar = u4.f10224c[i5];
            if (qVar != null && p0Var.j() == qVar && p0Var.l()) {
                long j5 = u4.f10227f.f10241e;
                P0(p0Var, (j5 == -9223372036854775807L || j5 == Long.MIN_VALUE) ? -9223372036854775807L : u4.m() + u4.f10227f.f10241e);
            }
            i5++;
        }
    }

    private void f1(boolean z4) throws ExoPlaybackException {
        this.f10138I = z4;
        if (!this.f10171s.S(this.f10178z.f10778a, z4)) {
            H0(true);
        }
        L(false);
    }

    public static /* synthetic */ void g(Q q5, n0 n0Var) {
        q5.getClass();
        try {
            q5.r(n0Var);
        } catch (ExoPlaybackException e5) {
            N0.m.d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e5);
            throw new RuntimeException(e5);
        }
    }

    private void g0() throws ExoPlaybackException {
        U u4 = this.f10171s.u();
        if (u4 == null || this.f10171s.t() == u4 || u4.f10228g || !t0()) {
            return;
        }
        w();
    }

    private void g1(Y0.r rVar) throws Throwable {
        this.f10130A.b(1);
        M(this.f10172t.D(rVar), false);
    }

    private void h0() throws Throwable {
        M(this.f10172t.i(), true);
    }

    private void h1(int i5) {
        m0 m0Var = this.f10178z;
        if (m0Var.f10782e != i5) {
            if (i5 != 2) {
                this.f10164n0 = -9223372036854775807L;
            }
            this.f10178z = m0Var.h(i5);
        }
    }

    private void i0(c cVar) throws Throwable {
        this.f10130A.b(1);
        M(this.f10172t.v(cVar.f10184a, cVar.f10185b, cVar.f10186c, cVar.f10187d), false);
    }

    private boolean i1() {
        U uT;
        U uK;
        return k1() && !this.f10133D && (uT = this.f10171s.t()) != null && (uK = uT.k()) != null && this.f10144Z >= uK.n() && uK.f10228g;
    }

    private void j0() {
        for (U uT = this.f10171s.t(); uT != null; uT = uT.k()) {
            for (p002a1.x xVar : uT.p().f5442c) {
                if (xVar != null) {
                    xVar.j();
                }
            }
        }
    }

    private boolean j1() {
        if (!U()) {
            return false;
        }
        U uM = this.f10171s.m();
        long jI = I(uM.l());
        S.a aVar = new S.a(this.f10175w, this.f10178z.f10778a, uM.f10227f.f10237a, uM == this.f10171s.t() ? uM.z(this.f10144Z) : uM.z(this.f10144Z) - uM.f10227f.f10238b, jI, this.f10165o.o().f2225a, this.f10178z.f10789l, this.f10134E, m1(this.f10178z.f10778a, uM.f10227f.f10237a) ? this.f10173u.c() : -9223372036854775807L);
        boolean zL = this.f10150f.l(aVar);
        U uT = this.f10171s.t();
        if (zL || !uT.f10225d || jI >= 500000 || (this.f10161m <= 0 && !this.f10163n)) {
            return zL;
        }
        uT.f10222a.t(this.f10178z.f10796s, false);
        return this.f10150f.l(aVar);
    }

    private void k0(boolean z4) {
        for (U uT = this.f10171s.t(); uT != null; uT = uT.k()) {
            for (p002a1.x xVar : uT.p().f5442c) {
                if (xVar != null) {
                    xVar.k(z4);
                }
            }
        }
    }

    private boolean k1() {
        m0 m0Var = this.f10178z;
        return m0Var.f10789l && m0Var.f10791n == 0;
    }

    private void l0() {
        for (U uT = this.f10171s.t(); uT != null; uT = uT.k()) {
            for (p002a1.x xVar : uT.p().f5442c) {
                if (xVar != null) {
                    xVar.o();
                }
            }
        }
    }

    private boolean l1(boolean z4) {
        if (this.f10142X == 0) {
            return W();
        }
        if (!z4) {
            return false;
        }
        if (!this.f10178z.f10784g) {
            return true;
        }
        U uT = this.f10171s.t();
        long jC = m1(this.f10178z.f10778a, uT.f10227f.f10237a) ? this.f10173u.c() : -9223372036854775807L;
        U uM = this.f10171s.m();
        return (uM.r() && uM.f10227f.f10245i) || (uM.f10227f.f10237a.b() && !uM.f10225d) || this.f10150f.a(new S.a(this.f10175w, this.f10178z.f10778a, uT.f10227f.f10237a, uT.z(this.f10144Z), H(), this.f10165o.o().f2225a, this.f10178z.f10789l, this.f10134E, jC));
    }

    private boolean m1(K0.E e5, androidx.media3.exoplayer.source.r.b bVar) {
        if (!bVar.b() && !e5.q()) {
            e5.n(e5.h(bVar.f11312a, this.f10159l).f1572c, this.f10157k);
            if (this.f10157k.f()) {
                K0.E.c cVar = this.f10157k;
                if (cVar.f1601i && cVar.f1598f != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private void n(b bVar, int i5) throws Throwable {
        this.f10130A.b(1);
        l0 l0Var = this.f10172t;
        if (i5 == -1) {
            i5 = l0Var.r();
        }
        M(l0Var.f(i5, bVar.f10180a, bVar.f10181b), false);
    }

    private void n1() throws ExoPlaybackException {
        U uT = this.f10171s.t();
        if (uT == null) {
            return;
        }
        p002a1.D dP = uT.p();
        for (int i5 = 0; i5 < this.f10145a.length; i5++) {
            if (dP.c(i5) && this.f10145a[i5].getState() == 1) {
                this.f10145a[i5].start();
            }
        }
    }

    private void o() {
        p002a1.D dP = this.f10171s.t().p();
        for (int i5 = 0; i5 < this.f10145a.length; i5++) {
            if (dP.c(i5)) {
                this.f10145a[i5].f();
            }
        }
    }

    private void o0() {
        this.f10130A.b(1);
        w0(false, false, false, true);
        this.f10150f.q(this.f10175w);
        h1(this.f10178z.f10778a.q() ? 4 : 2);
        this.f10172t.w(this.f10151g.c());
        this.f10152h.i(2);
    }

    private void p() throws ExoPlaybackException {
        v0();
    }

    private void p1(boolean z4, boolean z5) {
        w0(z4 || !this.f10139J, false, true, false);
        this.f10130A.b(z5 ? 1 : 0);
        this.f10150f.k(this.f10175w);
        h1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public U q(V v4, long j5) {
        return new U(this.f10147c, j5, this.f10148d, this.f10150f.i(), this.f10172t, v4, this.f10149e);
    }

    private void q0() {
        try {
            w0(true, false, true, false);
            r0();
            this.f10150f.s(this.f10175w);
            h1(1);
            HandlerThread handlerThread = this.f10153i;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.f10131B = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.f10153i;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.f10131B = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void q1() throws ExoPlaybackException {
        this.f10165o.f();
        for (p0 p0Var : this.f10145a) {
            if (V(p0Var)) {
                y(p0Var);
            }
        }
    }

    private void r(n0 n0Var) throws ExoPlaybackException {
        if (n0Var.j()) {
            return;
        }
        try {
            n0Var.g().y(n0Var.i(), n0Var.e());
        } finally {
            n0Var.k(true);
        }
    }

    private void r0() {
        for (int i5 = 0; i5 < this.f10145a.length; i5++) {
            this.f10147c[i5].k();
            this.f10145a[i5].a();
        }
    }

    private void r1() {
        U uM = this.f10171s.m();
        boolean z4 = this.f10136G || (uM != null && uM.f10222a.c());
        m0 m0Var = this.f10178z;
        if (z4 != m0Var.f10784g) {
            this.f10178z = m0Var.b(z4);
        }
    }

    private void s0(int i5, int i6, Y0.r rVar) throws Throwable {
        this.f10130A.b(1);
        M(this.f10172t.A(i5, i6, rVar), false);
    }

    private void s1(androidx.media3.exoplayer.source.r.b bVar, Y0.v vVar, p002a1.D d5) {
        this.f10150f.d(this.f10175w, this.f10178z.f10778a, bVar, this.f10145a, vVar, d5.f5442c);
    }

    private void t(p0 p0Var) throws ExoPlaybackException {
        if (V(p0Var)) {
            this.f10165o.a(p0Var);
            y(p0Var);
            p0Var.g();
            this.f10142X--;
        }
    }

    private boolean t0() throws ExoPlaybackException {
        U u4 = this.f10171s.u();
        p002a1.D dP = u4.p();
        int i5 = 0;
        boolean z4 = false;
        while (true) {
            p0[] p0VarArr = this.f10145a;
            if (i5 >= p0VarArr.length) {
                return !z4;
            }
            p0 p0Var = p0VarArr[i5];
            if (V(p0Var)) {
                boolean z5 = p0Var.j() != u4.f10224c[i5];
                if (!dP.c(i5) || z5) {
                    if (!p0Var.D()) {
                        p0Var.q(C(dP.f5442c[i5]), u4.f10224c[i5], u4.n(), u4.m(), u4.f10227f.f10237a);
                        if (this.f10141W) {
                            U0(false);
                        }
                    } else if (p0Var.d()) {
                        t(p0Var);
                    } else {
                        z4 = true;
                    }
                }
            }
            i5++;
        }
    }

    private void t1(int i5, int i6, List<K0.u> list) throws Throwable {
        this.f10130A.b(1);
        M(this.f10172t.E(i5, i6, list), false);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0179  */
    /* JADX WARN: Code duplicated, block: B:117:0x01af  */
    /* JADX WARN: Code duplicated, block: B:120:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:151:0x0173 A[EDGE_INSN: B:151:0x0173->B:103:0x0173 BREAK  A[LOOP:1: B:95:0x014e->B:102:0x0170], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0170 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0121  */
    /* JADX WARN: Code duplicated, block: B:90:0x013c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code duplicated, block: B:99:0x015b  */
    private void u() throws ExoPlaybackException, IOException {
        boolean z4;
        boolean z5;
        long j5;
        boolean z6;
        boolean z7;
        boolean z8;
        m0 m0Var;
        int i5;
        int i6;
        p0[] p0VarArr;
        m0 m0Var2;
        long jD = this.f10169q.d();
        this.f10152h.k(2);
        u1();
        int i7 = this.f10178z.f10782e;
        if (i7 == 1 || i7 == 4) {
            return;
        }
        U uT = this.f10171s.t();
        if (uT == null) {
            F0(jD);
            return;
        }
        N0.C.a("doSomeWork");
        v1();
        if (uT.f10225d) {
            this.f10154i0 = N0.G.L0(this.f10169q.c());
            uT.f10222a.t(this.f10178z.f10796s - this.f10161m, this.f10163n);
            z4 = true;
            z5 = true;
            int i8 = 0;
            while (true) {
                p0[] p0VarArr2 = this.f10145a;
                if (i8 >= p0VarArr2.length) {
                    break;
                }
                p0 p0Var = p0VarArr2[i8];
                if (V(p0Var)) {
                    p0Var.i(this.f10144Z, this.f10154i0);
                    z4 = z4 && p0Var.d();
                    boolean z9 = uT.f10224c[i8] != p0Var.j();
                    boolean z10 = z9 || (!z9 && p0Var.l()) || p0Var.e() || p0Var.d();
                    z5 = z5 && z10;
                    if (!z10) {
                        p0Var.A();
                    }
                }
                i8++;
            }
        } else {
            uT.f10222a.m();
            z4 = true;
            z5 = true;
        }
        long j6 = uT.f10227f.f10241e;
        if (z4 && uT.f10225d) {
            if (j6 != -9223372036854775807L) {
                j5 = -9223372036854775807L;
                if (j6 <= this.f10178z.f10796s) {
                }
                if (z6 && this.f10133D) {
                    this.f10133D = false;
                    X0(false, this.f10178z.f10791n, false, 5);
                }
                if (!z6 && uT.f10227f.f10245i) {
                    h1(4);
                    q1();
                } else if (this.f10178z.f10782e != 2 && l1(z5)) {
                    h1(3);
                    this.f10160l0 = null;
                    if (k1()) {
                        x1(false, false);
                        this.f10165o.e();
                        n1();
                    }
                } else if (this.f10178z.f10782e == 3 && (this.f10142X != 0 ? !z5 : !W())) {
                    x1(k1(), false);
                    h1(2);
                    if (this.f10134E) {
                        l0();
                        this.f10173u.d();
                    }
                    q1();
                }
                if (this.f10178z.f10782e == 2) {
                    i6 = 0;
                    while (true) {
                        p0VarArr = this.f10145a;
                        if (i6 >= p0VarArr.length) {
                            break;
                        }
                        if (!V(p0VarArr[i6]) && this.f10145a[i6].j() == uT.f10224c[i6]) {
                            this.f10145a[i6].A();
                        }
                        i6++;
                    }
                    m0Var2 = this.f10178z;
                    if (!m0Var2.f10784g || m0Var2.f10795r >= 500000 || !U()) {
                        this.f10164n0 = j5;
                    } else if (this.f10164n0 == j5) {
                        this.f10164n0 = this.f10169q.c();
                    } else if (this.f10169q.c() - this.f10164n0 >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                } else {
                    this.f10164n0 = j5;
                }
                if (k1() || this.f10178z.f10782e != 3) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                z8 = !this.f10141W && this.f10140V && z7;
                m0Var = this.f10178z;
                if (m0Var.f10793p != z8) {
                    this.f10178z = m0Var.i(z8);
                }
                this.f10140V = false;
                if (!z8 && (i5 = this.f10178z.f10782e) != 4 && (z7 || i5 == 2 || (i5 == 3 && this.f10142X != 0))) {
                    F0(jD);
                }
                N0.C.b();
            }
            j5 = -9223372036854775807L;
            z6 = true;
            if (z6) {
                this.f10133D = false;
                X0(false, this.f10178z.f10791n, false, 5);
            }
            if (!z6) {
                if (this.f10178z.f10782e != 2) {
                    if (this.f10178z.f10782e == 3) {
                        x1(k1(), false);
                        h1(2);
                        if (this.f10134E) {
                            l0();
                            this.f10173u.d();
                        }
                        q1();
                    }
                } else if (this.f10178z.f10782e == 3) {
                    x1(k1(), false);
                    h1(2);
                    if (this.f10134E) {
                        l0();
                        this.f10173u.d();
                    }
                    q1();
                }
            } else if (this.f10178z.f10782e != 2) {
                if (this.f10178z.f10782e == 3) {
                    x1(k1(), false);
                    h1(2);
                    if (this.f10134E) {
                        l0();
                        this.f10173u.d();
                    }
                    q1();
                }
            } else if (this.f10178z.f10782e == 3) {
                x1(k1(), false);
                h1(2);
                if (this.f10134E) {
                    l0();
                    this.f10173u.d();
                }
                q1();
            }
            if (this.f10178z.f10782e == 2) {
                i6 = 0;
                while (true) {
                    p0VarArr = this.f10145a;
                    if (i6 >= p0VarArr.length) {
                        break;
                        break;
                    } else {
                        if (!V(p0VarArr[i6])) {
                        }
                        i6++;
                    }
                }
                m0Var2 = this.f10178z;
                if (!m0Var2.f10784g) {
                    this.f10164n0 = j5;
                } else {
                    this.f10164n0 = j5;
                }
            } else {
                this.f10164n0 = j5;
            }
            if (k1()) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (this.f10141W) {
            }
            m0Var = this.f10178z;
            if (m0Var.f10793p != z8) {
                this.f10178z = m0Var.i(z8);
            }
            this.f10140V = false;
            if (!z8) {
                F0(jD);
            }
            N0.C.b();
        }
        j5 = -9223372036854775807L;
        z6 = false;
        if (z6) {
            this.f10133D = false;
            X0(false, this.f10178z.f10791n, false, 5);
        }
        if (!z6) {
            if (this.f10178z.f10782e != 2) {
                if (this.f10178z.f10782e == 3) {
                    x1(k1(), false);
                    h1(2);
                    if (this.f10134E) {
                        l0();
                        this.f10173u.d();
                    }
                    q1();
                }
            } else if (this.f10178z.f10782e == 3) {
                x1(k1(), false);
                h1(2);
                if (this.f10134E) {
                    l0();
                    this.f10173u.d();
                }
                q1();
            }
        } else if (this.f10178z.f10782e != 2) {
            if (this.f10178z.f10782e == 3) {
                x1(k1(), false);
                h1(2);
                if (this.f10134E) {
                    l0();
                    this.f10173u.d();
                }
                q1();
            }
        } else if (this.f10178z.f10782e == 3) {
            x1(k1(), false);
            h1(2);
            if (this.f10134E) {
                l0();
                this.f10173u.d();
            }
            q1();
        }
        if (this.f10178z.f10782e == 2) {
            i6 = 0;
            while (true) {
                p0VarArr = this.f10145a;
                if (i6 >= p0VarArr.length) {
                    break;
                    break;
                } else {
                    if (!V(p0VarArr[i6])) {
                    }
                    i6++;
                }
            }
            m0Var2 = this.f10178z;
            if (!m0Var2.f10784g) {
                this.f10164n0 = j5;
            } else {
                this.f10164n0 = j5;
            }
        } else {
            this.f10164n0 = j5;
        }
        if (k1()) {
            z7 = false;
        } else {
            z7 = false;
        }
        if (this.f10141W) {
        }
        m0Var = this.f10178z;
        if (m0Var.f10793p != z8) {
            this.f10178z = m0Var.i(z8);
        }
        this.f10140V = false;
        if (!z8) {
            F0(jD);
        }
        N0.C.b();
    }

    private void u0() throws ExoPlaybackException {
        float f5 = this.f10165o.o().f2225a;
        U u4 = this.f10171s.u();
        p002a1.D d5 = null;
        boolean z4 = true;
        for (U uT = this.f10171s.t(); uT != null && uT.f10225d; uT = uT.k()) {
            p002a1.D dW = uT.w(f5, this.f10178z.f10778a);
            if (uT == this.f10171s.t()) {
                d5 = dW;
            }
            int i5 = 0;
            if (!dW.a(uT.p())) {
                if (z4) {
                    U uT2 = this.f10171s.t();
                    boolean zH = this.f10171s.H(uT2);
                    boolean[] zArr = new boolean[this.f10145a.length];
                    long jB = uT2.b((p002a1.D) C0574a.e(d5), this.f10178z.f10796s, zH, zArr);
                    m0 m0Var = this.f10178z;
                    boolean z5 = (m0Var.f10782e == 4 || jB == m0Var.f10796s) ? false : true;
                    m0 m0Var2 = this.f10178z;
                    this.f10178z = Q(m0Var2.f10779b, jB, m0Var2.f10780c, m0Var2.f10781d, z5, 5);
                    if (z5) {
                        y0(jB);
                    }
                    boolean[] zArr2 = new boolean[this.f10145a.length];
                    while (true) {
                        p0[] p0VarArr = this.f10145a;
                        if (i5 >= p0VarArr.length) {
                            break;
                        }
                        p0 p0Var = p0VarArr[i5];
                        boolean zV = V(p0Var);
                        zArr2[i5] = zV;
                        Y0.q qVar = uT2.f10224c[i5];
                        if (zV) {
                            if (qVar != p0Var.j()) {
                                t(p0Var);
                            } else if (zArr[i5]) {
                                p0Var.R(this.f10144Z);
                            }
                        }
                        i5++;
                    }
                    x(zArr2, this.f10144Z);
                } else {
                    this.f10171s.H(uT);
                    if (uT.f10225d) {
                        uT.a(dW, Math.max(uT.f10227f.f10238b, uT.z(this.f10144Z)), false);
                    }
                }
                L(true);
                if (this.f10178z.f10782e != 4) {
                    Y();
                    v1();
                    this.f10152h.i(2);
                    return;
                }
                return;
            }
            if (uT == u4) {
                z4 = false;
            }
        }
    }

    private void u1() throws ExoPlaybackException {
        if (this.f10178z.f10778a.q() || !this.f10172t.t()) {
            return;
        }
        boolean zB0 = b0();
        f0();
        g0();
        d0();
        e0(zB0);
    }

    private void v(int i5, boolean z4, long j5) throws ExoPlaybackException {
        p0 p0Var = this.f10145a[i5];
        if (V(p0Var)) {
            return;
        }
        U u4 = this.f10171s.u();
        boolean z5 = u4 == this.f10171s.t();
        p002a1.D dP = u4.p();
        R0.p pVar = dP.f5441b[i5];
        K0.r[] rVarArrC = C(dP.f5442c[i5]);
        boolean z6 = k1() && this.f10178z.f10782e == 3;
        boolean z7 = !z4 && z6;
        this.f10142X++;
        this.f10146b.add(p0Var);
        p0Var.E(pVar, rVarArrC, u4.f10224c[i5], this.f10144Z, z7, z5, j5, u4.m(), u4.f10227f.f10237a);
        p0Var.y(11, new a());
        this.f10165o.b(p0Var);
        if (z6 && z5) {
            p0Var.start();
        }
    }

    private void v0() throws ExoPlaybackException {
        u0();
        H0(true);
    }

    private void v1() throws ExoPlaybackException {
        U uT = this.f10171s.t();
        if (uT == null) {
            return;
        }
        long jH = uT.f10225d ? uT.f10222a.h() : -9223372036854775807L;
        if (jH != -9223372036854775807L) {
            if (!uT.r()) {
                this.f10171s.H(uT);
                L(false);
                Y();
            }
            y0(jH);
            if (jH != this.f10178z.f10796s) {
                m0 m0Var = this.f10178z;
                long j5 = jH;
                this.f10178z = Q(m0Var.f10779b, j5, m0Var.f10780c, j5, true, 5);
            }
        } else {
            long jG = this.f10165o.g(uT != this.f10171s.u());
            this.f10144Z = jG;
            long jZ = uT.z(jG);
            a0(this.f10178z.f10796s, jZ);
            if (this.f10165o.x()) {
                boolean z4 = !this.f10130A.f10195d;
                m0 m0Var2 = this.f10178z;
                this.f10178z = Q(m0Var2.f10779b, jZ, m0Var2.f10780c, jZ, z4, 6);
            } else {
                this.f10178z.o(jZ);
            }
        }
        this.f10178z.f10794q = this.f10171s.m().j();
        this.f10178z.f10795r = H();
        m0 m0Var3 = this.f10178z;
        if (m0Var3.f10789l && m0Var3.f10782e == 3 && m1(m0Var3.f10778a, m0Var3.f10779b) && this.f10178z.f10792o.f2225a == 1.0f) {
            float fB = this.f10173u.b(B(), H());
            if (this.f10165o.o().f2225a != fB) {
                R0(this.f10178z.f10792o.b(fB));
                O(this.f10178z.f10792o, this.f10165o.o().f2225a, false, false);
            }
        }
    }

    private void w() throws ExoPlaybackException {
        x(new boolean[this.f10145a.length], this.f10171s.u().n());
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a2 A[PHI: r5 r6 r8
  0x00a2: PHI (r5v3 androidx.media3.exoplayer.source.r$b) = (r5v2 androidx.media3.exoplayer.source.r$b), (r5v6 androidx.media3.exoplayer.source.r$b) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r6v2 long) = (r6v1 long), (r6v9 long) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v3 long) = (r8v2 long), (r8v8 long) binds: [B:28:0x0078, B:30:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9 A[PHI: r0
  0x00e9: PHI (r0v10 K0.E) = (r0v9 K0.E), (r0v9 K0.E), (r0v20 K0.E), (r0v20 K0.E) binds: [B:34:0x00af, B:36:0x00b3, B:38:0x00c4, B:40:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    private void w0(boolean z4, boolean z5, boolean z6, boolean z7) {
        boolean z8;
        K0.E e5;
        androidx.media3.exoplayer.source.r.b bVar;
        this.f10152h.k(2);
        this.f10160l0 = null;
        x1(false, true);
        this.f10165o.f();
        this.f10144Z = 1000000000000L;
        for (p0 p0Var : this.f10145a) {
            try {
                t(p0Var);
            } catch (ExoPlaybackException | RuntimeException e6) {
                N0.m.d("ExoPlayerImplInternal", "Disable failed.", e6);
            }
        }
        if (z4) {
            for (p0 p0Var2 : this.f10145a) {
                if (this.f10146b.remove(p0Var2)) {
                    try {
                        p0Var2.c();
                    } catch (RuntimeException e7) {
                        N0.m.d("ExoPlayerImplInternal", "Reset failed.", e7);
                    }
                }
            }
        }
        this.f10142X = 0;
        m0 m0Var = this.f10178z;
        androidx.media3.exoplayer.source.r.b bVar2 = m0Var.f10779b;
        long jLongValue = m0Var.f10796s;
        long j5 = (this.f10178z.f10779b.b() || X(this.f10178z, this.f10159l)) ? this.f10178z.f10780c : this.f10178z.f10796s;
        if (z5) {
            this.f10143Y = null;
            Pair<androidx.media3.exoplayer.source.r.b, Long> pairF = F(this.f10178z.f10778a);
            bVar2 = (androidx.media3.exoplayer.source.r.b) pairF.first;
            jLongValue = ((Long) pairF.second).longValue();
            j5 = -9223372036854775807L;
            z8 = bVar2.equals(this.f10178z.f10779b) ? false : true;
        }
        long j6 = jLongValue;
        long j7 = j5;
        this.f10171s.f();
        this.f10136G = false;
        K0.E E4 = this.f10178z.f10778a;
        if (z6 && (E4 instanceof o0)) {
            E4 = ((o0) E4).E(this.f10172t.q());
            if (bVar2.f11313b != -1) {
                E4.h(bVar2.f11312a, this.f10159l);
                if (E4.n(this.f10159l.f1572c, this.f10157k).f()) {
                    e5 = E4;
                    bVar = new androidx.media3.exoplayer.source.r.b(bVar2.f11312a, bVar2.f11315d);
                } else {
                    e5 = E4;
                    bVar = bVar2;
                }
            } else {
                e5 = E4;
                bVar = bVar2;
            }
        } else {
            e5 = E4;
            bVar = bVar2;
        }
        m0 m0Var2 = this.f10178z;
        int i5 = m0Var2.f10782e;
        ExoPlaybackException exoPlaybackException = z7 ? null : m0Var2.f10783f;
        Y0.v vVar = z8 ? Y0.v.f5324d : m0Var2.f10785h;
        p002a1.D d5 = z8 ? this.f10149e : m0Var2.f10786i;
        v5.t tVarZ = z8 ? v5.t.z() : m0Var2.f10787j;
        m0 m0Var3 = this.f10178z;
        this.f10178z = new m0(e5, bVar, j7, j6, i5, exoPlaybackException, false, vVar, d5, tVarZ, bVar, m0Var3.f10789l, m0Var3.f10790m, m0Var3.f10791n, m0Var3.f10792o, j6, 0L, j6, 0L, false);
        if (z6) {
            this.f10171s.G();
            this.f10172t.y();
        }
    }

    private void w1(K0.E e5, androidx.media3.exoplayer.source.r.b bVar, K0.E e6, androidx.media3.exoplayer.source.r.b bVar2, long j5, boolean z4) throws ExoPlaybackException {
        if (!m1(e5, bVar)) {
            K0.z zVar = bVar.b() ? K0.z.f2222d : this.f10178z.f10792o;
            if (this.f10165o.o().equals(zVar)) {
                return;
            }
            R0(zVar);
            O(this.f10178z.f10792o, zVar.f2225a, false, false);
            return;
        }
        e5.n(e5.h(bVar.f11312a, this.f10159l).f1572c, this.f10157k);
        this.f10173u.a((K0.u.g) N0.G.h(this.f10157k.f1602j));
        if (j5 != -9223372036854775807L) {
            this.f10173u.e(D(e5, bVar.f11312a, j5));
            return;
        }
        if (!N0.G.c(!e6.q() ? e6.n(e6.h(bVar2.f11312a, this.f10159l).f1572c, this.f10157k).f1593a : null, this.f10157k.f1593a) || z4) {
            this.f10173u.e(-9223372036854775807L);
        }
    }

    private void x(boolean[] zArr, long j5) throws ExoPlaybackException {
        U u4 = this.f10171s.u();
        p002a1.D dP = u4.p();
        for (int i5 = 0; i5 < this.f10145a.length; i5++) {
            if (!dP.c(i5) && this.f10146b.remove(this.f10145a[i5])) {
                this.f10145a[i5].c();
            }
        }
        for (int i6 = 0; i6 < this.f10145a.length; i6++) {
            if (dP.c(i6)) {
                v(i6, zArr[i6], j5);
            }
        }
        u4.f10228g = true;
    }

    private void x0() {
        U uT = this.f10171s.t();
        this.f10133D = uT != null && uT.f10227f.f10244h && this.f10132C;
    }

    private void x1(boolean z4, boolean z5) {
        this.f10134E = z4;
        this.f10135F = (!z4 || z5) ? -9223372036854775807L : this.f10169q.c();
    }

    private void y(p0 p0Var) {
        if (p0Var.getState() == 2) {
            p0Var.stop();
        }
    }

    private void y0(long j5) throws ExoPlaybackException {
        U uT = this.f10171s.t();
        long jA = uT == null ? j5 + 1000000000000L : uT.A(j5);
        this.f10144Z = jA;
        this.f10165o.c(jA);
        for (p0 p0Var : this.f10145a) {
            if (V(p0Var)) {
                p0Var.R(this.f10144Z);
            }
        }
        j0();
    }

    private void y1(float f5) {
        for (U uT = this.f10171s.t(); uT != null; uT = uT.k()) {
            for (p002a1.x xVar : uT.p().f5442c) {
                if (xVar != null) {
                    xVar.i(f5);
                }
            }
        }
    }

    private static void z0(K0.E e5, d dVar, K0.E.c cVar, K0.E.b bVar) {
        int i5 = e5.n(e5.h(dVar.f10191d, bVar).f1572c, cVar).f1607o;
        Object obj = e5.g(i5, bVar, true).f1571b;
        long j5 = bVar.f1573d;
        dVar.b(i5, j5 != -9223372036854775807L ? j5 - 1 : Long.MAX_VALUE, obj);
    }

    private synchronized void z1(u5.r<Boolean> rVar, long j5) {
        long jC = this.f10169q.c() + j5;
        boolean z4 = false;
        while (!((Boolean) rVar.get()).booleanValue() && j5 > 0) {
            try {
                this.f10169q.f();
                wait(j5);
            } catch (InterruptedException unused) {
                z4 = true;
            }
            j5 = jC - this.f10169q.c();
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
    }

    public Looper G() {
        return this.f10155j;
    }

    public void G0(K0.E e5, int i5, long j5) {
        this.f10152h.c(3, new h(e5, i5, j5)).a();
    }

    public void T0(List<l0.c> list, int i5, long j5, Y0.r rVar) {
        this.f10152h.c(17, new b(list, rVar, i5, j5, null)).a();
    }

    public void W0(boolean z4, int i5, int i6) {
        this.f10152h.f(1, z4 ? 1 : 0, i5 | (i6 << 4)).a();
    }

    public void Y0(K0.z zVar) {
        this.f10152h.c(4, zVar).a();
    }

    @Override // a1.C.a
    public void a(p0 p0Var) {
        this.f10152h.i(26);
    }

    @Override // a1.C.a
    public void b() {
        this.f10152h.i(10);
    }

    public void b1(int i5) {
        this.f10152h.f(11, i5, 0).a();
    }

    @Override // androidx.media3.exoplayer.l0.d
    public void c() {
        this.f10152h.k(2);
        this.f10152h.i(22);
    }

    @Override // androidx.media3.exoplayer.n0.a
    public synchronized void d(n0 n0Var) {
        if (!this.f10131B && this.f10155j.getThread().isAlive()) {
            this.f10152h.c(14, n0Var).a();
            return;
        }
        N0.m.h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        n0Var.k(false);
    }

    public void e1(boolean z4) {
        this.f10152h.f(12, z4 ? 1 : 0, 0).a();
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public void f(androidx.media3.exoplayer.source.q qVar) {
        this.f10152h.c(8, qVar).a();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        int i5;
        U u4;
        int i6;
        int i7 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z4 = message.arg1 != 0;
                    int i8 = message.arg2;
                    X0(z4, i8 >> 4, true, i8 & 15);
                    break;
                case 2:
                    u();
                    break;
                case 3:
                    I0((h) message.obj);
                    break;
                case 4:
                    Z0((K0.z) message.obj);
                    break;
                case 5:
                    d1((R0.r) message.obj);
                    break;
                case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    p1(false, true);
                    break;
                case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    q0();
                    return true;
                case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    N((androidx.media3.exoplayer.source.q) message.obj);
                    break;
                case 9:
                    J((androidx.media3.exoplayer.source.q) message.obj);
                    break;
                case 10:
                    u0();
                    break;
                case 11:
                    c1(message.arg1);
                    break;
                case 12:
                    f1(message.arg1 != 0);
                    break;
                case 13:
                    Q0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    L0((n0) message.obj);
                    break;
                case 15:
                    N0((n0) message.obj);
                    break;
                case 16:
                    P((K0.z) message.obj, false);
                    break;
                case 17:
                    S0((b) message.obj);
                    break;
                case 18:
                    n((b) message.obj, message.arg1);
                    break;
                case 19:
                    i0((c) message.obj);
                    break;
                case 20:
                    s0(message.arg1, message.arg2, (Y0.r) message.obj);
                    break;
                case 21:
                    g1((Y0.r) message.obj);
                    break;
                case 22:
                    h0();
                    break;
                case 23:
                    V0(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    p();
                    break;
                case 26:
                    v0();
                    break;
                case 27:
                    t1(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    a1((ExoPlayer.c) message.obj);
                    break;
                case 29:
                    o0();
                    break;
            }
        } catch (ParserException e5) {
            int i9 = e5.f9831b;
            if (i9 == 1) {
                i6 = e5.f9830a ? 3001 : 3003;
            } else {
                if (i9 == 4) {
                    i6 = e5.f9830a ? 3002 : 3004;
                }
                K(e5, i7);
            }
            i7 = i6;
            K(e5, i7);
        } catch (DataSourceException e6) {
            K(e6, e6.f9937a);
        } catch (ExoPlaybackException e7) {
            e = e7;
            if (e.f10071j == 1 && (u4 = this.f10171s.u()) != null) {
                e = e.a(u4.f10227f.f10237a);
            }
            if (e.f10077p && (this.f10160l0 == null || (i5 = e.f9838a) == 5004 || i5 == 5003)) {
                N0.m.i("ExoPlayerImplInternal", "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.f10160l0;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.f10160l0;
                } else {
                    this.f10160l0 = e;
                }
                N0.i iVar = this.f10152h;
                iVar.g(iVar.c(25, e));
            } else {
                ExoPlaybackException exoPlaybackException2 = this.f10160l0;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.f10160l0;
                }
                N0.m.d("ExoPlayerImplInternal", "Playback error", e);
                if (e.f10071j == 1 && this.f10171s.t() != this.f10171s.u()) {
                    while (this.f10171s.t() != this.f10171s.u()) {
                        this.f10171s.b();
                    }
                    U u5 = (U) C0574a.e(this.f10171s.t());
                    Z();
                    V v4 = u5.f10227f;
                    androidx.media3.exoplayer.source.r.b bVar = v4.f10237a;
                    long j5 = v4.f10238b;
                    this.f10178z = Q(bVar, j5, v4.f10239c, j5, true, 0);
                }
                p1(true, false);
                this.f10178z = this.f10178z.f(e);
            }
        } catch (DrmSession.DrmSessionException e8) {
            K(e8, e8.f10640a);
        } catch (BehindLiveWindowException e9) {
            K(e9, 1002);
        } catch (IOException e10) {
            K(e10, 2000);
        } catch (RuntimeException e11) {
            ExoPlaybackException exoPlaybackExceptionD = ExoPlaybackException.d(e11, ((e11 instanceof IllegalStateException) || (e11 instanceof IllegalArgumentException)) ? 1004 : 1000);
            N0.m.d("ExoPlayerImplInternal", "Playback error", exoPlaybackExceptionD);
            p1(true, false);
            this.f10178z = this.f10178z.f(exoPlaybackExceptionD);
        }
        Z();
        return true;
    }

    @Override // androidx.media3.exoplayer.source.G.a
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void i(androidx.media3.exoplayer.source.q qVar) {
        this.f10152h.c(9, qVar).a();
    }

    public void n0() {
        this.f10152h.a(29).a();
    }

    public void o1() {
        this.f10152h.a(6).a();
    }

    public synchronized boolean p0() {
        if (!this.f10131B && this.f10155j.getThread().isAlive()) {
            this.f10152h.i(7);
            z1(new u5.r() { // from class: androidx.media3.exoplayer.N
                public final Object get() {
                    return Boolean.valueOf(this.f10125a.f10131B);
                }
            }, this.f10174v);
            return this.f10131B;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.C0875g.a
    public void s(K0.z zVar) {
        this.f10152h.c(16, zVar).a();
    }

    public void z(long j5) {
        this.f10162m0 = j5;
    }
}
