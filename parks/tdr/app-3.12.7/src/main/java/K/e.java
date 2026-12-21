package K;

import G.C0816t;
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
import p261u.AbstractC5138j;
import p261u.o0;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p313y.p;
import p313y.q;

/* JADX INFO: compiled from: StreamSharing.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e extends o0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private N f4372A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    w.b f4373B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    w.b f4374C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private w.c f4375D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f4376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i f4377r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p261u.N f4378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p261u.N f4379t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private W f4380u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private W f4381v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r f4382w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private N f4383x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private N f4384y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private N f4385z;

    /* JADX INFO: compiled from: StreamSharing.java */
    interface a {
        com.google.common.util.concurrent.f<Void> a(int i10, int i11);
    }

    public e(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, p261u.N n10, p261u.N n11, Set<o0> set, E e10) {
        super(l0(set));
        this.f4376q = l0(set);
        this.f4378s = n10;
        this.f4379t = n11;
        this.f4377r = new i(interfaceC5677z, interfaceC5677z2, set, e10, new a() { // from class: K.d
            @Override // K.e.a
            public final com.google.common.util.concurrent.f a(int i10, int i11) {
                return e.Z(this.f4371a, i10, i11);
            }
        });
    }

    public static /* synthetic */ void Y(e eVar, String str, String str2, D d10, x xVar, x xVar2, w wVar, w.g gVar) {
        if (eVar.g() == null) {
            return;
        }
        eVar.b0();
        eVar.V(eVar.c0(str, str2, d10, xVar, xVar2));
        eVar.G();
        eVar.f4377r.J();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f Z(e eVar, int i10, int i11) {
        W w10 = eVar.f4381v;
        return w10 != null ? w10.e().c(i10, i11) : A.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void a0(w.b bVar, final String str, final String str2, final D<?> d10, final x xVar, final x xVar2) {
        w.c cVar = this.f4375D;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: K.c
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                e.Y(this.f4365a, str, str2, d10, xVar, xVar2, wVar, gVar);
            }
        });
        this.f4375D = cVar2;
        bVar.q(cVar2);
    }

    private void b0() {
        w.c cVar = this.f4375D;
        if (cVar != null) {
            cVar.b();
            this.f4375D = null;
        }
        N n10 = this.f4383x;
        if (n10 != null) {
            n10.i();
            this.f4383x = null;
        }
        N n11 = this.f4384y;
        if (n11 != null) {
            n11.i();
            this.f4384y = null;
        }
        N n12 = this.f4385z;
        if (n12 != null) {
            n12.i();
            this.f4385z = null;
        }
        N n13 = this.f4372A;
        if (n13 != null) {
            n13.i();
            this.f4372A = null;
        }
        W w10 = this.f4381v;
        if (w10 != null) {
            w10.f();
            this.f4381v = null;
        }
        r rVar = this.f4382w;
        if (rVar != null) {
            rVar.d();
            this.f4382w = null;
        }
        W w11 = this.f4380u;
        if (w11 != null) {
            w11.f();
            this.f4380u = null;
        }
    }

    private List<w> c0(String str, String str2, D<?> d10, x xVar, x xVar2) {
        p.a();
        if (xVar2 != null) {
            d0(str, str2, d10, xVar, xVar2);
            e0(str, str2, d10, xVar, xVar2);
            this.f4382w = m0(g(), s(), xVar, this.f4378s, this.f4379t);
            Map<o0, H.d> mapB = this.f4377r.B(this.f4385z, this.f4372A, y(), A() != null);
            r.c cVarG = this.f4382w.g(r.b.d(this.f4385z, this.f4372A, new ArrayList(mapB.values())));
            HashMap map = new HashMap();
            for (Map.Entry<o0, H.d> entry : mapB.entrySet()) {
                map.put(entry.getKey(), cVarG.get(entry.getValue()));
            }
            this.f4377r.L(map);
            return List.of(this.f4373B.o(), this.f4374C.o());
        }
        d0(str, str2, d10, xVar, null);
        InterfaceC5677z interfaceC5677zG = g();
        Objects.requireNonNull(interfaceC5677zG);
        this.f4381v = q0(interfaceC5677zG, xVar);
        Map<o0, I.f> mapA = this.f4377r.A(this.f4385z, y(), A() != null);
        W.c cVarJ = this.f4381v.j(W.b.c(this.f4385z, new ArrayList(mapA.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry<o0, I.f> entry2 : mapA.entrySet()) {
            map2.put(entry2.getKey(), cVarJ.get(entry2.getValue()));
        }
        this.f4377r.L(map2);
        return List.of(this.f4373B.o());
    }

    private void d0(String str, String str2, D<?> d10, x xVar, x xVar2) {
        Matrix matrixV = v();
        InterfaceC5677z interfaceC5677zG = g();
        Objects.requireNonNull(interfaceC5677zG);
        boolean zP = interfaceC5677zG.p();
        Rect rectJ0 = j0(xVar.e());
        Objects.requireNonNull(rectJ0);
        InterfaceC5677z interfaceC5677zG2 = g();
        Objects.requireNonNull(interfaceC5677zG2);
        int iQ = q(interfaceC5677zG2);
        InterfaceC5677z interfaceC5677zG3 = g();
        Objects.requireNonNull(interfaceC5677zG3);
        N n10 = new N(3, 34, xVar, matrixV, zP, rectJ0, iQ, -1, C(interfaceC5677zG3));
        this.f4383x = n10;
        InterfaceC5677z interfaceC5677zG4 = g();
        Objects.requireNonNull(interfaceC5677zG4);
        this.f4385z = p0(n10, interfaceC5677zG4);
        w.b bVarF0 = f0(this.f4383x, d10, xVar);
        this.f4373B = bVarF0;
        a0(bVarF0, str, str2, d10, xVar, xVar2);
    }

    private void e0(String str, String str2, D<?> d10, x xVar, x xVar2) {
        Matrix matrixV = v();
        InterfaceC5677z interfaceC5677zS = s();
        Objects.requireNonNull(interfaceC5677zS);
        boolean zP = interfaceC5677zS.p();
        Rect rectJ0 = j0(xVar2.e());
        Objects.requireNonNull(rectJ0);
        InterfaceC5677z interfaceC5677zS2 = s();
        Objects.requireNonNull(interfaceC5677zS2);
        int iQ = q(interfaceC5677zS2);
        InterfaceC5677z interfaceC5677zS3 = s();
        Objects.requireNonNull(interfaceC5677zS3);
        N n10 = new N(3, 34, xVar2, matrixV, zP, rectJ0, iQ, -1, C(interfaceC5677zS3));
        this.f4384y = n10;
        InterfaceC5677z interfaceC5677zS4 = s();
        Objects.requireNonNull(interfaceC5677zS4);
        this.f4372A = p0(n10, interfaceC5677zS4);
        w.b bVarF0 = f0(this.f4384y, d10, xVar2);
        this.f4374C = bVarF0;
        a0(bVarF0, str, str2, d10, xVar, xVar2);
    }

    private w.b f0(N n10, D<?> d10, x xVar) {
        w.b bVarP = w.b.p(d10, xVar.e());
        t0(bVarP);
        s0(xVar.e(), bVarP);
        bVarP.m(n10.o(), xVar.b(), null, -1);
        bVarP.j(this.f4377r.D());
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

    private Rect k0(N n10) {
        return ((AbstractC5138j) p146l0.h.g(l())).h() == 1 ? q.p(n10.s().e()) : n10.n();
    }

    private static g l0(Set<o0> set) {
        androidx.camera.core.impl.r rVarA = new f().a();
        rVarA.r(androidx.camera.core.impl.p.f16870l, 34);
        ArrayList arrayList = new ArrayList();
        for (o0 o0Var : set) {
            if (o0Var.j().b(D.f16745F)) {
                arrayList.add(o0Var.j().P());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        rVarA.r(g.f4387J, arrayList);
        rVarA.r(androidx.camera.core.impl.q.f16875q, 2);
        return new g(t.a0(rVarA));
    }

    private r m0(InterfaceC5677z interfaceC5677z, InterfaceC5677z interfaceC5677z2, x xVar, p261u.N n10, p261u.N n11) {
        return new r(interfaceC5677z, interfaceC5677z2, H.o.a.a(xVar.b(), n10, n11));
    }

    private boolean n0() {
        if (((AbstractC5138j) p146l0.h.g(l())).h() == 1) {
            InterfaceC5677z interfaceC5677z = (InterfaceC5677z) p146l0.h.g(g());
            if (interfaceC5677z.l() && interfaceC5677z.p()) {
                return true;
            }
        }
        return false;
    }

    private int o0() {
        if (((AbstractC5138j) p146l0.h.g(l())).h() == 1) {
            return q((InterfaceC5677z) p146l0.h.g(g()));
        }
        return 0;
    }

    private N p0(N n10, InterfaceC5677z interfaceC5677z) {
        if (l() == null || l().h() == 2 || l().e() == 1) {
            return n10;
        }
        this.f4380u = new W(interfaceC5677z, l().a());
        int iO0 = o0();
        Rect rectK0 = k0(n10);
        I.f fVarI = I.f.i(n10.t(), n10.p(), rectK0, q.f(rectK0, iO0), iO0, n0(), true);
        N n11 = this.f4380u.j(W.b.c(n10, Collections.singletonList(fVarI))).get(fVarI);
        Objects.requireNonNull(n11);
        return n11;
    }

    private W q0(InterfaceC5677z interfaceC5677z, x xVar) {
        if (l() == null || l().e() != 1) {
            return new W(interfaceC5677z, C0816t.a.a(xVar.b()));
        }
        W w10 = new W(interfaceC5677z, l().a());
        this.f4380u = w10;
        return w10;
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

    @Override // p261u.o0
    public void I() {
        super.I();
        this.f4377r.r();
    }

    @Override // p261u.o0
    protected D<?> K(InterfaceC5676y interfaceC5676y, D.a<?, ?, ?> aVar) {
        this.f4377r.G(aVar.a());
        return aVar.b();
    }

    @Override // p261u.o0
    public void L() {
        super.L();
        this.f4377r.H();
    }

    @Override // p261u.o0
    public void M() {
        super.M();
        this.f4377r.I();
    }

    @Override // p261u.o0
    protected x N(androidx.camera.core.impl.k kVar) {
        this.f4373B.g(kVar);
        V(List.of(this.f4373B.o()));
        return e().g().d(kVar).a();
    }

    @Override // p261u.o0
    protected x O(x xVar, x xVar2) {
        V(c0(i(), t(), j(), xVar, xVar2));
        E();
        return xVar;
    }

    @Override // p261u.o0
    public void P() {
        super.P();
        b0();
        this.f4377r.N();
    }

    public Set<o0> i0() {
        return this.f4377r.z();
    }

    @Override // p261u.o0
    public D<?> k(boolean z10, E e10) {
        androidx.camera.core.impl.k kVarA = e10.a(this.f4376q.P(), 1);
        if (z10) {
            kVarA = androidx.camera.core.impl.k.Q(kVarA, this.f4376q.m());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    @Override // p261u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // p261u.o0
    public D.a<?, ?, ?> z(androidx.camera.core.impl.k kVar) {
        return new f(s.c0(kVar));
    }
}
