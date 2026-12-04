package K;

import G.C0362t;
import G.N;
import G.W;
import H.r;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p098u.AbstractC1389j;
import p098u.o0;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p117y.p;
import p117y.q;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e extends o0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private N f1490A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    w.b f1491B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    w.b f1492C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private w.c f1493D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f1494q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i f1495r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p098u.N f1496s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p098u.N f1497t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private W f1498u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private W f1499v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f1500w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private N f1501x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private N f1502y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private N f1503z;

    /* JADX INFO: compiled from: StreamSharing.java */
    interface a {
        com.google.common.util.concurrent.f<Void> a(int i5, int i6);
    }

    public e(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, p098u.N n5, p098u.N n6, Set<o0> set, E e5) {
        super(l0(set));
        this.f1494q = l0(set);
        this.f1496s = n5;
        this.f1497t = n6;
        this.f1495r = new i(interfaceC1464z, interfaceC1464z2, set, e5, new a() { // from class: K.d
            @Override // K.e.a
            public final com.google.common.util.concurrent.f a(int i5, int i6) {
                return e.Z(this.f1489a, i5, i6);
            }
        });
    }

    public static /* synthetic */ void Y(e eVar, String str, String str2, D d5, x xVar, x xVar2, w wVar, w.g gVar) {
        if (eVar.g() == null) {
            return;
        }
        eVar.b0();
        eVar.V(eVar.c0(str, str2, d5, xVar, xVar2));
        eVar.G();
        eVar.f1495r.J();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f Z(e eVar, int i5, int i6) {
        W w4 = eVar.f1499v;
        return w4 != null ? w4.e().c(i5, i6) : A.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void a0(w.b bVar, final String str, final String str2, final D<?> d5, final x xVar, final x xVar2) {
        w.c cVar = this.f1493D;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: K.c
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                e.Y(this.f1483a, str, str2, d5, xVar, xVar2, wVar, gVar);
            }
        });
        this.f1493D = cVar2;
        bVar.q(cVar2);
    }

    private void b0() {
        w.c cVar = this.f1493D;
        if (cVar != null) {
            cVar.b();
            this.f1493D = null;
        }
        N n5 = this.f1501x;
        if (n5 != null) {
            n5.i();
            this.f1501x = null;
        }
        N n6 = this.f1502y;
        if (n6 != null) {
            n6.i();
            this.f1502y = null;
        }
        N n7 = this.f1503z;
        if (n7 != null) {
            n7.i();
            this.f1503z = null;
        }
        N n8 = this.f1490A;
        if (n8 != null) {
            n8.i();
            this.f1490A = null;
        }
        W w4 = this.f1499v;
        if (w4 != null) {
            w4.f();
            this.f1499v = null;
        }
        r rVar = this.f1500w;
        if (rVar != null) {
            rVar.d();
            this.f1500w = null;
        }
        W w5 = this.f1498u;
        if (w5 != null) {
            w5.f();
            this.f1498u = null;
        }
    }

    private List<w> c0(String str, String str2, D<?> d5, x xVar, x xVar2) {
        p.a();
        if (xVar2 != null) {
            d0(str, str2, d5, xVar, xVar2);
            e0(str, str2, d5, xVar, xVar2);
            this.f1500w = m0(g(), s(), xVar, this.f1496s, this.f1497t);
            Map<o0, H.d> mapB = this.f1495r.B(this.f1503z, this.f1490A, y(), A() != null);
            r.c cVarG = this.f1500w.g(r.b.d(this.f1503z, this.f1490A, new ArrayList(mapB.values())));
            HashMap map = new HashMap();
            for (Map.Entry<o0, H.d> entry : mapB.entrySet()) {
                map.put(entry.getKey(), cVarG.get(entry.getValue()));
            }
            this.f1495r.L(map);
            return List.of(this.f1491B.o(), this.f1492C.o());
        }
        d0(str, str2, d5, xVar, null);
        InterfaceC1464z interfaceC1464zG = g();
        Objects.requireNonNull(interfaceC1464zG);
        this.f1499v = q0(interfaceC1464zG, xVar);
        Map<o0, I.f> mapA = this.f1495r.A(this.f1503z, y(), A() != null);
        W.c cVarJ = this.f1499v.j(W.b.c(this.f1503z, new ArrayList(mapA.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry<o0, I.f> entry2 : mapA.entrySet()) {
            map2.put(entry2.getKey(), cVarJ.get(entry2.getValue()));
        }
        this.f1495r.L(map2);
        return List.of(this.f1491B.o());
    }

    private void d0(String str, String str2, D<?> d5, x xVar, x xVar2) {
        Matrix matrixV = v();
        InterfaceC1464z interfaceC1464zG = g();
        Objects.requireNonNull(interfaceC1464zG);
        boolean zP = interfaceC1464zG.p();
        Rect rectJ0 = j0(xVar.e());
        Objects.requireNonNull(rectJ0);
        InterfaceC1464z interfaceC1464zG2 = g();
        Objects.requireNonNull(interfaceC1464zG2);
        int iQ = q(interfaceC1464zG2);
        InterfaceC1464z interfaceC1464zG3 = g();
        Objects.requireNonNull(interfaceC1464zG3);
        N n5 = new N(3, 34, xVar, matrixV, zP, rectJ0, iQ, -1, C(interfaceC1464zG3));
        this.f1501x = n5;
        InterfaceC1464z interfaceC1464zG4 = g();
        Objects.requireNonNull(interfaceC1464zG4);
        this.f1503z = p0(n5, interfaceC1464zG4);
        w.b bVarF0 = f0(this.f1501x, d5, xVar);
        this.f1491B = bVarF0;
        a0(bVarF0, str, str2, d5, xVar, xVar2);
    }

    private void e0(String str, String str2, D<?> d5, x xVar, x xVar2) {
        Matrix matrixV = v();
        InterfaceC1464z interfaceC1464zS = s();
        Objects.requireNonNull(interfaceC1464zS);
        boolean zP = interfaceC1464zS.p();
        Rect rectJ0 = j0(xVar2.e());
        Objects.requireNonNull(rectJ0);
        InterfaceC1464z interfaceC1464zS2 = s();
        Objects.requireNonNull(interfaceC1464zS2);
        int iQ = q(interfaceC1464zS2);
        InterfaceC1464z interfaceC1464zS3 = s();
        Objects.requireNonNull(interfaceC1464zS3);
        N n5 = new N(3, 34, xVar2, matrixV, zP, rectJ0, iQ, -1, C(interfaceC1464zS3));
        this.f1502y = n5;
        InterfaceC1464z interfaceC1464zS4 = s();
        Objects.requireNonNull(interfaceC1464zS4);
        this.f1490A = p0(n5, interfaceC1464zS4);
        w.b bVarF0 = f0(this.f1502y, d5, xVar2);
        this.f1492C = bVarF0;
        a0(bVarF0, str, str2, d5, xVar, xVar2);
    }

    private w.b f0(N n5, D<?> d5, x xVar) {
        w.b bVarP = w.b.p(d5, xVar.e());
        t0(bVarP);
        s0(xVar.e(), bVarP);
        bVarP.m(n5.o(), xVar.b(), null, -1);
        bVarP.j(this.f1495r.D());
        if (xVar.d() != null) {
            bVarP.g(xVar.d());
        }
        return bVarP;
    }

    public static List<E.b> g0(o0 o0Var) {
        ArrayList arrayList = new ArrayList();
        if (!r0(o0Var)) {
            arrayList.add(o0Var.j().P());
            return arrayList;
        }
        Iterator<o0> it = ((e) o0Var).i0().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().j().P());
        }
        return arrayList;
    }

    private static int h0(o0 o0Var) {
        return o0Var.j().L().p();
    }

    private Rect j0(Size size) {
        return A() != null ? A() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private Rect k0(N n5) {
        return ((AbstractC1389j) p062m0.h.g(l())).h() == 1 ? q.p(n5.s().e()) : n5.n();
    }

    private static g l0(Set<o0> set) {
        androidx.camera.core.impl.r rVarA = new f().a();
        rVarA.r(androidx.camera.core.impl.p.f7518l, 34);
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : set) {
            if (o0Var.j().b(D.f7393F)) {
                arrayList.add(o0Var.j().P());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        rVarA.r(g.f1505J, arrayList);
        rVarA.r(androidx.camera.core.impl.q.f7523q, 2);
        return new g(t.a0(rVarA));
    }

    private r m0(InterfaceC1464z interfaceC1464z, InterfaceC1464z interfaceC1464z2, x xVar, p098u.N n5, p098u.N n6) {
        return new r(interfaceC1464z, interfaceC1464z2, H.o.a.a(xVar.b(), n5, n6));
    }

    private boolean n0() {
        if (((AbstractC1389j) p062m0.h.g(l())).h() == 1) {
            InterfaceC1464z interfaceC1464z = (InterfaceC1464z) p062m0.h.g(g());
            if (interfaceC1464z.l() && interfaceC1464z.p()) {
                return true;
            }
        }
        return false;
    }

    private int o0() {
        if (((AbstractC1389j) p062m0.h.g(l())).h() == 1) {
            return q((InterfaceC1464z) p062m0.h.g(g()));
        }
        return 0;
    }

    private N p0(N n5, InterfaceC1464z interfaceC1464z) {
        if (l() == null || l().h() == 2 || l().e() == 1) {
            return n5;
        }
        this.f1498u = new W(interfaceC1464z, l().a());
        int iO0 = o0();
        Rect rectK0 = k0(n5);
        I.f fVarI = I.f.i(n5.t(), n5.p(), rectK0, q.f(rectK0, iO0), iO0, n0(), true);
        N n6 = this.f1498u.j(W.b.c(n5, Collections.singletonList(fVarI))).get(fVarI);
        Objects.requireNonNull(n6);
        return n6;
    }

    private W q0(InterfaceC1464z interfaceC1464z, x xVar) {
        if (l() == null || l().e() != 1) {
            return new W(interfaceC1464z, C0362t.a.a(xVar.b()));
        }
        W w4 = new W(interfaceC1464z, l().a());
        this.f1498u = w4;
        return w4;
    }

    public static boolean r0(o0 o0Var) {
        return o0Var instanceof e;
    }

    private void s0(Size size, w.b bVar) {
        Iterator<o0> it = i0().iterator();
        while (it.hasNext()) {
            w wVarO = w.b.p(it.next().j(), size).o();
            bVar.c(wVarO.j());
            bVar.a(wVarO.n());
            bVar.d(wVarO.l());
            bVar.b(wVarO.c());
            bVar.g(wVarO.f());
        }
    }

    private void t0(w.b bVar) {
        Iterator<o0> it = i0().iterator();
        int iE = -1;
        while (it.hasNext()) {
            iE = w.e(iE, h0(it.next()));
        }
        if (iE != -1) {
            bVar.w(iE);
        }
    }

    @Override // p098u.o0
    public void I() {
        super.I();
        this.f1495r.r();
    }

    @Override // p098u.o0
    protected D<?> K(InterfaceC1463y interfaceC1463y, D.a<?, ?, ?> aVar) {
        this.f1495r.G(aVar.a());
        return aVar.b();
    }

    @Override // p098u.o0
    public void L() {
        super.L();
        this.f1495r.H();
    }

    @Override // p098u.o0
    public void M() {
        super.M();
        this.f1495r.I();
    }

    @Override // p098u.o0
    protected x N(androidx.camera.core.impl.k kVar) {
        this.f1491B.g(kVar);
        V(List.of(this.f1491B.o()));
        return e().g().d(kVar).a();
    }

    @Override // p098u.o0
    protected x O(x xVar, x xVar2) {
        V(c0(i(), t(), j(), xVar, xVar2));
        E();
        return xVar;
    }

    @Override // p098u.o0
    public void P() {
        super.P();
        b0();
        this.f1495r.N();
    }

    public Set<o0> i0() {
        return this.f1495r.z();
    }

    @Override // p098u.o0
    public D<?> k(boolean z4, E e5) {
        androidx.camera.core.impl.k kVarA = e5.a(this.f1494q.P(), 1);
        if (z4) {
            kVarA = androidx.camera.core.impl.k.Q(kVarA, this.f1494q.m());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    @Override // p098u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // p098u.o0
    public D.a<?, ?, ?> z(androidx.camera.core.impl.k kVar) {
        return new f(s.c0(kVar));
    }
}
