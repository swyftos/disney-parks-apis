package androidx.media3.exoplayer;

import M0.C1466a;
import R0.InterfaceC1691a;
import R0.u1;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u1 f20105a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f20109e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC1691a f20112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final M0.i f20113i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private O0.o f20116l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private X0.r f20114j = new X0.r.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<androidx.media3.exoplayer.source.q, c> f20107c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Object, c> f20108d = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f20106b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<c, b> f20110f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set<c> f20111g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: MediaSourceList.java */
    final class a implements androidx.media3.exoplayer.source.s, androidx.media3.exoplayer.drm.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f20117a;

        public a(c cVar) {
            this.f20117a = cVar;
        }

        private Pair<Integer, androidx.media3.exoplayer.source.r.b> U(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            androidx.media3.exoplayer.source.r.b bVar2 = null;
            if (bVar != null) {
                androidx.media3.exoplayer.source.r.b bVarN = l0.n(this.f20117a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(l0.s(this.f20117a, i10)), bVar2);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void A(int i10, androidx.media3.exoplayer.source.r.b bVar, final X0.i iVar, final X0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f19893a;
                        Pair pair = pairU;
                        l0.this.f20112h.A(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void C(int i10, androidx.media3.exoplayer.source.r.b bVar, final X0.i iVar, final X0.j jVar, final IOException iOException, final boolean z10) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20074a;
                        Pair pair = pairU;
                        l0.this.f20112h.C(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar, iOException, z10);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void G(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f19880a;
                        Pair pair = pairU;
                        l0.this.f20112h.G(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void H(int i10, androidx.media3.exoplayer.source.r.b bVar, final X0.i iVar, final X0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f19624a;
                        Pair pair = pairU;
                        l0.this.f20112h.H(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void I(int i10, androidx.media3.exoplayer.source.r.b bVar, final int i11) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20094a;
                        Pair pair = pairU;
                        l0.this.f20112h.I(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, i11);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void L(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20099a;
                        Pair pair = pairU;
                        l0.this.f20112h.L(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void M(int i10, androidx.media3.exoplayer.source.r.b bVar, final Exception exc) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20086a;
                        Pair pair = pairU;
                        l0.this.f20112h.M(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void N(int i10, androidx.media3.exoplayer.source.r.b bVar, final X0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f19914a;
                        Pair pair = pairU;
                        l0.this.f20112h.N(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void O(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20102a;
                        Pair pair = pairU;
                        l0.this.f20112h.O(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void j0(int i10, androidx.media3.exoplayer.source.r.b bVar, final X0.i iVar, final X0.j jVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20057a;
                        Pair pair = pairU;
                        l0.this.f20112h.j0(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void n0(int i10, androidx.media3.exoplayer.source.r.b bVar) {
            final Pair<Integer, androidx.media3.exoplayer.source.r.b> pairU = U(i10, bVar);
            if (pairU != null) {
                l0.this.f20113i.h(new Runnable() { // from class: androidx.media3.exoplayer.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        l0.a aVar = this.f20091a;
                        Pair pair = pairU;
                        l0.this.f20112h.n0(((Integer) pair.first).intValue(), (androidx.media3.exoplayer.source.r.b) pair.second);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r f20119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.r.c f20120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f20121c;

        public b(androidx.media3.exoplayer.source.r rVar, androidx.media3.exoplayer.source.r.c cVar, a aVar) {
            this.f20119a = rVar;
            this.f20120b = cVar;
            this.f20121c = aVar;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    static final class c implements Y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.p f20122a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f20126e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<androidx.media3.exoplayer.source.r.b> f20124c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f20123b = new Object();

        public c(androidx.media3.exoplayer.source.r rVar, boolean z10) {
            this.f20122a = new androidx.media3.exoplayer.source.p(rVar, z10);
        }

        @Override // androidx.media3.exoplayer.Y
        public Object a() {
            return this.f20123b;
        }

        @Override // androidx.media3.exoplayer.Y
        public J0.E b() {
            return this.f20122a.U();
        }

        public void c(int i10) {
            this.f20125d = i10;
            this.f20126e = false;
            this.f20124c.clear();
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    public interface d {
        void c();
    }

    public l0(d dVar, InterfaceC1691a interfaceC1691a, M0.i iVar, u1 u1Var) {
        this.f20105a = u1Var;
        this.f20109e = dVar;
        this.f20112h = interfaceC1691a;
        this.f20113i = iVar;
    }

    private void B(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f20106b.remove(i12);
            this.f20108d.remove(cVarRemove.f20123b);
            g(i12, -cVarRemove.f20122a.U().p());
            cVarRemove.f20126e = true;
            if (this.f20115k) {
                u(cVarRemove);
            }
        }
    }

    private void g(int i10, int i11) {
        while (i10 < this.f20106b.size()) {
            this.f20106b.get(i10).f20125d += i11;
            i10++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f20110f.get(cVar);
        if (bVar != null) {
            bVar.f20119a.l(bVar.f20120b);
        }
    }

    private void k() {
        Iterator<c> it = this.f20111g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f20124c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f20111g.add(cVar);
        b bVar = this.f20110f.get(cVar);
        if (bVar != null) {
            bVar.f20119a.i(bVar.f20120b);
        }
    }

    private static Object m(Object obj) {
        return Q0.a.v(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static androidx.media3.exoplayer.source.r.b n(c cVar, androidx.media3.exoplayer.source.r.b bVar) {
        for (int i10 = 0; i10 < cVar.f20124c.size(); i10++) {
            if (cVar.f20124c.get(i10).f20667d == bVar.f20667d) {
                return bVar.a(p(cVar, bVar.f20664a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return Q0.a.w(obj);
    }

    private static Object p(c cVar, Object obj) {
        return Q0.a.y(cVar.f20123b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i10) {
        return i10 + cVar.f20125d;
    }

    private void u(c cVar) {
        if (cVar.f20126e && cVar.f20124c.isEmpty()) {
            b bVar = (b) C1466a.e(this.f20110f.remove(cVar));
            bVar.f20119a.k(bVar.f20120b);
            bVar.f20119a.b(bVar.f20121c);
            bVar.f20119a.f(bVar.f20121c);
            this.f20111g.remove(cVar);
        }
    }

    private void x(c cVar) {
        androidx.media3.exoplayer.source.p pVar = cVar.f20122a;
        androidx.media3.exoplayer.source.r.c cVar2 = new androidx.media3.exoplayer.source.r.c() { // from class: androidx.media3.exoplayer.Z
            @Override // androidx.media3.exoplayer.source.r.c
            public final void a(androidx.media3.exoplayer.source.r rVar, J0.E e10) {
                this.f19617a.f20109e.c();
            }
        };
        a aVar = new a(cVar);
        this.f20110f.put(cVar, new b(pVar, cVar2, aVar));
        pVar.a(M0.G.B(), aVar);
        pVar.e(M0.G.B(), aVar);
        pVar.d(cVar2, this.f20116l, this.f20105a);
    }

    public J0.E A(int i10, int i11, X0.r rVar) {
        C1466a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        this.f20114j = rVar;
        B(i10, i11);
        return i();
    }

    public J0.E C(List<c> list, X0.r rVar) {
        B(0, this.f20106b.size());
        return f(this.f20106b.size(), list, rVar);
    }

    public J0.E D(X0.r rVar) {
        int iR = r();
        if (rVar.b() != iR) {
            rVar = rVar.g().i(0, iR);
        }
        this.f20114j = rVar;
        return i();
    }

    public J0.E E(int i10, int i11, List<J0.u> list) {
        C1466a.a(i10 >= 0 && i10 <= i11 && i11 <= r());
        C1466a.a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            this.f20106b.get(i12).f20122a.j(list.get(i12 - i10));
        }
        return i();
    }

    public J0.E f(int i10, List<c> list, X0.r rVar) {
        if (!list.isEmpty()) {
            this.f20114j = rVar;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f20106b.get(i11 - 1);
                    cVar.c(cVar2.f20125d + cVar2.f20122a.U().p());
                } else {
                    cVar.c(0);
                }
                g(i11, cVar.f20122a.U().p());
                this.f20106b.add(i11, cVar);
                this.f20108d.put(cVar.f20123b, cVar);
                if (this.f20115k) {
                    x(cVar);
                    if (this.f20107c.isEmpty()) {
                        this.f20111g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public androidx.media3.exoplayer.source.q h(androidx.media3.exoplayer.source.r.b bVar, p002a1.b bVar2, long j10) {
        Object objO = o(bVar.f20664a);
        androidx.media3.exoplayer.source.r.b bVarA = bVar.a(m(bVar.f20664a));
        c cVar = (c) C1466a.e(this.f20108d.get(objO));
        l(cVar);
        cVar.f20124c.add(bVarA);
        androidx.media3.exoplayer.source.o oVarH = cVar.f20122a.h(bVarA, bVar2, j10);
        this.f20107c.put(oVarH, cVar);
        k();
        return oVarH;
    }

    public J0.E i() {
        if (this.f20106b.isEmpty()) {
            return J0.E.f3116a;
        }
        int iP = 0;
        for (int i10 = 0; i10 < this.f20106b.size(); i10++) {
            c cVar = this.f20106b.get(i10);
            cVar.f20125d = iP;
            iP += cVar.f20122a.U().p();
        }
        return new o0(this.f20106b, this.f20114j);
    }

    public X0.r q() {
        return this.f20114j;
    }

    public int r() {
        return this.f20106b.size();
    }

    public boolean t() {
        return this.f20115k;
    }

    public J0.E v(int i10, int i11, int i12, X0.r rVar) {
        C1466a.a(i10 >= 0 && i10 <= i11 && i11 <= r() && i12 >= 0);
        this.f20114j = rVar;
        if (i10 == i11 || i10 == i12) {
            return i();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iP = this.f20106b.get(iMin).f20125d;
        M0.G.K0(this.f20106b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f20106b.get(iMin);
            cVar.f20125d = iP;
            iP += cVar.f20122a.U().p();
            iMin++;
        }
        return i();
    }

    public void w(O0.o oVar) {
        C1466a.g(!this.f20115k);
        this.f20116l = oVar;
        for (int i10 = 0; i10 < this.f20106b.size(); i10++) {
            c cVar = this.f20106b.get(i10);
            x(cVar);
            this.f20111g.add(cVar);
        }
        this.f20115k = true;
    }

    public void y() {
        for (b bVar : this.f20110f.values()) {
            try {
                bVar.f20119a.k(bVar.f20120b);
            } catch (RuntimeException e10) {
                M0.m.d("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f20119a.b(bVar.f20121c);
            bVar.f20119a.f(bVar.f20121c);
        }
        this.f20110f.clear();
        this.f20111g.clear();
        this.f20115k = false;
    }

    public void z(androidx.media3.exoplayer.source.q qVar) {
        c cVar = (c) C1466a.e(this.f20107c.remove(qVar));
        cVar.f20122a.g(qVar);
        cVar.f20124c.remove(((androidx.media3.exoplayer.source.o) qVar).f20642a);
        if (!this.f20107c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
