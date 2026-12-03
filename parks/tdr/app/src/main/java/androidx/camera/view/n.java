package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p098u.O;
import p098u.n0;

/* JADX INFO: compiled from: SurfaceViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class n extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    SurfaceView f7780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f7781f;

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    private static class a {
        static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f7782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n0 f7783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n0 f7784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i.a f7785d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Size f7786e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7787f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f7788g = false;

        b() {
        }

        public static /* synthetic */ void a(i.a aVar, n0.g gVar) {
            O.a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.a();
            }
        }

        private boolean b() {
            return (this.f7787f || this.f7783b == null || !Objects.equals(this.f7782a, this.f7786e)) ? false : true;
        }

        private void c() {
            if (this.f7783b != null) {
                O.a("SurfaceViewImpl", "Request canceled: " + this.f7783b);
                this.f7783b.v();
            }
        }

        private void d() {
            if (this.f7783b != null) {
                O.a("SurfaceViewImpl", "Surface closed " + this.f7783b);
                this.f7783b.m().d();
            }
        }

        private boolean f() {
            Surface surface = n.this.f7780e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            O.a("SurfaceViewImpl", "Surface set on Preview.");
            final i.a aVar = this.f7785d;
            n0 n0Var = this.f7783b;
            Objects.requireNonNull(n0Var);
            n0Var.s(surface, androidx.core.content.a.f(n.this.f7780e.getContext()), new p062m0.a() { // from class: androidx.camera.view.o
                @Override // p062m0.a
                public final void accept(Object obj) {
                    n.b.a(aVar, (n0.g) obj);
                }
            });
            this.f7787f = true;
            n.this.f();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void e(n0 n0Var, i.a aVar) {
            c();
            if (this.f7788g) {
                this.f7788g = false;
                n0Var.q();
                return;
            }
            this.f7783b = n0Var;
            this.f7785d = aVar;
            Size sizeO = n0Var.o();
            this.f7782a = sizeO;
            this.f7787f = false;
            if (f()) {
                return;
            }
            O.a("SurfaceViewImpl", "Wait for new Surface creation.");
            n.this.f7780e.getHolder().setFixedSize(sizeO.getWidth(), sizeO.getHeight());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i5, int i6, int i7) {
            O.a("SurfaceViewImpl", "Surface changed. Size: " + i6 + "x" + i7);
            this.f7786e = new Size(i6, i7);
            f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            n0 n0Var;
            O.a("SurfaceViewImpl", "Surface created.");
            if (!this.f7788g || (n0Var = this.f7784c) == null) {
                return;
            }
            n0Var.q();
            this.f7784c = null;
            this.f7788g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            O.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f7787f) {
                d();
            } else {
                c();
            }
            this.f7788g = true;
            n0 n0Var = this.f7783b;
            if (n0Var != null) {
                this.f7784c = n0Var;
            }
            this.f7787f = false;
            this.f7783b = null;
            this.f7785d = null;
            this.f7786e = null;
            this.f7782a = null;
        }
    }

    n(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f7781f = new b();
    }

    public static /* synthetic */ void k(Semaphore semaphore, int i5) {
        if (i5 == 0) {
            O.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            O.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i5);
        }
        semaphore.release();
    }

    private static boolean m(SurfaceView surfaceView, Size size, n0 n0Var) {
        return surfaceView != null && Objects.equals(size, n0Var.o());
    }

    @Override // androidx.camera.view.i
    View b() {
        return this.f7780e;
    }

    @Override // androidx.camera.view.i
    Bitmap c() {
        SurfaceView surfaceView = this.f7780e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f7780e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f7780e.getWidth(), this.f7780e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.a(this.f7780e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.m
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i5) {
                n.k(semaphore, i5);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                O.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e5) {
            O.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e5);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.i
    void g(final n0 n0Var, final i.a aVar) {
        if (!m(this.f7780e, this.f7766a, n0Var)) {
            this.f7766a = n0Var.o();
            l();
        }
        if (aVar != null) {
            n0Var.j(androidx.core.content.a.f(this.f7780e.getContext()), new Runnable() { // from class: androidx.camera.view.k
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }
        this.f7780e.post(new Runnable() { // from class: androidx.camera.view.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f7776a.f7781f.e(n0Var, aVar);
            }
        });
    }

    @Override // androidx.camera.view.i
    com.google.common.util.concurrent.f<Void> i() {
        return A.n.p(null);
    }

    void l() {
        p062m0.h.g(this.f7767b);
        p062m0.h.g(this.f7766a);
        SurfaceView surfaceView = new SurfaceView(this.f7767b.getContext());
        this.f7780e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f7766a.getWidth(), this.f7766a.getHeight()));
        this.f7767b.removeAllViews();
        this.f7767b.addView(this.f7780e);
        this.f7780e.getHolder().addCallback(this.f7781f);
    }

    @Override // androidx.camera.view.i
    void d() {
    }

    @Override // androidx.camera.view.i
    void e() {
    }
}
