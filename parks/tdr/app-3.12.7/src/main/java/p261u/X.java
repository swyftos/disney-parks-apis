package p261u;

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
import p146l0.h;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: Preview.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class X extends o0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f54635y = new b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Executor f54636z = p326z.a.d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f54637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Executor f54638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    w.b f54639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private DeferrableSurface f54640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private N f54641u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    n0 f54642v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private W f54643w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private w.c f54644x;

    /* JADX INFO: compiled from: Preview.java */
    public static final class a implements D.a<X, u, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f54645a;

        public a() {
            this(s.b0());
        }

        static a d(k kVar) {
            return new a(s.c0(kVar));
        }

        @Override // p261u.InterfaceC5152y
        public r a() {
            return this.f54645a;
        }

        public X c() {
            u uVarB = b();
            q.w(uVarB);
            return new X(uVarB);
        }

        @Override // androidx.camera.core.impl.D.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public u b() {
            return new u(t.a0(this.f54645a));
        }

        public a f(E.b bVar) {
            a().r(D.f16745F, bVar);
            return this;
        }

        public a g(C5151x c5151x) {
            a().r(p.f16871m, c5151x);
            return this;
        }

        public a h(J.c cVar) {
            a().r(q.f16880v, cVar);
            return this;
        }

        public a i(int i10) {
            a().r(D.f16741B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public a j(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(q.f16872n, Integer.valueOf(i10));
            return this;
        }

        public a k(Class<X> cls) {
            a().r(B.k.f429c, cls);
            if (a().g(B.k.f428b, null) == null) {
                l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a l(String str) {
            a().r(B.k.f428b, str);
            return this;
        }

        private a(s sVar) {
            this.f54645a = sVar;
            Class cls = (Class) sVar.g(B.k.f429c, null);
            if (cls != null && !cls.equals(X.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            f(E.b.PREVIEW);
            k(X.class);
            k.a<Integer> aVar = q.f16875q;
            if (((Integer) sVar.g(aVar, -1)).intValue() == -1) {
                sVar.r(aVar, 2);
            }
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final J.c f54646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final u f54647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final C5151x f54648c;

        static {
            J.c cVarA = new J.c.a().d(J.a.f3074c).f(d.f3086c).a();
            f54646a = cVarA;
            C5151x c5151x = C5151x.f54834c;
            f54648c = c5151x;
            f54647b = new a().i(2).j(0).h(cVarA).g(c5151x).b();
        }

        public u a() {
            return f54647b;
        }
    }

    /* JADX INFO: compiled from: Preview.java */
    public interface c {
        void a(n0 n0Var);
    }

    X(u uVar) {
        super(uVar);
        this.f54638r = f54636z;
    }

    public static /* synthetic */ void Y(X x10, w wVar, w.g gVar) {
        if (x10.g() == null) {
            return;
        }
        x10.l0((u) x10.j(), x10.e());
        x10.G();
    }

    private void b0(w.b bVar, x xVar) {
        if (this.f54637q != null) {
            bVar.m(this.f54640t, xVar.b(), p(), n());
        }
        w.c cVar = this.f54644x;
        if (cVar != null) {
            cVar.b();
        }
        w.c cVar2 = new w.c(new w.d() { // from class: u.W
            @Override // androidx.camera.core.impl.w.d
            public final void a(w wVar, w.g gVar) {
                X.Y(this.f54634a, wVar, gVar);
            }
        });
        this.f54644x = cVar2;
        bVar.q(cVar2);
    }

    private void c0() {
        w.c cVar = this.f54644x;
        if (cVar != null) {
            cVar.b();
            this.f54644x = null;
        }
        DeferrableSurface deferrableSurface = this.f54640t;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f54640t = null;
        }
        W w10 = this.f54643w;
        if (w10 != null) {
            w10.f();
            this.f54643w = null;
        }
        N n10 = this.f54641u;
        if (n10 != null) {
            n10.i();
            this.f54641u = null;
        }
        this.f54642v = null;
    }

    private w.b d0(u uVar, x xVar) {
        p313y.p.a();
        InterfaceC5677z interfaceC5677zG = g();
        Objects.requireNonNull(interfaceC5677zG);
        final InterfaceC5677z interfaceC5677z = interfaceC5677zG;
        c0();
        h.i(this.f54641u == null);
        Matrix matrixV = v();
        boolean zP = interfaceC5677z.p();
        Rect rectE0 = e0(xVar.e());
        Objects.requireNonNull(rectE0);
        this.f54641u = new N(1, 34, xVar, matrixV, zP, rectE0, r(interfaceC5677z, C(interfaceC5677z)), d(), k0(interfaceC5677z));
        AbstractC5138j abstractC5138jL = l();
        if (abstractC5138jL != null) {
            this.f54643w = new W(interfaceC5677z, abstractC5138jL.a());
            this.f54641u.e(new Runnable() { // from class: u.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54629a.G();
                }
            });
            f fVarJ = f.j(this.f54641u);
            N n10 = this.f54643w.j(W.b.c(this.f54641u, Collections.singletonList(fVarJ))).get(fVarJ);
            Objects.requireNonNull(n10);
            n10.e(new Runnable() { // from class: u.U
                @Override // java.lang.Runnable
                public final void run() {
                    X x10 = this.f54630a;
                    x10.f0(x10.f54641u, interfaceC5677z);
                }
            });
            this.f54642v = n10.k(interfaceC5677z);
            this.f54640t = this.f54641u.o();
        } else {
            this.f54641u.e(new Runnable() { // from class: u.T
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54629a.G();
                }
            });
            n0 n0VarK = this.f54641u.k(interfaceC5677z);
            this.f54642v = n0VarK;
            this.f54640t = n0VarK.m();
        }
        if (this.f54637q != null) {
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
    public void f0(N n10, InterfaceC5677z interfaceC5677z) {
        p313y.p.a();
        if (interfaceC5677z == g()) {
            n10.v();
        }
    }

    private void g0() {
        h0();
        final c cVar = (c) h.g(this.f54637q);
        final n0 n0Var = (n0) h.g(this.f54642v);
        this.f54638r.execute(new Runnable() { // from class: u.V
            @Override // java.lang.Runnable
            public final void run() {
                cVar.a(n0Var);
            }
        });
    }

    private void h0() {
        InterfaceC5677z interfaceC5677zG = g();
        N n10 = this.f54641u;
        if (interfaceC5677zG == null || n10 == null) {
            return;
        }
        n10.z(r(interfaceC5677zG, C(interfaceC5677zG)), d());
    }

    private boolean k0(InterfaceC5677z interfaceC5677z) {
        return interfaceC5677z.p() && C(interfaceC5677z);
    }

    private void l0(u uVar, x xVar) {
        w.b bVarD0 = d0(uVar, xVar);
        this.f54639s = bVarD0;
        V(List.of(bVarD0.o()));
    }

    @Override // p261u.o0
    protected D<?> K(InterfaceC5676y interfaceC5676y, D.a<?, ?, ?> aVar) {
        aVar.a().r(p.f16870l, 34);
        return aVar.b();
    }

    @Override // p261u.o0
    protected x N(k kVar) {
        this.f54639s.g(kVar);
        V(List.of(this.f54639s.o()));
        return e().g().d(kVar).a();
    }

    @Override // p261u.o0
    protected x O(x xVar, x xVar2) {
        l0((u) j(), xVar);
        return xVar;
    }

    @Override // p261u.o0
    public void P() {
        c0();
    }

    @Override // p261u.o0
    public void T(Rect rect) {
        super.T(rect);
        h0();
    }

    public void i0(Executor executor, c cVar) {
        p313y.p.a();
        if (cVar == null) {
            this.f54637q = null;
            F();
            return;
        }
        this.f54637q = cVar;
        this.f54638r = executor;
        if (f() != null) {
            l0((u) j(), e());
            G();
        }
        E();
    }

    public void j0(c cVar) {
        i0(f54636z, cVar);
    }

    @Override // p261u.o0
    public D<?> k(boolean z10, E e10) {
        b bVar = f54635y;
        k kVarA = e10.a(bVar.a().P(), 1);
        if (z10) {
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

    @Override // p261u.o0
    public Set<Integer> x() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // p261u.o0
    public D.a<?, ?, ?> z(k kVar) {
        return a.d(kVar);
    }
}
