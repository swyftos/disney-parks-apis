package G;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p261u.C5151x;
import p261u.c0;
import p261u.n0;

/* JADX INFO: renamed from: G.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C0816t implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0822z f2199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f2200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f2202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f2203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f2204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f2205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<c0, Surface> f2206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<b> f2209k;

    /* JADX INFO: renamed from: G.t$a */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p131k.a<C5151x, S> f2210a = new p131k.a() { // from class: G.s
            @Override // p131k.a
            public final Object apply(Object obj) {
                return new C0816t((C5151x) obj);
            }
        };

        public static S a(C5151x c5151x) {
            return f2210a.apply(c5151x);
        }
    }

    /* JADX INFO: renamed from: G.t$b */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    static abstract class b {
        b() {
        }

        static C0798a d(int i10, int i11, androidx.concurrent.futures.c.a<Void> aVar) {
            return new C0798a(i10, i11, aVar);
        }

        abstract androidx.concurrent.futures.c.a<Void> a();

        abstract int b();

        abstract int c();
    }

    C0816t(C5151x c5151x) {
        this(c5151x, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void f(C0816t c0816t, n0 n0Var, SurfaceTexture surfaceTexture, Surface surface, n0.g gVar) {
        c0816t.getClass();
        n0Var.k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c0816t.f2207i--;
        c0816t.r();
    }

    public static /* synthetic */ void g(C0816t c0816t) {
        c0816t.f2208j = true;
        c0816t.r();
    }

    public static /* synthetic */ void h(C0816t c0816t, C5151x c5151x, Map map, androidx.concurrent.futures.c.a aVar) {
        c0816t.getClass();
        try {
            c0816t.f2199a.h(c5151x, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    public static /* synthetic */ Object i(final C0816t c0816t, int i10, int i11, final androidx.concurrent.futures.c.a aVar) {
        c0816t.getClass();
        final C0798a c0798aD = b.d(i10, i11, aVar);
        c0816t.t(new Runnable() { // from class: G.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f2177a.f2209k.add(c0798aD);
            }
        }, new Runnable() { // from class: G.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void j(C0816t c0816t, n0 n0Var, n0.h hVar) {
        c0816t.getClass();
        I.d.e eVar = I.d.e.DEFAULT;
        if (n0Var.n().d() && hVar.e()) {
            eVar = I.d.e.YUV;
        }
        c0816t.f2199a.o(eVar);
    }

    public static /* synthetic */ void k(final C0816t c0816t, final c0 c0Var) {
        Surface surfaceM = c0Var.m(c0816t.f2201c, new p146l0.a() { // from class: G.o
            @Override // p146l0.a
            public final void accept(Object obj) {
                C0816t.l(this.f2187a, c0Var, (c0.b) obj);
            }
        });
        c0816t.f2199a.j(surfaceM);
        c0816t.f2206h.put(c0Var, surfaceM);
    }

    public static /* synthetic */ void l(C0816t c0816t, c0 c0Var, c0.b bVar) {
        c0816t.getClass();
        c0Var.close();
        Surface surfaceRemove = c0816t.f2206h.remove(c0Var);
        if (surfaceRemove != null) {
            c0816t.f2199a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ Object m(final C0816t c0816t, final C5151x c5151x, final Map map, final androidx.concurrent.futures.c.a aVar) {
        c0816t.getClass();
        c0816t.s(new Runnable() { // from class: G.r
            @Override // java.lang.Runnable
            public final void run() {
                C0816t.h(this.f2195a, c5151x, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void p(final C0816t c0816t, final n0 n0Var) {
        c0816t.f2207i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c0816t.f2199a.g());
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        n0Var.t(c0816t.f2201c, new n0.i() { // from class: G.p
            @Override // u.n0.i
            public final void a(n0.h hVar) {
                C0816t.j(this.f2189a, n0Var, hVar);
            }
        });
        n0Var.s(surface, c0816t.f2201c, new p146l0.a() { // from class: G.q
            @Override // p146l0.a
            public final void accept(Object obj) {
                C0816t.f(this.f2191a, n0Var, surfaceTexture, surface, (n0.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(c0816t, c0816t.f2202d);
    }

    public static /* synthetic */ void q(C0816t c0816t, Runnable runnable, Runnable runnable2) {
        if (c0816t.f2208j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    private void r() {
        if (this.f2208j && this.f2207i == 0) {
            Iterator<c0> it = this.f2206h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f2209k.iterator();
            while (it2.hasNext()) {
                it2.next().a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f2206h.clear();
            this.f2199a.k();
            this.f2200b.quit();
        }
    }

    private void s(Runnable runnable) {
        t(runnable, new Runnable() { // from class: G.e
            @Override // java.lang.Runnable
            public final void run() {
                C0816t.n();
            }
        });
    }

    private void t(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f2201c.execute(new Runnable() { // from class: G.f
                @Override // java.lang.Runnable
                public final void run() {
                    C0816t.q(this.f2171a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            p261u.O.m("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void u(Throwable th) {
        Iterator<b> it = this.f2209k.iterator();
        while (it.hasNext()) {
            it.next().a().f(th);
        }
        this.f2209k.clear();
    }

    private Bitmap v(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        p313y.m.c(fArr2, i10, 0.5f, 0.5f);
        p313y.m.d(fArr2, 0.5f);
        return this.f2199a.p(p313y.q.o(size, i10), fArr2);
    }

    private void w(final C5151x c5151x, final Map<I.d.e, C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: G.d
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return C0816t.m(this.f2168a, c5151x, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    private void x(p337za.v<Surface, Size, float[]> vVar) {
        if (this.f2209k.isEmpty()) {
            return;
        }
        if (vVar == null) {
            u(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f2209k.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapV = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iC != next.c() || bitmapV == null) {
                        iC = next.c();
                        if (bitmapV != null) {
                            bitmapV.recycle();
                        }
                        bitmapV = v(vVar.g(), vVar.h(), iC);
                        iB = -1;
                    }
                    if (iB != next.b()) {
                        byteArrayOutputStream.reset();
                        iB = next.b();
                        bitmapV.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceF = vVar.f();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.o(surfaceF, byteArray);
                    next.a().c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            u(e10);
        }
    }

    @Override // G.S
    public void a() {
        if (this.f2203e.getAndSet(true)) {
            return;
        }
        s(new Runnable() { // from class: G.n
            @Override // java.lang.Runnable
            public final void run() {
                C0816t.g(this.f2186a);
            }
        });
    }

    @Override // p261u.d0
    public void b(final n0 n0Var) {
        if (this.f2203e.get()) {
            n0Var.v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: G.l
            @Override // java.lang.Runnable
            public final void run() {
                C0816t.p(this.f2183a, n0Var);
            }
        };
        Objects.requireNonNull(n0Var);
        t(runnable, new RunnableC0810m(n0Var));
    }

    @Override // G.S
    public com.google.common.util.concurrent.f<Void> c(final int i10, final int i11) {
        return A.n.s(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: G.g
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return C0816t.i(this.f2174a, i10, i11, aVar);
            }
        }));
    }

    @Override // p261u.d0
    public void d(final c0 c0Var) {
        if (this.f2203e.get()) {
            c0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: G.j
            @Override // java.lang.Runnable
            public final void run() {
                C0816t.k(this.f2180a, c0Var);
            }
        };
        Objects.requireNonNull(c0Var);
        t(runnable, new RunnableC0808k(c0Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f2203e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f2204f);
        p337za.v<Surface, Size, float[]> vVar = null;
        for (Map.Entry<c0, Surface> entry : this.f2206h.entrySet()) {
            Surface value = entry.getValue();
            c0 key = entry.getKey();
            key.o0(this.f2205g, this.f2204f);
            if (key.e() == 34) {
                try {
                    this.f2199a.n(surfaceTexture.getTimestamp(), this.f2205g, value);
                } catch (RuntimeException e10) {
                    p261u.O.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                p146l0.h.j(key.e() == 256, "Unsupported format: " + key.e());
                p146l0.h.j(vVar == null, "Only one JPEG output is supported.");
                vVar = new p337za.v<>(value, key.d(), (float[]) this.f2205g.clone());
            }
        }
        try {
            x(vVar);
        } catch (RuntimeException e11) {
            u(e11);
        }
    }

    C0816t(C5151x c5151x, Map<I.d.e, C> map) {
        this.f2203e = new AtomicBoolean(false);
        this.f2204f = new float[16];
        this.f2205g = new float[16];
        this.f2206h = new LinkedHashMap();
        this.f2207i = 0;
        this.f2208j = false;
        this.f2209k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f2200b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2202d = handler;
        this.f2201c = p326z.a.e(handler);
        this.f2199a = new C0822z();
        try {
            w(c5151x, map);
        } catch (RuntimeException e10) {
            a();
            throw e10;
        }
    }

    public static /* synthetic */ void n() {
    }
}
