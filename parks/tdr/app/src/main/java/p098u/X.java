package p098u;

import G.N;
import G.W;
import I.f;
import J.d;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.p;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p062m0.h;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class X extends o0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f19954y = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Executor f19955z = p122z.a.d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f19956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Executor f19957r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    w.b f19958s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DeferrableSurface f19959t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private N f19960u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    n0 f19961v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private W f19962w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w.c f19963x;

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements D.a<X, u, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f19964a;

        public a() {
            this(s.b0());
        }

        static a d(k kVar) {
            return new a(s.c0(kVar));
        }

        @Override // p098u.InterfaceC1403y
        public r a() {
            return this.f19964a;
        }

        public X c() {
            u uVarB = b();
            q.w(uVarB);
            return new X(uVarB);
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public u b() {
            return new u(t.a0(this.f19964a));
        }

        public a f(E.b bVar) {
            a().r(D.f7393F, bVar);
            return this;
        }

        public a g(C1402x c1402x) {
            a().r(p.f7519m, c1402x);
            return this;
        }

        public a h(J.c cVar) {
            a().r(q.f7528v, cVar);
            return this;
        }

        public a i(int i5) {
            a().r(D.f7389B, Integer.valueOf(i5));
            return this;
        }

        @Deprecated
        public a j(int i5) {
            if (i5 == -1) {
                i5 = 0;
            }
            a().r(q.f7520n, Integer.valueOf(i5));
            return this;
        }

        public a k(Class<X> cls) {
            a().r(B.k.f155c, cls);
            if (a().g(B.k.f154b, null) == null) {
                l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a l(String str) {
            a().r(B.k.f154b, str);
            return this;
        }

        private a(s sVar) {
            this.f19964a = sVar;
            Class cls = (Class) sVar.g(B.k.f155c, null);
            if (cls != null && !cls.equals(X.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            f(E.b.PREVIEW);
            k(X.class);
            k.a<Integer> aVar = q.f7523q;
            if (((Integer) sVar.g(aVar, -1)).intValue() == -1) {
                sVar.r(aVar, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final J.c f19965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final u f19966b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C1402x f19967c;

        static {
            J.c cVarA = new J.c.a().d(J.a.f1346c).f(d.f1358c).a();
            f19965a = cVarA;
            C1402x c1402x = C1402x.f20153c;
            f19967c = c1402x;
            f19966b = new a().i(2).j(0).h(cVarA).g(c1402x).b();
        }

        public u a() {
            return f19966b;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void a(n0 n0Var);
    }

    X(u uVar) {
        super(uVar);
        this.f19957r = f19955z;
    }

    public static /* synthetic */ void Y(X x4, w wVar, w.g gVar) {
        if (x4.g() == null) {
            return;
        }
        x4.l0((u) x4.j(), x4.e());
        x4.G();
    }

    private void b0(w.b bVar, x xVar) {
        if (this.f19956q != null) {
            bVar.m(this.f19959t, xVar.b(), p(), n());
        }
        w.c cVar = this.f19963x;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: u.W
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                X.Y(this.f19953a, wVar, gVar);
            }
        });
        this.f19963x = cVar2;
        bVar.q(cVar2);
    }

    private void c0() {
        w.c cVar = this.f19963x;
        if (cVar != null) {
            cVar.b();
            this.f19963x = null;
        }
        DeferrableSurface deferrableSurface = this.f19959t;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f19959t = null;
        }
        W w4 = this.f19962w;
        if (w4 != null) {
            w4.f();
            this.f19962w = null;
        }
        N n5 = this.f19960u;
        if (n5 != null) {
            n5.i();
            this.f19960u = null;
        }
        this.f19961v = null;
    }

    private w.b d0(u uVar, x xVar) {
        p117y.p.a();
        InterfaceC1464z interfaceC1464zG = g();
        Objects.requireNonNull(interfaceC1464zG);
        final InterfaceC1464z interfaceC1464z = interfaceC1464zG;
        c0();
        h.i(this.f19960u == null);
        Matrix matrixV = v();
        boolean zP = interfaceC1464z.p();
        Rect rectE0 = e0(xVar.e());
        Objects.requireNonNull(rectE0);
        this.f19960u = new N(1, 34, xVar, matrixV, zP, rectE0, r(interfaceC1464z, C(interfaceC1464z)), d(), k0(interfaceC1464z));
        AbstractC1389j abstractC1389jL = l();
        if (abstractC1389jL != null) {
            this.f19962w = new W(interfaceC1464z, abstractC1389jL.a());
            this.f19960u.e(new Runnable() { // from class: u.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19948a.G();
                }
            });
            f fVarJ = f.j(this.f19960u);
            N n5 = this.f19962w.j(W.b.c(this.f19960u, Collections.singletonList(fVarJ))).get(fVarJ);
            Objects.requireNonNull(n5);
            n5.e(new Runnable() { // from class: u.U
                @Override // java.lang.Runnable
                public final void run() {
                    X x4 = this.f19949a;
                    x4.f0(x4.f19960u, interfaceC1464z);
                }
            });
            this.f19961v = n5.k(interfaceC1464z);
            this.f19959t = this.f19960u.o();
        } else {
            this.f19960u.e(new Runnable() { // from class: u.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f19948a.G();
                }
            });
            n0 n0VarK = this.f19960u.k(interfaceC1464z);
            this.f19961v = n0VarK;
            this.f19959t = n0VarK.m();
        }
        if (this.f19956q != null) {
            g0();
        }
        w.b bVarP = w.b.p(uVar, xVar.e());
        bVarP.r(xVar.c());
        bVarP.v(uVar.F());
        if (xVar.d() != null) {
            bVarP.g(xVar.d());
        }
        b0(bVarP, xVar);
        return bVarP;
    }

    private Rect e0(Size size) {
        if (A() != null) {
            return A();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(N n5, InterfaceC1464z interfaceC1464z) {
        p117y.p.a();
        if (interfaceC1464z == g()) {
            n5.v();
        }
    }

    private void g0() {
        h0();
        final c cVar = (c) h.g(this.f19956q);
        final n0 n0Var = (n0) h.g(this.f19961v);
        this.f19957r.execute(new Runnable() { // from class: u.V
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(n0Var);
            }
        });
    }

    private void h0() {
        InterfaceC1464z interfaceC1464zG = g();
        N n5 = this.f19960u;
        if (interfaceC1464zG == null || n5 == null) {
            return;
        }
        n5.z(r(interfaceC1464zG, C(interfaceC1464zG)), d());
    }

    private boolean k0(InterfaceC1464z interfaceC1464z) {
        return interfaceC1464z.p() && C(interfaceC1464z);
    }

    private void l0(u uVar, x xVar) {
        w.b bVarD0 = d0(uVar, xVar);
        this.f19958s = bVarD0;
        V(List.of(bVarD0.o()));
    }

    @Override // p098u.o0
    protected D<?> K(InterfaceC1463y interfaceC1463y, D.a<?, ?, ?> aVar) {
        aVar.a().r(p.f7518l, 34);
        return aVar.b();
    }

    @Override // p098u.o0
    protected x N(k kVar) {
        this.f19958s.g(kVar);
        V(List.of(this.f19958s.o()));
        return e().g().d(kVar).a();
    }

    @Override // p098u.o0
    protected x O(x xVar, x xVar2) {
        l0((u) j(), xVar);
        return xVar;
    }

    @Override // p098u.o0
    public void P() {
        c0();
    }

    @Override // p098u.o0
    public void T(Rect rect) {
        super.T(rect);
        h0();
    }

    public void i0(Executor executor, c cVar) {
        p117y.p.a();
        if (cVar == null) {
            this.f19956q = null;
            F();
            return;
        }
        this.f19956q = cVar;
        this.f19957r = executor;
        if (f() != null) {
            l0((u) j(), e());
            G();
        }
        E();
    }

    public void j0(c cVar) {
        i0(f19955z, cVar);
    }

    @Override // p098u.o0
    public D<?> k(boolean z4, E e5) {
        b bVar = f19954y;
        k kVarA = e5.a(bVar.a().P(), 1);
        if (z4) {
            kVarA = k.Q(kVarA, bVar.a());
        }
        if (kVarA == null) {
            return null;
        }
        return z(kVarA).b();
    }

    public String toString() {
        return "Preview:" + o();
    }

    @Override // p098u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // p098u.o0
    public D.a<?, ?, ?> z(k kVar) {
        return a.d(kVar);
    }
}
