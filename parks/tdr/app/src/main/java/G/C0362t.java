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
import p098u.C1402x;
import p098u.c0;
import p098u.n0;

/* JADX INFO: renamed from: G.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0362t implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0368z f1058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f1059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f1060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f1061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f1062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f1063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f1064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<c0, Surface> f1065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1067j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<b> f1068k;

    /* JADX INFO: renamed from: G.t$a */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static p051k.a<C1402x, S> f1069a = new p051k.a() { // from class: G.s
            @Override // p051k.a
            public final Object apply(Object obj) {
                return new C0362t((C1402x) obj);
            }
        };

        public static S a(C1402x c1402x) {
            return f1069a.apply(c1402x);
        }
    }

    /* JADX INFO: renamed from: G.t$b */
    /* JADX INFO: compiled from: DefaultSurfaceProcessor.java */
    static abstract class b {
        b() {
        }

        static C0344a d(int i5, int i6, androidx.concurrent.futures.c.a<Void> aVar) {
            return new C0344a(i5, i6, aVar);
        }

        abstract androidx.concurrent.futures.c.a<Void> a();

        abstract int b();

        abstract int c();
    }

    C0362t(C1402x c1402x) {
        this(c1402x, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void f(C0362t c0362t, n0 n0Var, SurfaceTexture surfaceTexture, Surface surface, n0.g gVar) {
        c0362t.getClass();
        n0Var.k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c0362t.f1066i--;
        c0362t.r();
    }

    public static /* synthetic */ void g(C0362t c0362t) {
        c0362t.f1067j = true;
        c0362t.r();
    }

    public static /* synthetic */ void h(C0362t c0362t, C1402x c1402x, Map map, androidx.concurrent.futures.c.a aVar) {
        c0362t.getClass();
        try {
            c0362t.f1058a.h(c1402x, map);
            aVar.c(null);
        } catch (RuntimeException e5) {
            aVar.f(e5);
        }
    }

    public static /* synthetic */ Object i(final C0362t c0362t, int i5, int i6, final androidx.concurrent.futures.c.a aVar) {
        c0362t.getClass();
        final C0344a c0344aD = b.d(i5, i6, aVar);
        c0362t.t(new Runnable() { // from class: G.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f1036a.f1068k.add(c0344aD);
            }
        }, new Runnable() { // from class: G.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void j(C0362t c0362t, n0 n0Var, n0.h hVar) {
        c0362t.getClass();
        I.d.e eVar = I.d.e.DEFAULT;
        if (n0Var.n().d() && hVar.e()) {
            eVar = I.d.e.YUV;
        }
        c0362t.f1058a.o(eVar);
    }

    public static /* synthetic */ void k(final C0362t c0362t, final c0 c0Var) {
        Surface surfaceT0 = c0Var.t0(c0362t.f1060c, new p062m0.a() { // from class: G.o
            @Override // p062m0.a
            public final void accept(Object obj) {
                C0362t.l(this.f1046a, c0Var, (c0.b) obj);
            }
        });
        c0362t.f1058a.j(surfaceT0);
        c0362t.f1065h.put(c0Var, surfaceT0);
    }

    public static /* synthetic */ void l(C0362t c0362t, c0 c0Var, c0.b bVar) {
        c0362t.getClass();
        c0Var.close();
        Surface surfaceRemove = c0362t.f1065h.remove(c0Var);
        if (surfaceRemove != null) {
            c0362t.f1058a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ Object m(final C0362t c0362t, final C1402x c1402x, final Map map, final androidx.concurrent.futures.c.a aVar) {
        c0362t.getClass();
        c0362t.s(new Runnable() { // from class: G.r
            @Override // java.lang.Runnable
            public final void run() {
                C0362t.h(this.f1054a, c1402x, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void p(final C0362t c0362t, final n0 n0Var) {
        c0362t.f1066i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c0362t.f1058a.g());
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        n0Var.t(c0362t.f1060c, new n0.i() { // from class: G.p
            @Override // u.n0.i
            public final void a(n0.h hVar) {
                C0362t.j(this.f1048a, n0Var, hVar);
            }
        });
        n0Var.s(surface, c0362t.f1060c, new p062m0.a() { // from class: G.q
            @Override // p062m0.a
            public final void accept(Object obj) {
                C0362t.f(this.f1050a, n0Var, surfaceTexture, surface, (n0.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(c0362t, c0362t.f1061d);
    }

    public static /* synthetic */ void q(C0362t c0362t, Runnable runnable, Runnable runnable2) {
        if (c0362t.f1067j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    private void r() {
        if (this.f1067j && this.f1066i == 0) {
            Iterator<c0> it = this.f1065h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f1068k.iterator();
            while (it2.hasNext()) {
                it2.next().a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f1065h.clear();
            this.f1058a.k();
            this.f1059b.quit();
        }
    }

    private void s(Runnable runnable) {
        t(runnable, new Runnable() { // from class: G.e
            @Override // java.lang.Runnable
            public final void run() {
                C0362t.n();
            }
        });
    }

    private void t(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f1060c.execute(new Runnable() { // from class: G.f
                @Override // java.lang.Runnable
                public final void run() {
                    C0362t.q(this.f1030a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e5) {
            p098u.O.m("DefaultSurfaceProcessor", "Unable to executor runnable", e5);
            runnable2.run();
        }
    }

    private void u(Throwable th) {
        Iterator<b> it = this.f1068k.iterator();
        while (it.hasNext()) {
            it.next().a().f(th);
        }
        this.f1068k.clear();
    }

    private Bitmap v(Size size, float[] fArr, int i5) {
        float[] fArr2 = (float[]) fArr.clone();
        p117y.m.c(fArr2, i5, 0.5f, 0.5f);
        p117y.m.d(fArr2, 0.5f);
        return this.f1058a.p(p117y.q.o(size, i5), fArr2);
    }

    private void w(final C1402x c1402x, final Map<I.d.e, C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: G.d
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return C0362t.m(this.f1027a, c1402x, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e5) {
            e = e5;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    private void x(za.v<Surface, Size, float[]> vVar) {
        if (this.f1068k.isEmpty()) {
            return;
        }
        if (vVar == null) {
            u(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f1068k.iterator();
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
                        bitmapV = v((Size) vVar.g(), (float[]) vVar.h(), iC);
                        iB = -1;
                    }
                    if (iB != next.b()) {
                        byteArrayOutputStream.reset();
                        iB = next.b();
                        bitmapV.compress(Bitmap.CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = (Surface) vVar.f();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.o(surface, byteArray);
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
        } catch (IOException e5) {
            u(e5);
        }
    }

    @Override // G.S
    public void a() {
        if (this.f1062e.getAndSet(true)) {
            return;
        }
        s(new Runnable() { // from class: G.n
            @Override // java.lang.Runnable
            public final void run() {
                C0362t.g(this.f1045a);
            }
        });
    }

    @Override // p098u.d0
    public void b(final n0 n0Var) {
        if (this.f1062e.get()) {
            n0Var.v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: G.l
            @Override // java.lang.Runnable
            public final void run() {
                C0362t.p(this.f1042a, n0Var);
            }
        };
        Objects.requireNonNull(n0Var);
        t(runnable, new RunnableC0356m(n0Var));
    }

    @Override // G.S
    public com.google.common.util.concurrent.f<Void> c(final int i5, final int i6) {
        return A.n.s(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: G.g
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(androidx.concurrent.futures.c.a aVar) {
                return C0362t.i(this.f1033a, i5, i6, aVar);
            }
        }));
    }

    @Override // p098u.d0
    public void d(final c0 c0Var) {
        if (this.f1062e.get()) {
            c0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: G.j
            @Override // java.lang.Runnable
            public final void run() {
                C0362t.k(this.f1039a, c0Var);
            }
        };
        Objects.requireNonNull(c0Var);
        t(runnable, new RunnableC0354k(c0Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f1062e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f1063f);
        za.v<Surface, Size, float[]> vVar = null;
        for (Map.Entry<c0, Surface> entry : this.f1065h.entrySet()) {
            Surface value = entry.getValue();
            c0 key = entry.getKey();
            key.l0(this.f1064g, this.f1063f);
            if (key.e() == 34) {
                try {
                    this.f1058a.n(surfaceTexture.getTimestamp(), this.f1064g, value);
                } catch (RuntimeException e5) {
                    p098u.O.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e5);
                }
            } else {
                p062m0.h.j(key.e() == 256, "Unsupported format: " + key.e());
                p062m0.h.j(vVar == null, "Only one JPEG output is supported.");
                vVar = new za.v<>(value, key.d(), (float[]) this.f1064g.clone());
            }
        }
        try {
            x(vVar);
        } catch (RuntimeException e6) {
            u(e6);
        }
    }

    C0362t(C1402x c1402x, Map<I.d.e, C> map) {
        this.f1062e = new AtomicBoolean(false);
        this.f1063f = new float[16];
        this.f1064g = new float[16];
        this.f1065h = new LinkedHashMap();
        this.f1066i = 0;
        this.f1067j = false;
        this.f1068k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f1059b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f1061d = handler;
        this.f1060c = p122z.a.e(handler);
        this.f1058a = new C0368z();
        try {
            w(c1402x, map);
        } catch (RuntimeException e5) {
            a();
            throw e5;
        }
    }

    public static /* synthetic */ void n() {
    }
}
