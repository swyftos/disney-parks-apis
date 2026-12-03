package p108w;

import G.C0363u;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.e;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.n;
import androidx.camera.core.o;
import androidx.camera.core.q;
import java.util.Objects;
import p062m0.h;
import p098u.L;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.C1448i;
import p112x.S;
import p112x.T;
import p117y.p;

/* JADX INFO: renamed from: w.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1424u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    q f20554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q f20555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private O.a f20556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f20557e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    P f20553a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private E f20558f = null;

    /* JADX INFO: renamed from: w.u$a */
    /* JADX INFO: compiled from: CaptureNode.java */
    class a extends AbstractC1447h {
        a() {
        }

        public static /* synthetic */ void f(a aVar) {
            P p5 = C1424u.this.f20553a;
            if (p5 != null) {
                p5.n();
            }
        }

        public static /* synthetic */ void g(a aVar, int i5) {
            P p5 = C1424u.this.f20553a;
            if (p5 != null) {
                p5.m(i5);
            }
        }

        @Override // p112x.AbstractC1447h
        public void d(int i5, final int i6) {
            p122z.a.d().execute(new Runnable() { // from class: w.s
                @Override // java.lang.Runnable
                public final void run() {
                    C1424u.a.g(this.f20550a, i6);
                }
            });
        }

        @Override // p112x.AbstractC1447h
        public void e(int i5) {
            p122z.a.d().execute(new Runnable() { // from class: w.t
                @Override // java.lang.Runnable
                public final void run() {
                    C1424u.a.f(this.f20552a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w.u$c */
    /* JADX INFO: compiled from: CaptureNode.java */
    static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeferrableSurface f20563b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractC1447h f20562a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private DeferrableSurface f20564c = null;

        /* JADX INFO: renamed from: w.u$c$a */
        /* JADX INFO: compiled from: CaptureNode.java */
        class a extends AbstractC1447h {
            a() {
            }
        }

        c() {
        }

        static c m(Size size, int i5, int i6, boolean z4, L l5, Size size2, int i7) {
            return new C1406b(size, i5, i6, z4, l5, size2, i7, new C0363u(), new C0363u());
        }

        AbstractC1447h a() {
            return this.f20562a;
        }

        abstract C0363u<Z.b> b();

        abstract L c();

        abstract int d();

        abstract int e();

        abstract int f();

        abstract Size g();

        DeferrableSurface h() {
            return this.f20564c;
        }

        abstract C0363u<P> i();

        abstract Size j();

        DeferrableSurface k() {
            DeferrableSurface deferrableSurface = this.f20563b;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        abstract boolean l();

        void n(AbstractC1447h abstractC1447h) {
            this.f20562a = abstractC1447h;
        }

        void o(Surface surface, Size size, int i5) {
            this.f20564c = new T(surface, size, i5);
        }

        void p(Surface surface) {
            h.j(this.f20563b == null, "The surface is already set.");
            this.f20563b = new T(surface, j(), d());
        }
    }

    C1424u() {
    }

    public static /* synthetic */ void a(C1424u c1424u, P p5) {
        c1424u.k(p5);
        c1424u.f20558f.k(p5);
    }

    public static /* synthetic */ void b(C1424u c1424u, S s5) {
        c1424u.getClass();
        try {
            n nVarC = s5.c();
            if (nVarC != null) {
                c1424u.l(nVarC);
            }
        } catch (IllegalStateException e5) {
            O.d("CaptureNode", "Failed to acquire latest image of postview", e5);
        }
    }

    public static /* synthetic */ void d(C1424u c1424u, S s5) {
        c1424u.getClass();
        try {
            n nVarC = s5.c();
            if (nVarC != null) {
                c1424u.j(nVarC);
                return;
            }
            P p5 = c1424u.f20553a;
            if (p5 != null) {
                c1424u.o(Z.b.c(p5.e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e5) {
            P p6 = c1424u.f20553a;
            if (p6 != null) {
                c1424u.o(Z.b.c(p6.e(), new ImageCaptureException(2, "Failed to acquire latest image", e5)));
            }
        }
    }

    public static /* synthetic */ void e(q qVar) {
        if (qVar != null) {
            qVar.m();
        }
    }

    private static S g(L l5, int i5, int i6, int i7) {
        return l5 != null ? l5.a(i5, i6, i7, 4, 0L) : o.a(i5, i6, i7, 4);
    }

    private void i(n nVar) {
        p.a();
        O.a aVar = this.f20556d;
        Objects.requireNonNull(aVar);
        aVar.a().accept(O.b.c(this.f20553a, nVar));
        P p5 = this.f20553a;
        this.f20553a = null;
        p5.q();
    }

    private void l(n nVar) {
        if (this.f20553a == null) {
            O.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            nVar.close();
        } else {
            O.a aVar = this.f20556d;
            Objects.requireNonNull(aVar);
            aVar.d().accept(O.b.c(this.f20553a, nVar));
        }
    }

    private void n(c cVar, final q qVar, final q qVar2) {
        cVar.k().d();
        cVar.k().k().b(new Runnable() { // from class: w.q
            @Override // java.lang.Runnable
            public final void run() {
                qVar.m();
            }
        }, p122z.a.d());
        if (cVar.h() != null) {
            cVar.h().d();
            cVar.h().k().b(new Runnable() { // from class: w.r
                @Override // java.lang.Runnable
                public final void run() {
                    C1424u.e(qVar2);
                }
            }, p122z.a.d());
        }
    }

    public int h() {
        p.a();
        h.j(this.f20554b != null, "The ImageReader is not initialized.");
        return this.f20554b.l();
    }

    void j(n nVar) {
        p.a();
        if (this.f20553a == null) {
            O.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + nVar);
            nVar.close();
            return;
        }
        if (((Integer) nVar.J0().b().d(this.f20553a.i())) != null) {
            i(nVar);
        } else {
            O.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            nVar.close();
        }
    }

    void k(P p5) {
        p.a();
        h.j(p5.h().size() == 1, "only one capture stage is supported.");
        h.j(h() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f20553a = p5;
        A.n.j(p5.a(), new b(p5), p122z.a.a());
    }

    public void m() {
        p.a();
        c cVar = this.f20557e;
        Objects.requireNonNull(cVar);
        q qVar = this.f20554b;
        Objects.requireNonNull(qVar);
        n(cVar, qVar, this.f20555c);
    }

    void o(Z.b bVar) {
        p.a();
        P p5 = this.f20553a;
        if (p5 == null || p5.e() != bVar.b()) {
            return;
        }
        this.f20553a.l(bVar.a());
    }

    public void p(e.a aVar) {
        p.a();
        h.j(this.f20554b != null, "The ImageReader is not initialized.");
        this.f20554b.n(aVar);
    }

    public O.a q(c cVar) {
        p062m0.a<P> aVar;
        S s5;
        h.j(this.f20557e == null && this.f20554b == null, "CaptureNode does not support recreation yet.");
        this.f20557e = cVar;
        Size sizeJ = cVar.j();
        int iD = cVar.d();
        boolean zL = cVar.l();
        AbstractC1447h aVar2 = new a();
        if (zL || cVar.c() != null) {
            E e5 = new E(g(cVar.c(), sizeJ.getWidth(), sizeJ.getHeight(), iD));
            this.f20558f = e5;
            aVar = new p062m0.a() { // from class: w.m
                @Override // p062m0.a
                public final void accept(Object obj) {
                    C1424u.a(this.f20544a, (P) obj);
                }
            };
            s5 = e5;
        } else {
            androidx.camera.core.p pVar = new androidx.camera.core.p(sizeJ.getWidth(), sizeJ.getHeight(), iD, 4);
            aVar2 = C1448i.b(aVar2, pVar.p());
            aVar = new p062m0.a() { // from class: w.l
                @Override // p062m0.a
                public final void accept(Object obj) {
                    this.f20543a.k((P) obj);
                }
            };
            s5 = pVar;
        }
        cVar.n(aVar2);
        Surface surfaceA = s5.a();
        Objects.requireNonNull(surfaceA);
        cVar.p(surfaceA);
        this.f20554b = new q(s5);
        s5.f(new S.a() { // from class: w.n
            @Override // x.S.a
            public final void a(S s6) {
                C1424u.d(this.f20545a, s6);
            }
        }, p122z.a.d());
        if (cVar.g() != null) {
            S sG = g(cVar.c(), cVar.g().getWidth(), cVar.g().getHeight(), cVar.f());
            sG.f(new S.a() { // from class: w.o
                @Override // x.S.a
                public final void a(S s6) {
                    C1424u.b(this.f20546a, s6);
                }
            }, p122z.a.d());
            this.f20555c = new q(sG);
            cVar.o(sG.a(), cVar.g(), cVar.f());
        }
        cVar.i().a(aVar);
        cVar.b().a(new p062m0.a() { // from class: w.p
            @Override // p062m0.a
            public final void accept(Object obj) {
                this.f20547a.o((Z.b) obj);
            }
        });
        O.a aVarE = O.a.e(cVar.d(), cVar.e());
        this.f20556d = aVarE;
        return aVarE;
    }

    /* JADX INFO: renamed from: w.u$b */
    /* JADX INFO: compiled from: CaptureNode.java */
    class b implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ P f20560a;

        b(P p5) {
            this.f20560a = p5;
        }

        @Override // A.c
        public void a(Throwable th) {
            p.a();
            if (this.f20560a == C1424u.this.f20553a) {
                O.l("CaptureNode", "request aborted, id=" + C1424u.this.f20553a.e());
                if (C1424u.this.f20558f != null) {
                    C1424u.this.f20558f.l();
                }
                C1424u.this.f20553a = null;
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
        }
    }
}
