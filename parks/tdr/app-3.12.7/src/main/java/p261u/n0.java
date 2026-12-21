package p261u;

import A.n;
import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.x;
import androidx.concurrent.futures.c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p300x.InterfaceC5677z;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Range<Integer> f54717p = x.f16918a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54718a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f54719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5151x f54720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f54721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC5677z f54722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f54723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.common.util.concurrent.f<Surface> f54724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Surface> f54725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f54726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f54727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f54728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DeferrableSurface f54729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f54730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i f54731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Executor f54732o;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f54733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f54734b;

        a(androidx.concurrent.futures.c.a aVar, com.google.common.util.concurrent.f fVar) {
            this.f54733a = aVar;
            this.f54734b = fVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (th instanceof f) {
                p146l0.h.i(this.f54734b.cancel(false));
            } else {
                p146l0.h.i(this.f54733a.c(null));
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            p146l0.h.i(this.f54733a.c(null));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class b extends DeferrableSurface {
        b(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return n0.this.f54724g;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class c implements A.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f54737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f54738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f54739c;

        c(com.google.common.util.concurrent.f fVar, androidx.concurrent.futures.c.a aVar, String str) {
            this.f54737a = fVar;
            this.f54738b = aVar;
            this.f54739c = str;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (!(th instanceof CancellationException)) {
                this.f54738b.c(null);
                return;
            }
            p146l0.h.i(this.f54738b.f(new f(this.f54739c + " cancelled.", th)));
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            n.t(this.f54737a, this.f54738b);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class d implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p146l0.a f54741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Surface f54742b;

        d(p146l0.a aVar, Surface surface) {
            this.f54741a = aVar;
            this.f54742b = surface;
        }

        @Override // A.c
        public void a(Throwable th) {
            p146l0.h.j(th instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.f54741a.accept(g.c(1, this.f54742b));
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f54741a.accept(g.c(0, this.f54742b));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    private static final class f extends RuntimeException {
        f(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class g {
        g() {
        }

        static g c(int i10, Surface surface) {
            return new C5135g(i10, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class h {
        h() {
        }

        public static h g(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new C5136h(rect, i10, i11, z10, matrix, z11);
        }

        public abstract Rect a();

        public abstract int b();

        public abstract Matrix c();

        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public interface i {
        void a(h hVar);
    }

    public n0(Size size, InterfaceC5677z interfaceC5677z, boolean z10, C5151x c5151x, Range<Integer> range, Runnable runnable) {
        this.f54719b = size;
        this.f54722e = interfaceC5677z;
        this.f54723f = z10;
        this.f54720c = c5151x;
        this.f54721d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: u.f0
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return n0.b(atomicReference, str, aVar);
            }
        });
        androidx.concurrent.futures.c.a<Void> aVar = (androidx.concurrent.futures.c.a) p146l0.h.g((androidx.concurrent.futures.c.a) atomicReference.get());
        this.f54728k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Void> fVarA2 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: u.g0
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar2) {
                return n0.h(atomicReference2, str, aVar2);
            }
        });
        this.f54726i = fVarA2;
        n.j(fVarA2, new a(aVar, fVarA), p326z.a.a());
        androidx.concurrent.futures.c.a aVar2 = (androidx.concurrent.futures.c.a) p146l0.h.g((androidx.concurrent.futures.c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Surface> fVarA3 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: u.h0
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar3) {
                return n0.c(atomicReference3, str, aVar3);
            }
        });
        this.f54724g = fVarA3;
        this.f54725h = (androidx.concurrent.futures.c.a) p146l0.h.g((androidx.concurrent.futures.c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f54729l = bVar;
        com.google.common.util.concurrent.f<Void> fVarK = bVar.k();
        n.j(fVarA3, new c(fVarK, aVar2, str), p326z.a.a());
        fVarK.i(new Runnable() { // from class: u.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54695a.f54724g.cancel(true);
            }
        }, p326z.a.a());
        this.f54727j = p(p326z.a.a(), runnable);
    }

    public static /* synthetic */ Object b(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    public static /* synthetic */ Object g(n0 n0Var, AtomicReference atomicReference, androidx.concurrent.futures.c.a aVar) {
        n0Var.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + n0Var.hashCode() + ")";
    }

    public static /* synthetic */ Object h(AtomicReference atomicReference, String str, androidx.concurrent.futures.c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    private androidx.concurrent.futures.c.a<Void> p(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        n.j(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: u.j0
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return n0.g(this.f54704a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (androidx.concurrent.futures.c.a) p146l0.h.g((androidx.concurrent.futures.c.a) atomicReference.get());
    }

    @SuppressLint({"PairedRegistration"})
    public void j(Executor executor, Runnable runnable) {
        this.f54728k.a(runnable, executor);
    }

    public void k() {
        synchronized (this.f54718a) {
            this.f54731n = null;
            this.f54732o = null;
        }
    }

    public InterfaceC5677z l() {
        return this.f54722e;
    }

    public DeferrableSurface m() {
        return this.f54729l;
    }

    public C5151x n() {
        return this.f54720c;
    }

    public Size o() {
        return this.f54719b;
    }

    public boolean q() {
        v();
        return this.f54727j.c(null);
    }

    public boolean r() {
        return this.f54723f;
    }

    public void s(final Surface surface, Executor executor, final p146l0.a<g> aVar) {
        if (this.f54725h.c(surface) || this.f54724g.isCancelled()) {
            n.j(this.f54726i, new d(aVar, surface), executor);
            return;
        }
        p146l0.h.i(this.f54724g.isDone());
        try {
            this.f54724g.get();
            executor.execute(new Runnable() { // from class: u.l0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.accept(n0.g.c(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: u.m0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.accept(n0.g.c(4, surface));
                }
            });
        }
    }

    public void t(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f54718a) {
            this.f54731n = iVar;
            this.f54732o = executor;
            hVar = this.f54730m;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: u.k0
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.a(hVar);
                }
            });
        }
    }

    public void u(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f54718a) {
            this.f54730m = hVar;
            iVar = this.f54731n;
            executor = this.f54732o;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: u.e0
            @Override // java.lang.Runnable
            public final void run() {
                iVar.a(hVar);
            }
        });
    }

    public boolean v() {
        return this.f54725h.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class e implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54744a;

        e(Runnable runnable) {
            this.f54744a = runnable;
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f54744a.run();
        }

        @Override // A.c
        public void a(Throwable th) {
        }
    }
}
