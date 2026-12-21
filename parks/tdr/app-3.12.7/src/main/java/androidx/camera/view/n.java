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
import p261u.O;
import p261u.n0;

/* JADX INFO: compiled from: SurfaceViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class n extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    SurfaceView f17132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f17133f;

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    private static class a {
        static void a(SurfaceView surfaceView, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    /* JADX INFO: compiled from: SurfaceViewImplementation.java */
    class b implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f17134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private n0 f17135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n0 f17136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i.a f17137d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Size f17138e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f17139f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f17140g = false;

        b() {
        }

        public static /* synthetic */ void a(i.a aVar, n0.g gVar) {
            O.a("SurfaceViewImpl", "Safe to release surface.");
            if (aVar != null) {
                aVar.a();
            }
        }

        private boolean b() {
            return (this.f17139f || this.f17135b == null || !Objects.equals(this.f17134a, this.f17138e)) ? false : true;
        }

        private void c() {
            if (this.f17135b != null) {
                O.a("SurfaceViewImpl", "Request canceled: " + this.f17135b);
                this.f17135b.v();
            }
        }

        private void d() {
            if (this.f17135b != null) {
                O.a("SurfaceViewImpl", "Surface closed " + this.f17135b);
                this.f17135b.m().d();
            }
        }

        private boolean f() {
            Surface surface = n.this.f17132e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            O.a("SurfaceViewImpl", "Surface set on Preview.");
            final i.a aVar = this.f17137d;
            n0 n0Var = this.f17135b;
            Objects.requireNonNull(n0Var);
            n0Var.s(surface, androidx.core.content.a.f(n.this.f17132e.getContext()), new p146l0.a() { // from class: androidx.camera.view.o
                @Override // p146l0.a
                public final void accept(Object obj) {
                    n.b.a(aVar, (n0.g) obj);
                }
            });
            this.f17139f = true;
            n.this.f();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void e(n0 n0Var, i.a aVar) {
            c();
            if (this.f17140g) {
                this.f17140g = false;
                n0Var.q();
                return;
            }
            this.f17135b = n0Var;
            this.f17137d = aVar;
            Size sizeO = n0Var.o();
            this.f17134a = sizeO;
            this.f17139f = false;
            if (f()) {
                return;
            }
            O.a("SurfaceViewImpl", "Wait for new Surface creation.");
            n.this.f17132e.getHolder().setFixedSize(sizeO.getWidth(), sizeO.getHeight());
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            O.a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f17138e = new Size(i11, i12);
            f();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            n0 n0Var;
            O.a("SurfaceViewImpl", "Surface created.");
            if (!this.f17140g || (n0Var = this.f17136c) == null) {
                return;
            }
            n0Var.q();
            this.f17136c = null;
            this.f17140g = false;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            O.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f17139f) {
                d();
            } else {
                c();
            }
            this.f17140g = true;
            n0 n0Var = this.f17135b;
            if (n0Var != null) {
                this.f17136c = n0Var;
            }
            this.f17139f = false;
            this.f17135b = null;
            this.f17137d = null;
            this.f17138e = null;
            this.f17134a = null;
        }
    }

    n(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f17133f = new b();
    }

    public static /* synthetic */ void k(Semaphore semaphore, int i10) {
        if (i10 == 0) {
            O.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
        } else {
            O.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
        }
        semaphore.release();
    }

    private static boolean m(SurfaceView surfaceView, Size size, n0 n0Var) {
        return surfaceView != null && Objects.equals(size, n0Var.o());
    }

    @Override // androidx.camera.view.i
    View b() {
        return this.f17132e;
    }

    @Override // androidx.camera.view.i
    Bitmap c() {
        SurfaceView surfaceView = this.f17132e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f17132e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f17132e.getWidth(), this.f17132e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        a.a(this.f17132e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.m
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i10) {
                n.k(semaphore, i10);
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                O.c("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e10) {
            O.d("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e10);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.i
    void g(final n0 n0Var, final i.a aVar) {
        if (!m(this.f17132e, this.f17118a, n0Var)) {
            this.f17118a = n0Var.o();
            l();
        }
        if (aVar != null) {
            n0Var.j(androidx.core.content.a.f(this.f17132e.getContext()), new Runnable() { // from class: androidx.camera.view.k
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.a();
                }
            });
        }
        this.f17132e.post(new Runnable() { // from class: androidx.camera.view.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f17128a.f17133f.e(n0Var, aVar);
            }
        });
    }

    @Override // androidx.camera.view.i
    com.google.common.util.concurrent.f<Void> i() {
        return A.n.p(null);
    }

    void l() {
        p146l0.h.g(this.f17119b);
        p146l0.h.g(this.f17118a);
        SurfaceView surfaceView = new SurfaceView(this.f17119b.getContext());
        this.f17132e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f17118a.getWidth(), this.f17118a.getHeight()));
        this.f17119b.removeAllViews();
        this.f17119b.addView(this.f17132e);
        this.f17132e.getHolder().addCallback(this.f17133f);
    }

    @Override // androidx.camera.view.i
    void d() {
    }

    @Override // androidx.camera.view.i
    void e() {
    }
}
