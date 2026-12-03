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
import p098u.c0;
import p098u.n0;
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.core.impl.x f962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f964i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n0 f966k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f967l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f965j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<Runnable> f968m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f969n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<p062m0.a<n0.h>> f970o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    static class a extends DeferrableSurface {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final com.google.common.util.concurrent.f<Surface> f971o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        androidx.concurrent.futures.c.a<Surface> f972p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private DeferrableSurface f973q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Q f974r;

        a(Size size, int i5) {
            super(size, i5);
            this.f971o = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: G.L
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return N.a.r(this.f954a, aVar);
                }
            });
        }

        public static /* synthetic */ void q(a aVar) {
            Q q5 = aVar.f974r;
            if (q5 != null) {
                q5.E();
            }
            if (aVar.f973q == null) {
                aVar.f972p.d();
            }
        }

        public static /* synthetic */ Object r(a aVar, androidx.concurrent.futures.c.a aVar2) {
            aVar.f972p = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void d() {
            super.d();
            p117y.p.d(new Runnable() { // from class: G.K
                @Override // java.lang.Runnable
                public final void run() {
                    N.a.q(this.f953a);
                }
            });
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return this.f971o;
        }

        boolean s() {
            p117y.p.a();
            return this.f973q == null && !m();
        }

        public void t(Q q5) {
            p062m0.h.j(this.f974r == null, "Consumer can only be linked once.");
            this.f974r = q5;
        }

        public boolean u(final DeferrableSurface deferrableSurface, Runnable runnable) throws DeferrableSurface.SurfaceClosedException {
            p117y.p.a();
            p062m0.h.g(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f973q;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            p062m0.h.j(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            p062m0.h.b(h().equals(deferrableSurface.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), deferrableSurface.h()));
            p062m0.h.b(i() == deferrableSurface.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(deferrableSurface.i())));
            p062m0.h.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f973q = deferrableSurface;
            A.n.t(deferrableSurface.j(), this.f972p);
            deferrableSurface.l();
            k().b(new Runnable() { // from class: G.M
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.e();
                }
            }, p122z.a.a());
            deferrableSurface.f().b(runnable, p122z.a.d());
            return true;
        }
    }

    public N(int i5, int i6, androidx.camera.core.impl.x xVar, Matrix matrix, boolean z4, Rect rect, int i7, int i8, boolean z5) {
        this.f961f = i5;
        this.f956a = i6;
        this.f962g = xVar;
        this.f957b = matrix;
        this.f958c = z4;
        this.f959d = rect;
        this.f964i = i7;
        this.f963h = i8;
        this.f960e = z5;
        this.f967l = new a(xVar.e(), i6);
    }

    public static /* synthetic */ void a(final N n5) {
        n5.getClass();
        p122z.a.d().execute(new Runnable() { // from class: G.I
            @Override // java.lang.Runnable
            public final void run() {
                N.b(this.f951a);
            }
        });
    }

    public static /* synthetic */ void b(N n5) {
        if (n5.f969n) {
            return;
        }
        n5.v();
    }

    public static /* synthetic */ void c(N n5, int i5, int i6) {
        boolean z4;
        boolean z5 = true;
        if (n5.f964i != i5) {
            n5.f964i = i5;
            z4 = true;
        } else {
            z4 = false;
        }
        if (n5.f963h != i6) {
            n5.f963h = i6;
        } else {
            z5 = z4;
        }
        if (z5) {
            n5.x();
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f d(N n5, final a aVar, int i5, c0.a aVar2, c0.a aVar3, Surface surface) {
        n5.getClass();
        p062m0.h.g(surface);
        try {
            aVar.l();
            Q q5 = new Q(surface, n5.t(), i5, n5.f962g.e(), aVar2, aVar3, n5.f957b);
            q5.k().b(new Runnable() { // from class: G.J
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.e();
                }
            }, p122z.a.a());
            aVar.t(q5);
            return A.n.p(q5);
        } catch (DeferrableSurface.SurfaceClosedException e5) {
            return A.n.n(e5);
        }
    }

    private void g() {
        p062m0.h.j(!this.f965j, "Consumer can only be linked once.");
        this.f965j = true;
    }

    private void h() {
        p062m0.h.j(!this.f969n, "Edge is already closed.");
    }

    private void x() {
        p117y.p.a();
        n0.h hVarG = n0.h.g(this.f959d, this.f964i, this.f963h, u(), this.f957b, this.f960e);
        n0 n0Var = this.f966k;
        if (n0Var != null) {
            n0Var.u(hVarG);
        }
        Iterator<p062m0.a<n0.h>> it = this.f970o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarG);
        }
    }

    public void e(Runnable runnable) {
        p117y.p.a();
        h();
        this.f968m.add(runnable);
    }

    public void f(p062m0.a<n0.h> aVar) {
        p062m0.h.g(aVar);
        this.f970o.add(aVar);
    }

    public final void i() {
        p117y.p.a();
        this.f967l.d();
        this.f969n = true;
    }

    public com.google.common.util.concurrent.f<c0> j(final int i5, final c0.a aVar, final c0.a aVar2) {
        p117y.p.a();
        h();
        g();
        final a aVar3 = this.f967l;
        return A.n.y(aVar3.j(), new A.a() { // from class: G.H
            @Override // A.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                return N.d(this.f946a, aVar3, i5, aVar, aVar2, (Surface) obj);
            }
        }, p122z.a.d());
    }

    public n0 k(InterfaceC1464z interfaceC1464z) {
        return l(interfaceC1464z, true);
    }

    public n0 l(InterfaceC1464z interfaceC1464z, boolean z4) {
        p117y.p.a();
        h();
        n0 n0Var = new n0(this.f962g.e(), interfaceC1464z, z4, this.f962g.b(), this.f962g.c(), new Runnable() { // from class: G.D
            @Override // java.lang.Runnable
            public final void run() {
                N.a(this.f940a);
            }
        });
        try {
            final DeferrableSurface deferrableSurfaceM = n0Var.m();
            a aVar = this.f967l;
            Objects.requireNonNull(aVar);
            if (aVar.u(deferrableSurfaceM, new E(aVar))) {
                com.google.common.util.concurrent.f<Void> fVarK = aVar.k();
                Objects.requireNonNull(deferrableSurfaceM);
                fVarK.b(new Runnable() { // from class: G.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurfaceM.d();
                    }
                }, p122z.a.a());
            }
            this.f966k = n0Var;
            x();
            return n0Var;
        } catch (DeferrableSurface.SurfaceClosedException e5) {
            throw new AssertionError("Surface is somehow already closed", e5);
        } catch (RuntimeException e6) {
            n0Var.v();
            throw e6;
        }
    }

    public final void m() {
        p117y.p.a();
        h();
        this.f967l.d();
    }

    public Rect n() {
        return this.f959d;
    }

    public DeferrableSurface o() {
        p117y.p.a();
        h();
        g();
        return this.f967l;
    }

    public int p() {
        return this.f956a;
    }

    public int q() {
        return this.f964i;
    }

    public Matrix r() {
        return this.f957b;
    }

    public androidx.camera.core.impl.x s() {
        return this.f962g;
    }

    public int t() {
        return this.f961f;
    }

    public boolean u() {
        return this.f958c;
    }

    public void v() {
        p117y.p.a();
        h();
        if (this.f967l.s()) {
            return;
        }
        this.f965j = false;
        this.f967l.d();
        this.f967l = new a(this.f962g.e(), this.f956a);
        Iterator<Runnable> it = this.f968m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    public boolean w() {
        return this.f960e;
    }

    public void y(DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        p117y.p.a();
        h();
        a aVar = this.f967l;
        Objects.requireNonNull(aVar);
        aVar.u(deferrableSurface, new E(aVar));
    }

    public void z(final int i5, final int i6) {
        p117y.p.d(new Runnable() { // from class: G.G
            @Override // java.lang.Runnable
            public final void run() {
                N.c(this.f943a, i5, i6);
            }
        });
    }
}
