package p098u;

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
import p112x.InterfaceC1464z;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Range<Integer> f20036p = x.f7566a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20037a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f20038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1402x f20039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f20040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC1464z f20041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.common.util.concurrent.f<Surface> f20043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Surface> f20044h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.common.util.concurrent.f<Void> f20045i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f20046j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.concurrent.futures.c.a<Void> f20047k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DeferrableSurface f20048l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h f20049m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private i f20050n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Executor f20051o;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class a implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f20052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f20053b;

        a(androidx.concurrent.futures.c.a aVar, com.google.common.util.concurrent.f fVar) {
            this.f20052a = aVar;
            this.f20053b = fVar;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (th instanceof f) {
                p062m0.h.i(this.f20053b.cancel(false));
            } else {
                p062m0.h.i(this.f20052a.c(null));
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            p062m0.h.i(this.f20052a.c(null));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class b extends DeferrableSurface {
        b(Size size, int i5) {
            super(size, i5);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> o() {
            return n0.this.f20043g;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class c implements A.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f20056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f20057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f20058c;

        c(com.google.common.util.concurrent.f fVar, androidx.concurrent.futures.c.a aVar, String str) {
            this.f20056a = fVar;
            this.f20057b = aVar;
            this.f20058c = str;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (!(th instanceof CancellationException)) {
                this.f20057b.c(null);
                return;
            }
            p062m0.h.i(this.f20057b.f(new f(this.f20058c + " cancelled.", th)));
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            n.t(this.f20056a, this.f20057b);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class d implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p062m0.a f20060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Surface f20061b;

        d(p062m0.a aVar, Surface surface) {
            this.f20060a = aVar;
            this.f20061b = surface;
        }

        @Override // A.c
        public void a(Throwable th) {
            p062m0.h.j(th instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.f20060a.accept(g.c(1, this.f20061b));
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            this.f20060a.accept(g.c(0, this.f20061b));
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

        static g c(int i5, Surface surface) {
            return new C1386g(i5, surface);
        }

        public abstract int a();

        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public static abstract class h {
        h() {
        }

        public static h g(Rect rect, int i5, int i6, boolean z4, Matrix matrix, boolean z5) {
            return new C1387h(rect, i5, i6, z4, matrix, z5);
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

    public n0(Size size, InterfaceC1464z interfaceC1464z, boolean z4, C1402x c1402x, Range<Integer> range, Runnable runnable) {
        this.f20038b = size;
        this.f20041e = interfaceC1464z;
        this.f20042f = z4;
        this.f20039c = c1402x;
        this.f20040d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        com.google.common.util.concurrent.f fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: u.f0
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return n0.b(atomicReference, str, aVar);
            }
        });
        androidx.concurrent.futures.c.a<Void> aVar = (androidx.concurrent.futures.c.a) p062m0.h.g((androidx.concurrent.futures.c.a) atomicReference.get());
        this.f20047k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Void> fVarA2 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: u.g0
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar2) {
                return n0.h(atomicReference2, str, aVar2);
            }
        });
        this.f20045i = fVarA2;
        n.j(fVarA2, new a(aVar, fVarA), p122z.a.a());
        androidx.concurrent.futures.c.a aVar2 = (androidx.concurrent.futures.c.a) p062m0.h.g((androidx.concurrent.futures.c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.common.util.concurrent.f<Surface> fVarA3 = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: u.h0
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar3) {
                return n0.c(atomicReference3, str, aVar3);
            }
        });
        this.f20043g = fVarA3;
        this.f20044h = (androidx.concurrent.futures.c.a) p062m0.h.g((androidx.concurrent.futures.c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f20048l = bVar;
        com.google.common.util.concurrent.f<Void> fVarK = bVar.k();
        n.j(fVarA3, new c(fVarK, aVar2, str), p122z.a.a());
        fVarK.b(new Runnable() { // from class: u.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f20014a.f20043g.cancel(true);
            }
        }, p122z.a.a());
        this.f20046j = p(p122z.a.a(), runnable);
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
        n.j(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: u.j0
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return n0.g(this.f20023a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (androidx.concurrent.futures.c.a) p062m0.h.g((androidx.concurrent.futures.c.a) atomicReference.get());
    }

    @SuppressLint({"PairedRegistration"})
    public void j(Executor executor, Runnable runnable) {
        this.f20047k.a(runnable, executor);
    }

    public void k() {
        synchronized (this.f20037a) {
            this.f20050n = null;
            this.f20051o = null;
        }
    }

    public InterfaceC1464z l() {
        return this.f20041e;
    }

    public DeferrableSurface m() {
        return this.f20048l;
    }

    public C1402x n() {
        return this.f20039c;
    }

    public Size o() {
        return this.f20038b;
    }

    public boolean q() {
        v();
        return this.f20046j.c(null);
    }

    public boolean r() {
        return this.f20042f;
    }

    public void s(final Surface surface, Executor executor, final p062m0.a<g> aVar) {
        if (this.f20044h.c(surface) || this.f20043g.isCancelled()) {
            n.j(this.f20045i, new d(aVar, surface), executor);
            return;
        }
        p062m0.h.i(this.f20043g.isDone());
        try {
            this.f20043g.get();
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
        synchronized (this.f20037a) {
            this.f20050n = iVar;
            this.f20051o = executor;
            hVar = this.f20049m;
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
        synchronized (this.f20037a) {
            this.f20049m = hVar;
            iVar = this.f20050n;
            executor = this.f20051o;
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
        return this.f20044h.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class e implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f20063a;

        e(Runnable runnable) {
            this.f20063a = runnable;
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            this.f20063a.run();
        }

        @Override // A.c
        public void a(Throwable th) {
        }
    }
}
