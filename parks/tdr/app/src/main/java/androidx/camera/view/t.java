package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p098u.O;
import p098u.n0;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class t extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextureView f7800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SurfaceTexture f7801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.common.util.concurrent.f<n0.g> f7802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    n0 f7803h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f7804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    SurfaceTexture f7805j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AtomicReference<androidx.concurrent.futures.c.a<Void>> f7806k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    i.a f7807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Executor f7808m;

    /* JADX INFO: compiled from: TextureViewImplementation.java */
    class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextureViewImplementation.java */
        class C0080a implements A.c<n0.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f7810a;

            C0080a(SurfaceTexture surfaceTexture) {
                this.f7810a = surfaceTexture;
            }

            @Override // A.c
            public void a(Throwable th) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
            }

            @Override // A.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(n0.g gVar) {
                p062m0.h.j(gVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                O.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f7810a.release();
                t tVar = t.this;
                if (tVar.f7805j != null) {
                    tVar.f7805j = null;
                }
            }
        }

        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i5, int i6) {
            O.a("TextureViewImpl", "SurfaceTexture available. Size: " + i5 + "x" + i6);
            t tVar = t.this;
            tVar.f7801f = surfaceTexture;
            if (tVar.f7802g == null) {
                tVar.q();
                return;
            }
            p062m0.h.g(tVar.f7803h);
            O.a("TextureViewImpl", "Surface invalidated " + t.this.f7803h);
            t.this.f7803h.m().d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            t tVar = t.this;
            tVar.f7801f = null;
            com.google.common.util.concurrent.f<n0.g> fVar = tVar.f7802g;
            if (fVar == null) {
                O.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            A.n.j(fVar, new C0080a(surfaceTexture), androidx.core.content.a.f(t.this.f7800e.getContext()));
            t.this.f7805j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i5, int i6) {
            O.a("TextureViewImpl", "SurfaceTexture size changed: " + i5 + "x" + i6);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            androidx.concurrent.futures.c.a<Void> andSet = t.this.f7806k.getAndSet(null);
            if (andSet != null) {
                andSet.c(null);
            }
            t.this.getClass();
            Executor executor = t.this.f7808m;
        }
    }

    t(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f7804i = false;
        this.f7806k = new AtomicReference<>();
    }

    public static /* synthetic */ Object j(t tVar, Surface surface, final androidx.concurrent.futures.c.a aVar) {
        tVar.getClass();
        O.a("TextureViewImpl", "Surface set on Preview.");
        n0 n0Var = tVar.f7803h;
        Executor executorA = p122z.a.a();
        Objects.requireNonNull(aVar);
        n0Var.s(surface, executorA, new p062m0.a() { // from class: O.h
            @Override // p062m0.a
            public final void accept(Object obj) {
                aVar.c((n0.g) obj);
            }
        });
        return "provideSurface[request=" + tVar.f7803h + " surface=" + surface + "]";
    }

    public static /* synthetic */ void k(t tVar, Surface surface, com.google.common.util.concurrent.f fVar, n0 n0Var) {
        tVar.getClass();
        O.a("TextureViewImpl", "Safe to release surface.");
        tVar.o();
        surface.release();
        if (tVar.f7802g == fVar) {
            tVar.f7802g = null;
        }
        if (tVar.f7803h == n0Var) {
            tVar.f7803h = null;
        }
    }

    public static /* synthetic */ void l(t tVar, n0 n0Var) {
        n0 n0Var2 = tVar.f7803h;
        if (n0Var2 != null && n0Var2 == n0Var) {
            tVar.f7803h = null;
            tVar.f7802g = null;
        }
        tVar.o();
    }

    public static /* synthetic */ Object m(t tVar, androidx.concurrent.futures.c.a aVar) {
        tVar.f7806k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void o() {
        i.a aVar = this.f7807l;
        if (aVar != null) {
            aVar.a();
            this.f7807l = null;
        }
    }

    private void p() {
        if (!this.f7804i || this.f7805j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f7800e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f7805j;
        if (surfaceTexture != surfaceTexture2) {
            this.f7800e.setSurfaceTexture(surfaceTexture2);
            this.f7805j = null;
            this.f7804i = false;
        }
    }

    @Override // androidx.camera.view.i
    View b() {
        return this.f7800e;
    }

    @Override // androidx.camera.view.i
    Bitmap c() {
        TextureView textureView = this.f7800e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f7800e.getBitmap();
    }

    @Override // androidx.camera.view.i
    void d() {
        p();
    }

    @Override // androidx.camera.view.i
    void e() {
        this.f7804i = true;
    }

    @Override // androidx.camera.view.i
    void g(final n0 n0Var, i.a aVar) {
        this.f7766a = n0Var.o();
        this.f7807l = aVar;
        n();
        n0 n0Var2 = this.f7803h;
        if (n0Var2 != null) {
            n0Var2.v();
        }
        this.f7803h = n0Var;
        n0Var.j(androidx.core.content.a.f(this.f7800e.getContext()), new Runnable() { // from class: androidx.camera.view.p
            @Override // java.lang.Runnable
            public final void run() {
                t.l(this.f7791a, n0Var);
            }
        });
        q();
    }

    @Override // androidx.camera.view.i
    com.google.common.util.concurrent.f<Void> i() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: androidx.camera.view.q
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return t.m(this.f7793a, aVar);
            }
        });
    }

    public void n() {
        p062m0.h.g(this.f7767b);
        p062m0.h.g(this.f7766a);
        TextureView textureView = new TextureView(this.f7767b.getContext());
        this.f7800e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f7766a.getWidth(), this.f7766a.getHeight()));
        this.f7800e.setSurfaceTextureListener(new a());
        this.f7767b.removeAllViews();
        this.f7767b.addView(this.f7800e);
    }

    void q() {
        SurfaceTexture surfaceTexture;
        Size size = this.f7766a;
        if (size == null || (surfaceTexture = this.f7801f) == null || this.f7803h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f7766a.getHeight());
        final Surface surface = new Surface(this.f7801f);
        final n0 n0Var = this.f7803h;
        final com.google.common.util.concurrent.f<n0.g> fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: androidx.camera.view.r
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return t.j(this.f7794a, surface, aVar);
            }
        });
        this.f7802g = fVarA;
        fVarA.b(new Runnable() { // from class: androidx.camera.view.s
            @Override // java.lang.Runnable
            public final void run() {
                t.k(this.f7796a, surface, fVarA, n0Var);
            }
        }, androidx.core.content.a.f(this.f7800e.getContext()));
        f();
    }
}
