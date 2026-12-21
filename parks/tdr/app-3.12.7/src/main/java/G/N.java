package G;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p261u.c0;
import p261u.n0;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f2098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.core.impl.x f2103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2105i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n0 f2107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f2108l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2106j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Runnable> f2109m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2110n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<p146l0.a<n0.h>> f2111o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    static class a extends DeferrableSurface {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final com.google.common.util.concurrent.f<Surface> f2112o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        androidx.concurrent.futures.c.a<Surface> f2113p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private DeferrableSurface f2114q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Q f2115r;

        a(Size size, int i10) {
            super(size, i10);
            this.f2112o = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: G.L
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return N.a.r(this.f2095a, aVar);
                }
            });
        }

        public static /* synthetic */ void q(a aVar) {
            Q q10 = aVar.f2115r;
            if (q10 != null) {
                q10.D();
            }
            if (aVar.f2114q == null) {
                aVar.f2113p.d();
            }
        }

        public static /* synthetic */ Object r(a aVar, androidx.concurrent.futures.c.a aVar2) {
            aVar.f2113p = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void d() {
            super.d();
            p313y.p.d(new Runnable() { // from class: G.K
                @Override // java.lang.Runnable
                public final void run() {
                    N.a.q(this.f2094a);
                }
            });
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return this.f2112o;
        }

        boolean s() {
            p313y.p.a();
            return this.f2114q == null && !m();
        }

        public void t(Q q10) {
            p146l0.h.j(this.f2115r == null, "Consumer can only be linked once.");
            this.f2115r = q10;
        }

        public boolean u(final DeferrableSurface deferrableSurface, Runnable runnable) throws DeferrableSurface.SurfaceClosedException {
            p313y.p.a();
            p146l0.h.g(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f2114q;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            p146l0.h.j(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            p146l0.h.b(h().equals(deferrableSurface.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), deferrableSurface.h()));
            p146l0.h.b(i() == deferrableSurface.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(deferrableSurface.i())));
            p146l0.h.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f2114q = deferrableSurface;
            A.n.t(deferrableSurface.j(), this.f2113p);
            deferrableSurface.l();
            k().i(new Runnable() { // from class: G.M
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.e();
                }
            }, p326z.a.a());
            deferrableSurface.f().i(runnable, p326z.a.d());
            return true;
        }
    }

    public N(int i10, int i11, androidx.camera.core.impl.x xVar, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f2102f = i10;
        this.f2097a = i11;
        this.f2103g = xVar;
        this.f2098b = matrix;
        this.f2099c = z10;
        this.f2100d = rect;
        this.f2105i = i12;
        this.f2104h = i13;
        this.f2101e = z11;
        this.f2108l = new a(xVar.e(), i11);
    }

    public static /* synthetic */ void a(final N n10) {
        n10.getClass();
        p326z.a.d().execute(new Runnable() { // from class: G.I
            @Override // java.lang.Runnable
            public final void run() {
                N.b(this.f2092a);
            }
        });
    }

    public static /* synthetic */ void b(N n10) {
        if (n10.f2110n) {
            return;
        }
        n10.v();
    }

    public static /* synthetic */ void c(N n10, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (n10.f2105i != i10) {
            n10.f2105i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (n10.f2104h != i11) {
            n10.f2104h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            n10.x();
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f d(N n10, final a aVar, int i10, c0.a aVar2, c0.a aVar3, Surface surface) {
        n10.getClass();
        p146l0.h.g(surface);
        try {
            aVar.l();
            Q q10 = new Q(surface, n10.t(), i10, n10.f2103g.e(), aVar2, aVar3, n10.f2098b);
            q10.k().i(new Runnable() { // from class: G.J
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.e();
                }
            }, p326z.a.a());
            aVar.t(q10);
            return A.n.p(q10);
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return A.n.n(e10);
        }
    }

    private void g() {
        p146l0.h.j(!this.f2106j, "Consumer can only be linked once.");
        this.f2106j = true;
    }

    private void h() {
        p146l0.h.j(!this.f2110n, "Edge is already closed.");
    }

    private void x() {
        p313y.p.a();
        n0.h hVarG = n0.h.g(this.f2100d, this.f2105i, this.f2104h, u(), this.f2098b, this.f2101e);
        n0 n0Var = this.f2107k;
        if (n0Var != null) {
            n0Var.u(hVarG);
        }
        Iterator<p146l0.a<n0.h>> it = this.f2111o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarG);
        }
    }

    public void e(Runnable runnable) {
        p313y.p.a();
        h();
        this.f2109m.add(runnable);
    }

    public void f(p146l0.a<n0.h> aVar) {
        p146l0.h.g(aVar);
        this.f2111o.add(aVar);
    }

    public final void i() {
        p313y.p.a();
        this.f2108l.d();
        this.f2110n = true;
    }

    public com.google.common.util.concurrent.f<c0> j(final int i10, final c0.a aVar, final c0.a aVar2) {
        p313y.p.a();
        h();
        g();
        final a aVar3 = this.f2108l;
        return A.n.y(aVar3.j(), new A.a() { // from class: G.H
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return N.d(this.f2087a, aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, p326z.a.d());
    }

    public n0 k(InterfaceC5677z interfaceC5677z) {
        return l(interfaceC5677z, true);
    }

    public n0 l(InterfaceC5677z interfaceC5677z, boolean z10) {
        p313y.p.a();
        h();
        n0 n0Var = new n0(this.f2103g.e(), interfaceC5677z, z10, this.f2103g.b(), this.f2103g.c(), new Runnable() { // from class: G.D
            @Override // java.lang.Runnable
            public final void run() {
                N.a(this.f2081a);
            }
        });
        try {
            final DeferrableSurface deferrableSurfaceM = n0Var.m();
            a aVar = this.f2108l;
            Objects.requireNonNull(aVar);
            if (aVar.u(deferrableSurfaceM, new E(aVar))) {
                com.google.common.util.concurrent.f<Void> fVarK = aVar.k();
                Objects.requireNonNull(deferrableSurfaceM);
                fVarK.i(new Runnable() { // from class: G.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurfaceM.d();
                    }
                }, p326z.a.a());
            }
            this.f2107k = n0Var;
            x();
            return n0Var;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            n0Var.v();
            throw e11;
        }
    }

    public final void m() {
        p313y.p.a();
        h();
        this.f2108l.d();
    }

    public Rect n() {
        return this.f2100d;
    }

    public DeferrableSurface o() {
        p313y.p.a();
        h();
        g();
        return this.f2108l;
    }

    public int p() {
        return this.f2097a;
    }

    public int q() {
        return this.f2105i;
    }

    public Matrix r() {
        return this.f2098b;
    }

    public androidx.camera.core.impl.x s() {
        return this.f2103g;
    }

    public int t() {
        return this.f2102f;
    }

    public boolean u() {
        return this.f2099c;
    }

    public void v() {
        p313y.p.a();
        h();
        if (this.f2108l.s()) {
            return;
        }
        this.f2106j = false;
        this.f2108l.d();
        this.f2108l = new a(this.f2103g.e(), this.f2097a);
        Iterator<Runnable> it = this.f2109m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public boolean w() {
        return this.f2101e;
    }

    public void y(DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        p313y.p.a();
        h();
        a aVar = this.f2108l;
        Objects.requireNonNull(aVar);
        aVar.u(deferrableSurface, new E(aVar));
    }

    public void z(final int i10, final int i11) {
        p313y.p.d(new Runnable() { // from class: G.G
            @Override // java.lang.Runnable
            public final void run() {
                N.c(this.f2084a, i10, i11);
            }
        });
    }
}
