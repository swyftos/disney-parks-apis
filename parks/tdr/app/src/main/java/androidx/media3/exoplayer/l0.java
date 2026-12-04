package androidx.media3.exoplayer;

import N0.C0574a;
import S0.InterfaceC0590a;
import S0.u1;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MediaSourceList.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f10753a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f10757e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0590a f10760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final N0.i f10761i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private P0.o f10764l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Y0.r f10762j = new Y0.r.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<androidx.media3.exoplayer.source.q, c> f10755c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, c> f10756d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f10754b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<c, b> f10758f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<c> f10759g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSourceList.java */
    final class a implements androidx.media3.exoplayer.source.s, androidx.media3.exoplayer.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f10765a;

        public a(c cVar) {
            this.f10765a = cVar;
        }

        private Pair<Integer, androidx.media3.exoplayer.source.r.b> T(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            androidx.media3.exoplayer.source.r.b bVar2 = null;
            if (bVar != null) {
                androidx.media3.exoplayer.source.r.b bVarN = l0.n(this.f10765a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(l0.s(this.f10765a, i5)), bVar2);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void B(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10705a;
                        Pair pair = pairT;
                        l0.this.f10760h.B(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void G(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10272a;
                        Pair pair = pairT;
                        l0.this.f10760h.G(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void H(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10528a;
                        Pair pair = pairT;
                        l0.this.f10760h.H(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void I(int i5, androidx.media3.exoplayer.source.r.b bVar, final int i6) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10742a;
                        Pair pair = pairT;
                        l0.this.f10760h.I(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, i6);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void K(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10747a;
                        Pair pair = pairT;
                        l0.this.f10760h.K(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void L(int i5, androidx.media3.exoplayer.source.r.b bVar, final Exception exc) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10734a;
                        Pair pair = pairT;
                        l0.this.f10760h.L(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void M(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10750a;
                        Pair pair = pairT;
                        l0.this.f10760h.M(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void N(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar, final IOException iOException, final boolean z4) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10722a;
                        Pair pair = pairT;
                        l0.this.f10760h.N(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar, iOException, z4);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void j0(int i5, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10739a;
                        Pair pair = pairT;
                        l0.this.f10760h.j0(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void k0(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10562a;
                        Pair pair = pairT;
                        l0.this.f10760h.k0(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void m0(int i5, androidx.media3.exoplayer.source.r.b bVar, final Y0.i iVar, final Y0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairT = T(i5, bVar);
            if (pairT != null) {
                l0.this.f10761i.h(new Runnable() { // from class: androidx.media3.exoplayer.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f10541a;
                        Pair pair = pairT;
                        l0.this.f10760h.m0(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r f10767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.c f10768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f10769c;

        public b(androidx.media3.exoplayer.source.r rVar, androidx.media3.exoplayer.source.r.c cVar, a aVar) {
            this.f10767a = rVar;
            this.f10768b = cVar;
            this.f10769c = aVar;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    static final class c implements Y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.p f10770a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10773d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f10774e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<androidx.media3.exoplayer.source.r.b> f10772c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f10771b = new Object();

        public c(androidx.media3.exoplayer.source.r rVar, boolean z4) {
            this.f10770a = new androidx.media3.exoplayer.source.p(rVar, z4);
        }

        @Override // androidx.media3.exoplayer.Y
        public Object a() {
            return this.f10771b;
        }

        @Override // androidx.media3.exoplayer.Y
        public K0.E b() {
            return this.f10770a.U();
        }

        public void c(int i5) {
            this.f10773d = i5;
            this.f10774e = false;
            this.f10772c.clear();
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    public interface d {
        void c();
    }

    public l0(d dVar, InterfaceC0590a interfaceC0590a, N0.i iVar, u1 u1Var) {
        this.f10753a = u1Var;
        this.f10757e = dVar;
        this.f10760h = interfaceC0590a;
        this.f10761i = iVar;
    }

    private void B(int i5, int i6) {
        for (int i7 = i6 - 1; i7 >= i5; i7--) {
            c cVarRemove = this.f10754b.remove(i7);
            this.f10756d.remove(cVarRemove.f10771b);
            g(i7, -cVarRemove.f10770a.U().p());
            cVarRemove.f10774e = true;
            if (this.f10763k) {
                u(cVarRemove);
            }
        }
    }

    private void g(int i5, int i6) {
        while (i5 < this.f10754b.size()) {
            this.f10754b.get(i5).f10773d += i6;
            i5++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f10758f.get(cVar);
        if (bVar != null) {
            bVar.f10767a.l(bVar.f10768b);
        }
    }

    private void k() {
        Iterator<c> it = this.f10759g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f10772c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f10759g.add(cVar);
        b bVar = this.f10758f.get(cVar);
        if (bVar != null) {
            bVar.f10767a.j(bVar.f10768b);
        }
    }

    private static Object m(Object obj) {
        return R0.a.v(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static androidx.media3.exoplayer.source.r.b n(c cVar, androidx.media3.exoplayer.source.r.b bVar) {
        for (int i5 = 0; i5 < cVar.f10772c.size(); i5++) {
            if (cVar.f10772c.get(i5).f11315d == bVar.f11315d) {
                return bVar.a(p(cVar, bVar.f11312a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return R0.a.w(obj);
    }

    private static Object p(c cVar, Object obj) {
        return R0.a.y(cVar.f10771b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i5) {
        return i5 + cVar.f10773d;
    }

    private void u(c cVar) {
        if (cVar.f10774e && cVar.f10772c.isEmpty()) {
            b bVar = (b) C0574a.e(this.f10758f.remove(cVar));
            bVar.f10767a.k(bVar.f10768b);
            bVar.f10767a.b(bVar.f10769c);
            bVar.f10767a.g(bVar.f10769c);
            this.f10759g.remove(cVar);
        }
    }

    private void x(c cVar) {
        androidx.media3.exoplayer.source.p pVar = cVar.f10770a;
        androidx.media3.exoplayer.source.r.c cVar2 = new androidx.media3.exoplayer.source.r.c() { // from class: androidx.media3.exoplayer.Z
            @Override // androidx.media3.exoplayer.source.r.c
            public final void a(androidx.media3.exoplayer.source.r rVar, K0.E e5) {
                this.f10265a.f10757e.c();
            }
        };
        a aVar = new a(cVar);
        this.f10758f.put(cVar, new b(pVar, cVar2, aVar));
        pVar.a(N0.G.B(), aVar);
        pVar.f(N0.G.B(), aVar);
        pVar.i(cVar2, this.f10764l, this.f10753a);
    }

    public K0.E A(int i5, int i6, Y0.r rVar) {
        C0574a.a(i5 >= 0 && i5 <= i6 && i6 <= r());
        this.f10762j = rVar;
        B(i5, i6);
        return i();
    }

    public K0.E C(List<c> list, Y0.r rVar) {
        B(0, this.f10754b.size());
        return f(this.f10754b.size(), list, rVar);
    }

    public K0.E D(Y0.r rVar) {
        int iR = r();
        if (rVar.b() != iR) {
            rVar = rVar.g().i(0, iR);
        }
        this.f10762j = rVar;
        return i();
    }

    public K0.E E(int i5, int i6, List<K0.u> list) {
        C0574a.a(i5 >= 0 && i5 <= i6 && i6 <= r());
        C0574a.a(list.size() == i6 - i5);
        for (int i7 = i5; i7 < i6; i7++) {
            this.f10754b.get(i7).f10770a.c(list.get(i7 - i5));
        }
        return i();
    }

    public K0.E f(int i5, List<c> list, Y0.r rVar) {
        if (!list.isEmpty()) {
            this.f10762j = rVar;
            for (int i6 = i5; i6 < list.size() + i5; i6++) {
                c cVar = list.get(i6 - i5);
                if (i6 > 0) {
                    c cVar2 = this.f10754b.get(i6 - 1);
                    cVar.c(cVar2.f10773d + cVar2.f10770a.U().p());
                } else {
                    cVar.c(0);
                }
                g(i6, cVar.f10770a.U().p());
                this.f10754b.add(i6, cVar);
                this.f10756d.put(cVar.f10771b, cVar);
                if (this.f10763k) {
                    x(cVar);
                    if (this.f10755c.isEmpty()) {
                        this.f10759g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public androidx.media3.exoplayer.source.q h(androidx.media3.exoplayer.source.r.b bVar, p008b1.b bVar2, long j5) {
        Object objO = o(bVar.f11312a);
        androidx.media3.exoplayer.source.r.b bVarA = bVar.a(m(bVar.f11312a));
        c cVar = (c) C0574a.e(this.f10756d.get(objO));
        l(cVar);
        cVar.f10772c.add(bVarA);
        androidx.media3.exoplayer.source.o oVarD = cVar.f10770a.d(bVarA, bVar2, j5);
        this.f10755c.put(oVarD, cVar);
        k();
        return oVarD;
    }

    public K0.E i() {
        if (this.f10754b.isEmpty()) {
            return K0.E.f1561a;
        }
        int iP = 0;
        for (int i5 = 0; i5 < this.f10754b.size(); i5++) {
            c cVar = this.f10754b.get(i5);
            cVar.f10773d = iP;
            iP += cVar.f10770a.U().p();
        }
        return new o0(this.f10754b, this.f10762j);
    }

    public Y0.r q() {
        return this.f10762j;
    }

    public int r() {
        return this.f10754b.size();
    }

    public boolean t() {
        return this.f10763k;
    }

    public K0.E v(int i5, int i6, int i7, Y0.r rVar) {
        C0574a.a(i5 >= 0 && i5 <= i6 && i6 <= r() && i7 >= 0);
        this.f10762j = rVar;
        if (i5 == i6 || i5 == i7) {
            return i();
        }
        int iMin = Math.min(i5, i7);
        int iMax = Math.max(((i6 - i5) + i7) - 1, i6 - 1);
        int iP = this.f10754b.get(iMin).f10773d;
        N0.G.K0(this.f10754b, i5, i6, i7);
        while (iMin <= iMax) {
            c cVar = this.f10754b.get(iMin);
            cVar.f10773d = iP;
            iP += cVar.f10770a.U().p();
            iMin++;
        }
        return i();
    }

    public void w(P0.o oVar) {
        C0574a.g(!this.f10763k);
        this.f10764l = oVar;
        for (int i5 = 0; i5 < this.f10754b.size(); i5++) {
            c cVar = this.f10754b.get(i5);
            x(cVar);
            this.f10759g.add(cVar);
        }
        this.f10763k = true;
    }

    public void y() {
        for (b bVar : this.f10758f.values()) {
            try {
                bVar.f10767a.k(bVar.f10768b);
            } catch (RuntimeException e5) {
                N0.m.d("MediaSourceList", "Failed to release child source.", e5);
            }
            bVar.f10767a.b(bVar.f10769c);
            bVar.f10767a.g(bVar.f10769c);
        }
        this.f10758f.clear();
        this.f10759g.clear();
        this.f10763k = false;
    }

    public void z(androidx.media3.exoplayer.source.q qVar) {
        c cVar = (c) C0574a.e(this.f10755c.remove(qVar));
        cVar.f10770a.h(qVar);
        cVar.f10772c.remove(((androidx.media3.exoplayer.source.o) qVar).f11290a);
        if (!this.f10755c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
