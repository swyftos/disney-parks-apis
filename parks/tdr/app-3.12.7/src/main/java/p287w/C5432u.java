package p287w;

import G.C0817u;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.util.Objects;
import p146l0.h;
import p261u.L;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.C5661i;
import p300x.S;
import p300x.T;
import p313y.p;

/* JADX INFO: renamed from: w.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C5432u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    q f57869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q f57870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private O.a f57871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f57872e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    P f57868a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private E f57873f = null;

    /* JADX INFO: renamed from: w.u$a */
    /* JADX INFO: compiled from: CaptureNode.java */
    class a extends AbstractC5660h {
        a() {
        }

        public static /* synthetic */ void f(a aVar) {
            P p10 = C5432u.this.f57868a;
            if (p10 != null) {
                p10.n();
            }
        }

        public static /* synthetic */ void g(a aVar, int i10) {
            P p10 = C5432u.this.f57868a;
            if (p10 != null) {
                p10.m(i10);
            }
        }

        @Override // p300x.AbstractC5660h
        public void d(int i10, final int i11) {
            p326z.a.d().execute(new Runnable() { // from class: w.s
                @Override // java.lang.Runnable
                public final void run() {
                    C5432u.a.g(this.f57865a, i11);
                }
            });
        }

        @Override // p300x.AbstractC5660h
        public void e(int i10) {
            p326z.a.d().execute(new Runnable() { // from class: w.t
                @Override // java.lang.Runnable
                public final void run() {
                    C5432u.a.f(this.f57867a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w.u$c */
    /* JADX INFO: compiled from: CaptureNode.java */
    static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeferrableSurface f57878b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC5660h f57877a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DeferrableSurface f57879c = null;

        /* JADX INFO: renamed from: w.u$c$a */
        /* JADX INFO: compiled from: CaptureNode.java */
        class a extends AbstractC5660h {
            a() {
            }
        }

        c() {
        }

        static c m(Size size, int i10, int i11, boolean z10, L l10, Size size2, int i12) {
            return new C5414b(size, i10, i11, z10, l10, size2, i12, new C0817u(), new C0817u());
        }

        AbstractC5660h a() {
            return this.f57877a;
        }

        abstract C0817u<Z.b> b();

        abstract L c();

        abstract int d();

        abstract int e();

        abstract int f();

        abstract Size g();

        DeferrableSurface h() {
            return this.f57879c;
        }

        abstract C0817u<P> i();

        abstract Size j();

        DeferrableSurface k() {
            DeferrableSurface deferrableSurface = this.f57878b;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        abstract boolean l();

        void n(AbstractC5660h abstractC5660h) {
            this.f57877a = abstractC5660h;
        }

        void o(Surface surface, Size size, int i10) {
            this.f57879c = new T(surface, size, i10);
        }

        void p(Surface surface) {
            h.j(this.f57878b == null, "The surface is already set.");
            this.f57878b = new T(surface, j(), d());
        }
    }

    C5432u() {
    }

    public static /* synthetic */ void a(C5432u c5432u, P p10) {
        c5432u.k(p10);
        c5432u.f57873f.k(p10);
    }

    public static /* synthetic */ void b(C5432u c5432u, S s10) {
        c5432u.getClass();
        try {
            n nVarC = s10.c();
            if (nVarC != null) {
                c5432u.l(nVarC);
            }
        } catch (IllegalStateException e10) {
            O.d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    public static /* synthetic */ void d(C5432u c5432u, S s10) {
        c5432u.getClass();
        try {
            n nVarC = s10.c();
            if (nVarC != null) {
                c5432u.j(nVarC);
                return;
            }
            P p10 = c5432u.f57868a;
            if (p10 != null) {
                c5432u.o(Z.b.c(p10.e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            P p11 = c5432u.f57868a;
            if (p11 != null) {
                c5432u.o(Z.b.c(p11.e(), new ImageCaptureException(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    public static /* synthetic */ void e(q qVar) {
        if (qVar != null) {
            qVar.m();
        }
    }

    private static S g(L l10, int i10, int i11, int i12) {
        return l10 != null ? l10.a(i10, i11, i12, 4, 0L) : o.a(i10, i11, i12, 4);
    }

    private void i(n nVar) {
        p.a();
        O.a aVar = this.f57871d;
        Objects.requireNonNull(aVar);
        aVar.a().accept(O.b.c(this.f57868a, nVar));
        P p10 = this.f57868a;
        this.f57868a = null;
        p10.q();
    }

    private void l(n nVar) {
        if (this.f57868a == null) {
            O.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            nVar.close();
        } else {
            O.a aVar = this.f57871d;
            Objects.requireNonNull(aVar);
            aVar.d().accept(O.b.c(this.f57868a, nVar));
        }
    }

    private void n(c cVar, final q qVar, final q qVar2) {
        cVar.k().d();
        cVar.k().k().i(new Runnable() { // from class: w.q
            @Override // java.lang.Runnable
            public final void run() {
                qVar.m();
            }
        }, p326z.a.d());
        if (cVar.h() != null) {
            cVar.h().d();
            cVar.h().k().i(new Runnable() { // from class: w.r
                @Override // java.lang.Runnable
                public final void run() {
                    C5432u.e(qVar2);
                }
            }, p326z.a.d());
        }
    }

    public int h() {
        p.a();
        h.j(this.f57869b != null, "The ImageReader is not initialized.");
        return this.f57869b.l();
    }

    void j(n nVar) {
        p.a();
        if (this.f57868a == null) {
            O.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + nVar);
            nVar.close();
            return;
        }
        if (((Integer) nVar.K0().b().d(this.f57868a.i())) != null) {
            i(nVar);
        } else {
            O.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            nVar.close();
        }
    }

    void k(P p10) {
        p.a();
        h.j(p10.h().size() == 1, "only one capture stage is supported.");
        h.j(h() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f57868a = p10;
        A.n.j(p10.a(), new b(p10), p326z.a.a());
    }

    public void m() {
        p.a();
        c cVar = this.f57872e;
        Objects.requireNonNull(cVar);
        q qVar = this.f57869b;
        Objects.requireNonNull(qVar);
        n(cVar, qVar, this.f57870c);
    }

    void o(Z.b bVar) {
        p.a();
        P p10 = this.f57868a;
        if (p10 == null || p10.e() != bVar.b()) {
            return;
        }
        this.f57868a.l(bVar.a());
    }

    public void p(e.a aVar) {
        p.a();
        h.j(this.f57869b != null, "The ImageReader is not initialized.");
        this.f57869b.n(aVar);
    }

    public O.a q(c cVar) {
        p146l0.a<P> aVar;
        S s10;
        h.j(this.f57872e == null && this.f57869b == null, "CaptureNode does not support recreation yet.");
        this.f57872e = cVar;
        Size sizeJ = cVar.j();
        int iD = cVar.d();
        boolean zL = cVar.l();
        AbstractC5660h aVar2 = new a();
        if (zL || cVar.c() != null) {
            E e10 = new E(g(cVar.c(), sizeJ.getWidth(), sizeJ.getHeight(), iD));
            this.f57873f = e10;
            aVar = new p146l0.a() { // from class: w.m
                @Override // p146l0.a
                public final void accept(Object obj) {
                    C5432u.a(this.f57859a, (P) obj);
                }
            };
            s10 = e10;
        } else {
            androidx.camera.core.p pVar = new androidx.camera.core.p(sizeJ.getWidth(), sizeJ.getHeight(), iD, 4);
            aVar2 = C5661i.b(aVar2, pVar.p());
            aVar = new p146l0.a() { // from class: w.l
                @Override // p146l0.a
                public final void accept(Object obj) {
                    this.f57858a.k((P) obj);
                }
            };
            s10 = pVar;
        }
        cVar.n(aVar2);
        Surface surfaceA = s10.a();
        Objects.requireNonNull(surfaceA);
        cVar.p(surfaceA);
        this.f57869b = new q(s10);
        s10.f(new S.a() { // from class: w.n
            @Override // x.S.a
            public final void a(S s11) {
                C5432u.d(this.f57860a, s11);
            }
        }, p326z.a.d());
        if (cVar.g() != null) {
            S sG = g(cVar.c(), cVar.g().getWidth(), cVar.g().getHeight(), cVar.f());
            sG.f(new S.a() { // from class: w.o
                @Override // x.S.a
                public final void a(S s11) {
                    C5432u.b(this.f57861a, s11);
                }
            }, p326z.a.d());
            this.f57870c = new q(sG);
            cVar.o(sG.a(), cVar.g(), cVar.f());
        }
        cVar.i().a(aVar);
        cVar.b().a(new p146l0.a() { // from class: w.p
            @Override // p146l0.a
            public final void accept(Object obj) {
                this.f57862a.o((Z.b) obj);
            }
        });
        O.a aVarE = O.a.e(cVar.d(), cVar.e());
        this.f57871d = aVarE;
        return aVarE;
    }

    /* JADX INFO: renamed from: w.u$b */
    /* JADX INFO: compiled from: CaptureNode.java */
    class b implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ P f57875a;

        b(P p10) {
            this.f57875a = p10;
        }

        @Override // A.c
        public void a(Throwable th) {
            p.a();
            if (this.f57875a == C5432u.this.f57868a) {
                O.l("CaptureNode", "request aborted, id=" + C5432u.this.f57868a.e());
                if (C5432u.this.f57873f != null) {
                    C5432u.this.f57873f.l();
                }
                C5432u.this.f57868a = null;
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }
}
