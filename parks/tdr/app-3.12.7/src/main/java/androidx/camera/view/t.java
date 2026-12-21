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
import p261u.O;
import p261u.n0;

/* JADX INFO: compiled from: TextureViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class t extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextureView f17152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SurfaceTexture f17153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.common.util.concurrent.f<n0.g> f17154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    n0 f17155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f17156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    SurfaceTexture f17157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    AtomicReference<androidx.concurrent.futures.c.a<Void>> f17158k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    i.a f17159l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Executor f17160m;

    /* JADX INFO: compiled from: TextureViewImplementation.java */
    class a implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextureViewImplementation.java */
        class C0196a implements A.c<n0.g> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f17162a;

            C0196a(SurfaceTexture surfaceTexture) {
                this.f17162a = surfaceTexture;
            }

            @Override // A.c
            public void a(Throwable th) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
            }

            @Override // A.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(n0.g gVar) {
                p146l0.h.j(gVar.a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                O.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f17162a.release();
                t tVar = t.this;
                if (tVar.f17157j != null) {
                    tVar.f17157j = null;
                }
            }
        }

        a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            O.a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            t tVar = t.this;
            tVar.f17153f = surfaceTexture;
            if (tVar.f17154g == null) {
                tVar.q();
                return;
            }
            p146l0.h.g(tVar.f17155h);
            O.a("TextureViewImpl", "Surface invalidated " + t.this.f17155h);
            t.this.f17155h.m().d();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            t tVar = t.this;
            tVar.f17153f = null;
            com.google.common.util.concurrent.f<n0.g> fVar = tVar.f17154g;
            if (fVar == null) {
                O.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            A.n.j(fVar, new C0196a(surfaceTexture), androidx.core.content.a.f(t.this.f17152e.getContext()));
            t.this.f17157j = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            O.a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            androidx.concurrent.futures.c.a<Void> andSet = t.this.f17158k.getAndSet(null);
            if (andSet != null) {
                andSet.c(null);
            }
            t.this.getClass();
            Executor executor = t.this.f17160m;
        }
    }

    t(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f17156i = false;
        this.f17158k = new AtomicReference<>();
    }

    public static /* synthetic */ Object j(t tVar, Surface surface, final androidx.concurrent.futures.c.a aVar) {
        tVar.getClass();
        O.a("TextureViewImpl", "Surface set on Preview.");
        n0 n0Var = tVar.f17155h;
        Executor executorA = p326z.a.a();
        Objects.requireNonNull(aVar);
        n0Var.s(surface, executorA, new p146l0.a() { // from class: O.h
            @Override // p146l0.a
            public final void accept(Object obj) {
                aVar.c((n0.g) obj);
            }
        });
        return "provideSurface[request=" + tVar.f17155h + " surface=" + surface + "]";
    }

    public static /* synthetic */ void k(t tVar, Surface surface, com.google.common.util.concurrent.f fVar, n0 n0Var) {
        tVar.getClass();
        O.a("TextureViewImpl", "Safe to release surface.");
        tVar.o();
        surface.release();
        if (tVar.f17154g == fVar) {
            tVar.f17154g = null;
        }
        if (tVar.f17155h == n0Var) {
            tVar.f17155h = null;
        }
    }

    public static /* synthetic */ void l(t tVar, n0 n0Var) {
        n0 n0Var2 = tVar.f17155h;
        if (n0Var2 != null && n0Var2 == n0Var) {
            tVar.f17155h = null;
            tVar.f17154g = null;
        }
        tVar.o();
    }

    public static /* synthetic */ Object m(t tVar, androidx.concurrent.futures.c.a aVar) {
        tVar.f17158k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void o() {
        i.a aVar = this.f17159l;
        if (aVar != null) {
            aVar.a();
            this.f17159l = null;
        }
    }

    private void p() {
        if (!this.f17156i || this.f17157j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f17152e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f17157j;
        if (surfaceTexture != surfaceTexture2) {
            this.f17152e.setSurfaceTexture(surfaceTexture2);
            this.f17157j = null;
            this.f17156i = false;
        }
    }

    @Override // androidx.camera.view.i
    View b() {
        return this.f17152e;
    }

    @Override // androidx.camera.view.i
    Bitmap c() {
        TextureView textureView = this.f17152e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f17152e.getBitmap();
    }

    @Override // androidx.camera.view.i
    void d() {
        p();
    }

    @Override // androidx.camera.view.i
    void e() {
        this.f17156i = true;
    }

    @Override // androidx.camera.view.i
    void g(final n0 n0Var, i.a aVar) {
        this.f17118a = n0Var.o();
        this.f17159l = aVar;
        n();
        n0 n0Var2 = this.f17155h;
        if (n0Var2 != null) {
            n0Var2.v();
        }
        this.f17155h = n0Var;
        n0Var.j(androidx.core.content.a.f(this.f17152e.getContext()), new Runnable() { // from class: androidx.camera.view.p
            @Override // java.lang.Runnable
            public final void run() {
                t.l(this.f17143a, n0Var);
            }
        });
        q();
    }

    @Override // androidx.camera.view.i
    com.google.common.util.concurrent.f<Void> i() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: androidx.camera.view.q
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return t.m(this.f17145a, aVar);
            }
        });
    }

    public void n() {
        p146l0.h.g(this.f17119b);
        p146l0.h.g(this.f17118a);
        TextureView textureView = new TextureView(this.f17119b.getContext());
        this.f17152e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f17118a.getWidth(), this.f17118a.getHeight()));
        this.f17152e.setSurfaceTextureListener(new a());
        this.f17119b.removeAllViews();
        this.f17119b.addView(this.f17152e);
    }

    void q() {
        SurfaceTexture surfaceTexture;
        Size size = this.f17118a;
        if (size == null || (surfaceTexture = this.f17153f) == null || this.f17155h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f17118a.getHeight());
        final Surface surface = new Surface(this.f17153f);
        final n0 n0Var = this.f17155h;
        final com.google.common.util.concurrent.f<n0.g> fVarA = androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: androidx.camera.view.r
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return t.j(this.f17146a, surface, aVar);
            }
        });
        this.f17154g = fVarA;
        fVarA.i(new Runnable() { // from class: androidx.camera.view.s
            @Override // java.lang.Runnable
            public final void run() {
                t.k(this.f17148a, surface, fVarA, n0Var);
            }
        }, androidx.core.content.a.f(this.f17152e.getContext()));
        f();
    }
}
