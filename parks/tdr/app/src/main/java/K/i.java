package K;

import G.N;
import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.w;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p098u.C1402x;
import p098u.G;
import p098u.X;
import p098u.o0;
import p112x.AbstractC1447h;
import p112x.InterfaceC1464z;
import p112x.r;
import p117y.q;

/* JADX INFO: compiled from: VirtualCameraAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class i implements o0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set<o0> f1511a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final E f1515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC1464z f1516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC1464z f1517g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set<D<?>> f1519i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<o0, D<?>> f1520j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b f1521k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f1522l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<o0, N> f1512b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<o0, h> f1513c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<o0, Boolean> f1514d = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AbstractC1447h f1518h = t();

    /* JADX INFO: compiled from: VirtualCameraAdapter.java */
    class a extends AbstractC1447h {
        a() {
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, r rVar) {
            super.b(i5, rVar);
            Iterator<o0> it = i.this.f1511a.iterator();
            while (it.hasNext()) {
                i.K(rVar, it.next().w(), i5);
            }
        }
    }

    i(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, Set<o0> set, E e5, e.a aVar) {
        this.f1516f = interfaceC1464z;
        this.f1517g = interfaceC1464z2;
        this.f1515e = e5;
        this.f1511a = set;
        Map<o0, D<?>> mapM = M(interfaceC1464z, set, e5);
        this.f1520j = mapM;
        HashSet hashSet = new HashSet(mapM.values());
        this.f1519i = hashSet;
        this.f1521k = new b(interfaceC1464z, hashSet);
        if (interfaceC1464z2 != null) {
            this.f1522l = new b(interfaceC1464z2, hashSet);
        }
        for (o0 o0Var : set) {
            this.f1514d.put(o0Var, Boolean.FALSE);
            this.f1513c.put(o0Var, new h(interfaceC1464z, this, aVar));
        }
    }

    private static int C(Set<D<?>> set) {
        Iterator<D<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().D(0));
        }
        return iMax;
    }

    private N E(o0 o0Var) {
        N n5 = this.f1512b.get(o0Var);
        Objects.requireNonNull(n5);
        return n5;
    }

    private boolean F(o0 o0Var) {
        Boolean bool = this.f1514d.get(o0Var);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    static void K(r rVar, w wVar, int i5) {
        Iterator<AbstractC1447h> it = wVar.j().iterator();
        while (it.hasNext()) {
            it.next().b(i5, new j(wVar.k().j(), rVar));
        }
    }

    private static Map<o0, D<?>> M(InterfaceC1464z interfaceC1464z, Set<o0> set, E e5) {
        HashMap map = new HashMap();
        for (o0 o0Var : set) {
            map.put(o0Var, o0Var.D(interfaceC1464z.k(), null, o0Var.k(true, e5)));
        }
        return map;
    }

    private I.f s(o0 o0Var, b bVar, InterfaceC1464z interfaceC1464z, N n5, int i5, boolean z4) {
        int iK = interfaceC1464z.b().k(i5);
        boolean zL = q.l(n5.r());
        D<?> d5 = this.f1520j.get(o0Var);
        Objects.requireNonNull(d5);
        Pair<Rect, Size> pairS = bVar.s(d5, n5.n(), q.g(n5.r()), z4);
        Rect rect = (Rect) pairS.first;
        Size size = (Size) pairS.second;
        int iW = w(o0Var, this.f1516f);
        h hVar = this.f1513c.get(o0Var);
        Objects.requireNonNull(hVar);
        hVar.r(iW);
        int iU = q.u((n5.q() + iW) - iK);
        return I.f.h(y(o0Var), v(o0Var), rect, q.o(size, iU), iU, o0Var.C(interfaceC1464z) ^ zL);
    }

    private static void u(N n5, DeferrableSurface deferrableSurface, w wVar) {
        n5.v();
        try {
            n5.y(deferrableSurface);
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            if (wVar.d() != null) {
                wVar.d().a(wVar, w.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int v(o0 o0Var) {
        return o0Var instanceof G ? 256 : 34;
    }

    private int w(o0 o0Var, InterfaceC1464z interfaceC1464z) {
        return interfaceC1464z.b().k(((androidx.camera.core.impl.q) o0Var.j()).G(0));
    }

    static DeferrableSurface x(o0 o0Var) {
        List<DeferrableSurface> listO = o0Var instanceof G ? o0Var.w().o() : o0Var.w().k().i();
        p062m0.h.i(listO.size() <= 1);
        if (listO.size() == 1) {
            return listO.get(0);
        }
        return null;
    }

    private static int y(o0 o0Var) {
        if (o0Var instanceof X) {
            return 1;
        }
        return o0Var instanceof G ? 4 : 2;
    }

    Map<o0, I.f> A(N n5, int i5, boolean z4) {
        HashMap map = new HashMap();
        for (o0 o0Var : this.f1511a) {
            i iVar = this;
            map.put(o0Var, iVar.s(o0Var, this.f1521k, this.f1516f, n5, i5, z4));
            this = iVar;
        }
        return map;
    }

    Map<o0, H.d> B(N n5, N n6, int i5, boolean z4) {
        HashMap map = new HashMap();
        for (o0 o0Var : this.f1511a) {
            i iVar = this;
            int i6 = i5;
            I.f fVarS = iVar.s(o0Var, this.f1521k, this.f1516f, n5, i6, z4);
            b bVar = iVar.f1522l;
            InterfaceC1464z interfaceC1464z = iVar.f1517g;
            Objects.requireNonNull(interfaceC1464z);
            N n7 = n6;
            map.put(o0Var, H.d.c(fVarS, iVar.s(o0Var, bVar, interfaceC1464z, n7, i6, z4)));
            this = iVar;
            n6 = n7;
            i5 = i6;
        }
        return map;
    }

    AbstractC1447h D() {
        return this.f1518h;
    }

    void G(androidx.camera.core.impl.r rVar) {
        rVar.r(androidx.camera.core.impl.q.f7529w, this.f1521k.o(rVar));
        rVar.r(D.f7389B, Integer.valueOf(C(this.f1519i)));
        C1402x c1402xD = K.a.d(this.f1519i);
        if (c1402xD == null) {
            throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
        }
        rVar.r(p.f7519m, c1402xD);
        for (o0 o0Var : this.f1511a) {
            if (o0Var.j().x() != 0) {
                rVar.r(D.f7395H, Integer.valueOf(o0Var.j().x()));
            }
            if (o0Var.j().F() != 0) {
                rVar.r(D.f7394G, Integer.valueOf(o0Var.j().F()));
            }
        }
    }

    void H() {
        for (o0 o0Var : this.f1511a) {
            o0Var.L();
            o0Var.J();
        }
    }

    void I() {
        Iterator<o0> it = this.f1511a.iterator();
        while (it.hasNext()) {
            it.next().M();
        }
    }

    void J() {
        p117y.p.a();
        Iterator<o0> it = this.f1511a.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    void L(Map<o0, N> map) {
        this.f1512b.clear();
        this.f1512b.putAll(map);
        for (Map.Entry<o0, N> entry : this.f1512b.entrySet()) {
            o0 key = entry.getKey();
            N value = entry.getValue();
            key.T(value.n());
            key.S(value.r());
            key.W(value.s(), null);
            key.H();
        }
    }

    void N() {
        for (o0 o0Var : this.f1511a) {
            h hVar = this.f1513c.get(o0Var);
            Objects.requireNonNull(hVar);
            o0Var.U(hVar);
        }
    }

    @Override // u.o0.b
    public void c(o0 o0Var) {
        DeferrableSurface deferrableSurfaceX;
        p117y.p.a();
        N nE = E(o0Var);
        if (F(o0Var) && (deferrableSurfaceX = x(o0Var)) != null) {
            u(nE, deferrableSurfaceX, o0Var.w());
        }
    }

    @Override // u.o0.b
    public void g(o0 o0Var) {
        p117y.p.a();
        if (F(o0Var)) {
            return;
        }
        this.f1514d.put(o0Var, Boolean.TRUE);
        DeferrableSurface deferrableSurfaceX = x(o0Var);
        if (deferrableSurfaceX != null) {
            u(E(o0Var), deferrableSurfaceX, o0Var.w());
        }
    }

    @Override // u.o0.b
    public void h(o0 o0Var) {
        p117y.p.a();
        if (F(o0Var)) {
            this.f1514d.put(o0Var, Boolean.FALSE);
            E(o0Var).m();
        }
    }

    @Override // u.o0.b
    public void o(o0 o0Var) {
        p117y.p.a();
        if (F(o0Var)) {
            N nE = E(o0Var);
            DeferrableSurface deferrableSurfaceX = x(o0Var);
            if (deferrableSurfaceX != null) {
                u(nE, deferrableSurfaceX, o0Var.w());
            } else {
                nE.m();
            }
        }
    }

    void r() {
        for (o0 o0Var : this.f1511a) {
            h hVar = this.f1513c.get(o0Var);
            Objects.requireNonNull(hVar);
            o0Var.b(hVar, null, null, o0Var.k(true, this.f1515e));
        }
    }

    AbstractC1447h t() {
        return new a();
    }

    Set<o0> z() {
        return this.f1511a;
    }
}
