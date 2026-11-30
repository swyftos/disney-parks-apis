package androidx.media3.exoplayer;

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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d2 {
    private final g6.k2 a;
    private final d e;
    private final g6.a h;
    private final z5.r i;
    private boolean k;
    private c6.d0 l;
    private z6.d1 j = new z6.d1.a(0);
    private final IdentityHashMap<z6.c0, c> c = new IdentityHashMap<>();
    private final Map<Object, c> d = new HashMap();
    private final List<c> b = new ArrayList();
    private final HashMap<c, b> f = new HashMap<>();
    private final Set<c> g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements z6.l0, l6.t {
        private final c a;

        public a(c cVar) {
            this.a = cVar;
        }

        private Pair<Integer, z6.d0.b> L(int i, z6.d0.b bVar) {
            z6.d0.b bVar2 = null;
            if (bVar != null) {
                z6.d0.b bVarN = d2.n(this.a, bVar);
                if (bVarN == null) {
                    return null;
                }
                bVar2 = bVarN;
            }
            return Pair.create(Integer.valueOf(d2.s(this.a, i)), bVar2);
        }

        @Override // l6.t
        public void a(int i, z6.d0.b bVar, final l6.h0 h0Var) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.t1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.a(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, h0Var);
                    }
                });
            }
        }

        @Override // l6.t
        public void n(int i, z6.d0.b bVar) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.v1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.n(((Integer) pair.first).intValue(), (z6.d0.b) pair.second);
                    }
                });
            }
        }

        @Override // l6.t
        public void o(int i, z6.d0.b bVar, final Exception exc) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.w1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.o(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onDownstreamFormatChanged(int i, z6.d0.b bVar, final z6.b0 b0Var) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.x1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onDownstreamFormatChanged(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, b0Var);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onLoadCanceled(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.u1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onLoadCanceled(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, yVar, b0Var);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onLoadCompleted(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.a2
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onLoadCompleted(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, yVar, b0Var);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onLoadError(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var, final IOException iOException, final boolean z) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.s1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onLoadError(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, yVar, b0Var, iOException, z);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onLoadStarted(int i, z6.d0.b bVar, final z6.y yVar, final z6.b0 b0Var, final int i2) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.c2
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onLoadStarted(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, yVar, b0Var, i2);
                    }
                });
            }
        }

        @Override // z6.l0
        public void onUpstreamDiscarded(int i, z6.d0.b bVar, final z6.b0 b0Var) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.r1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.onUpstreamDiscarded(((Integer) pair.first).intValue(), (z6.d0.b) com.google.common.base.p.s((z6.d0.b) pair.second), b0Var);
                    }
                });
            }
        }

        @Override // l6.t
        public void r(int i, z6.d0.b bVar) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.y1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.r(((Integer) pair.first).intValue(), (z6.d0.b) pair.second);
                    }
                });
            }
        }

        @Override // l6.t
        public void x(int i, z6.d0.b bVar, final int i2) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.b2
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.x(((Integer) pair.first).intValue(), (z6.d0.b) pair.second, i2);
                    }
                });
            }
        }

        @Override // l6.t
        public void z(int i, z6.d0.b bVar) {
            final Pair<Integer, z6.d0.b> pairL = L(i, bVar);
            if (pairL != null) {
                d2.this.i.j(new Runnable() { // from class: androidx.media3.exoplayer.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        d2.a aVar = this.a;
                        Pair pair = pairL;
                        d2.this.h.z(((Integer) pair.first).intValue(), (z6.d0.b) pair.second);
                    }
                });
            }
        }
    }

    private static final class b {
        public final z6.d0 a;
        public final z6.d0.c b;
        public final a c;

        public b(z6.d0 d0Var, z6.d0.c cVar, a aVar) {
            this.a = d0Var;
            this.b = cVar;
            this.c = aVar;
        }
    }

    static final class c implements p1 {
        public final z6.a0 a;
        public int d;
        public boolean e;
        public final List<z6.d0.b> c = new ArrayList();
        public final Object b = new Object();

        public c(z6.d0 d0Var, boolean z) {
            this.a = new z6.a0(d0Var, z);
        }

        @Override // androidx.media3.exoplayer.p1
        public Object a() {
            return this.b;
        }

        @Override // androidx.media3.exoplayer.p1
        public x5.d0 b() {
            return this.a.Z();
        }

        public void c(int i) {
            this.d = i;
            this.e = false;
            this.c.clear();
        }
    }

    public interface d {
        void d();
    }

    public d2(d dVar, g6.a aVar, z5.r rVar, g6.k2 k2Var) {
        this.a = k2Var;
        this.e = dVar;
        this.h = aVar;
        this.i = rVar;
    }

    private void B(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            c cVarRemove = this.b.remove(i3);
            this.d.remove(cVarRemove.b);
            g(i3, -cVarRemove.a.Z().p());
            cVarRemove.e = true;
            if (this.k) {
                u(cVarRemove);
            }
        }
    }

    private void g(int i, int i2) {
        while (i < this.b.size()) {
            this.b.get(i).d += i2;
            i++;
        }
    }

    private void j(c cVar) {
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.a.n(bVar.b);
        }
    }

    private void k() {
        Iterator<c> it = this.g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.g.add(cVar);
        b bVar = this.f.get(cVar);
        if (bVar != null) {
            bVar.a.m(bVar.b);
        }
    }

    private static Object m(Object obj) {
        return f6.a.v(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z6.d0.b n(c cVar, z6.d0.b bVar) {
        for (int i = 0; i < cVar.c.size(); i++) {
            if (cVar.c.get(i).d == bVar.d) {
                return bVar.a(p(cVar, bVar.a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return f6.a.w(obj);
    }

    private static Object p(c cVar, Object obj) {
        return f6.a.y(cVar.b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i) {
        return i + cVar.d;
    }

    private void u(c cVar) {
        if (cVar.e && cVar.c.isEmpty()) {
            b bVar = (b) com.google.common.base.p.s(this.f.remove(cVar));
            bVar.a.f(bVar.b);
            bVar.a.k(bVar.c);
            bVar.a.p(bVar.c);
            this.g.remove(cVar);
        }
    }

    private void x(c cVar) {
        z6.a0 a0Var = cVar.a;
        z6.d0.c cVar2 = new z6.d0.c() { // from class: androidx.media3.exoplayer.q1
            @Override // z6.d0.c
            public final void c(z6.d0 d0Var, x5.d0 d0Var2) {
                this.a.e.d();
            }
        };
        a aVar = new a(cVar);
        this.f.put(cVar, new b(a0Var, cVar2, aVar));
        a0Var.q(z5.t0.B(), aVar);
        a0Var.l(z5.t0.B(), aVar);
        a0Var.j(cVar2, this.l, this.a);
    }

    public x5.d0 A(int i, int i2, z6.d1 d1Var) {
        com.google.common.base.p.d(i >= 0 && i <= i2 && i2 <= r());
        this.j = d1Var;
        B(i, i2);
        return i();
    }

    public x5.d0 C(List<c> list, z6.d1 d1Var) {
        B(0, this.b.size());
        return f(this.b.size(), list, d1Var);
    }

    public x5.d0 D(z6.d1 d1Var) {
        int iR = r();
        if (d1Var.getLength() != iR) {
            d1Var = d1Var.d().g(0, iR);
        }
        this.j = d1Var;
        return i();
    }

    public x5.d0 E(int i, int i2, List<x5.r> list) {
        com.google.common.base.p.d(i >= 0 && i <= i2 && i2 <= r());
        com.google.common.base.p.d(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            this.b.get(i3).a.d(list.get(i3 - i));
        }
        return i();
    }

    public x5.d0 f(int i, List<c> list, z6.d1 d1Var) {
        if (!list.isEmpty()) {
            this.j = d1Var;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                c cVar = list.get(i2 - i);
                if (i2 > 0) {
                    c cVar2 = this.b.get(i2 - 1);
                    cVar.c(cVar2.d + cVar2.a.Z().p());
                } else {
                    cVar.c(0);
                }
                g(i2, cVar.a.Z().p());
                this.b.add(i2, cVar);
                this.d.put(cVar.b, cVar);
                if (this.k) {
                    x(cVar);
                    if (this.c.isEmpty()) {
                        this.g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public z6.c0 h(z6.d0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j) {
        Object objO = o(bVar.a);
        z6.d0.b bVarA = bVar.a(m(bVar.a));
        c cVar = (c) com.google.common.base.p.s(this.d.get(objO));
        l(cVar);
        cVar.c.add(bVarA);
        z6.z zVarC = cVar.a.c(bVarA, bVar2, j);
        this.c.put(zVarC, cVar);
        k();
        return zVarC;
    }

    public x5.d0 i() {
        if (this.b.isEmpty()) {
            return x5.d0.a;
        }
        int iP = 0;
        for (int i = 0; i < this.b.size(); i++) {
            c cVar = this.b.get(i);
            cVar.d = iP;
            iP += cVar.a.Z().p();
        }
        return new g2(this.b, this.j);
    }

    public z6.d1 q() {
        return this.j;
    }

    public int r() {
        return this.b.size();
    }

    public boolean t() {
        return this.k;
    }

    public x5.d0 v(int i, int i2, int i3, z6.d1 d1Var) {
        com.google.common.base.p.d(i >= 0 && i <= i2 && i2 <= r() && i3 >= 0);
        this.j = d1Var;
        if (i == i2 || i == i3) {
            return i();
        }
        int iMin = Math.min(i, i3);
        int iMax = Math.max(((i2 - i) + i3) - 1, i2 - 1);
        int iP = this.b.get(iMin).d;
        z5.t0.T0(this.b, i, i2, i3);
        while (iMin <= iMax) {
            c cVar = this.b.get(iMin);
            cVar.d = iP;
            iP += cVar.a.Z().p();
            iMin++;
        }
        return i();
    }

    public void w(c6.d0 d0Var) {
        com.google.common.base.p.y(!this.k);
        this.l = d0Var;
        for (int i = 0; i < this.b.size(); i++) {
            c cVar = this.b.get(i);
            x(cVar);
            this.g.add(cVar);
        }
        this.k = true;
    }

    public void y() {
        for (b bVar : this.f.values()) {
            try {
                bVar.a.f(bVar.b);
            } catch (RuntimeException e) {
                z5.v.d("MediaSourceList", "Failed to release child source.", e);
            }
            bVar.a.k(bVar.c);
            bVar.a.p(bVar.c);
        }
        this.f.clear();
        this.g.clear();
        this.k = false;
    }

    public void z(z6.c0 c0Var) {
        c cVar = (c) com.google.common.base.p.s(this.c.remove(c0Var));
        cVar.a.b(c0Var);
        cVar.c.remove(((z6.z) c0Var).a);
        if (!this.c.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
