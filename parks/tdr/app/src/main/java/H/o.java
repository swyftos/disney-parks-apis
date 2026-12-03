package H;

import G.C;
import G.RunnableC0354k;
import G.RunnableC0356m;
import G.S;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.camera.core.ProcessingException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p098u.C1402x;
import p098u.N;
import p098u.O;
import p098u.c0;
import p098u.n0;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f1147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f1148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f1149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f1152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<c0, Surface> f1153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f1154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f1155j;

    /* JADX INFO: compiled from: DualSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Ka.q<C1402x, N, N, S> f1156a = new Ka.q() { // from class: H.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new o((C1402x) obj, (N) obj2, (N) obj3);
            }
        };

        public static S a(C1402x c1402x, N n5, N n6) {
            return (S) f1156a.invoke(c1402x, n5, n6);
        }
    }

    o(C1402x c1402x, N n5, N n6) {
        this(c1402x, Collections.EMPTY_MAP, n5, n6);
    }

    public static /* synthetic */ void e(o oVar, Runnable runnable, Runnable runnable2) {
        if (oVar.f1151f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ void g(o oVar, SurfaceTexture surfaceTexture, Surface surface, n0.g gVar) {
        oVar.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        oVar.f1150e--;
        oVar.n();
    }

    public static /* synthetic */ void h(o oVar) {
        oVar.f1151f = true;
        oVar.n();
    }

    public static /* synthetic */ void i(o oVar, c0 c0Var, c0.b bVar) {
        oVar.getClass();
        c0Var.close();
        Surface surfaceRemove = oVar.f1153h.remove(c0Var);
        if (surfaceRemove != null) {
            oVar.f1146a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ void j(final o oVar, final c0 c0Var) {
        Surface surfaceT0 = c0Var.t0(oVar.f1148c, new p062m0.a() { // from class: H.j
            @Override // p062m0.a
            public final void accept(Object obj) {
                o.i(this.f1138a, c0Var, (c0.b) obj);
            }
        });
        oVar.f1146a.j(surfaceT0);
        oVar.f1153h.put(c0Var, surfaceT0);
    }

    public static /* synthetic */ void k(final o oVar, n0 n0Var) {
        oVar.f1150e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(oVar.f1146a.t(n0Var.r()));
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        n0Var.s(surface, oVar.f1148c, new p062m0.a() { // from class: H.m
            @Override // p062m0.a
            public final void accept(Object obj) {
                o.g(this.f1143a, surfaceTexture, surface, (n0.g) obj);
            }
        });
        if (n0Var.r()) {
            oVar.f1154i = surfaceTexture;
        } else {
            oVar.f1155j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(oVar, oVar.f1149d);
        }
    }

    public static /* synthetic */ void l(o oVar, C1402x c1402x, Map map, androidx.concurrent.futures.c.a aVar) {
        oVar.getClass();
        try {
            oVar.f1146a.h(c1402x, map);
            aVar.c(null);
        } catch (RuntimeException e5) {
            aVar.f(e5);
        }
    }

    public static /* synthetic */ Object m(final o oVar, final C1402x c1402x, final Map map, final androidx.concurrent.futures.c.a aVar) {
        oVar.getClass();
        oVar.o(new Runnable() { // from class: H.i
            @Override // java.lang.Runnable
            public final void run() {
                o.l(this.f1134a, c1402x, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    private void n() {
        if (this.f1151f && this.f1150e == 0) {
            Iterator<c0> it = this.f1153h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f1153h.clear();
            this.f1146a.k();
            this.f1147b.quit();
        }
    }

    private void o(Runnable runnable) {
        p(runnable, new Runnable() { // from class: H.l
            @Override // java.lang.Runnable
            public final void run() {
                o.f();
            }
        });
    }

    private void p(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f1148c.execute(new Runnable() { // from class: H.k
                @Override // java.lang.Runnable
                public final void run() {
                    o.e(this.f1140a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e5) {
            O.m("DualSurfaceProcessor", "Unable to executor runnable", e5);
            runnable2.run();
        }
    }

    private void q(final C1402x c1402x, final Map<I.d.e, C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: H.g
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return o.m(this.f1129a, c1402x, map, aVar);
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

    @Override // G.S
    public void a() {
        if (this.f1152g.getAndSet(true)) {
            return;
        }
        o(new Runnable() { // from class: H.e
            @Override // java.lang.Runnable
            public final void run() {
                o.h(this.f1126a);
            }
        });
    }

    @Override // p098u.d0
    public void b(final n0 n0Var) throws ProcessingException {
        if (this.f1152g.get()) {
            n0Var.v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: H.f
            @Override // java.lang.Runnable
            public final void run() {
                o.k(this.f1127a, n0Var);
            }
        };
        Objects.requireNonNull(n0Var);
        p(runnable, new RunnableC0356m(n0Var));
    }

    @Override // p098u.d0
    public void d(final c0 c0Var) throws ProcessingException {
        if (this.f1152g.get()) {
            c0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: H.h
            @Override // java.lang.Runnable
            public final void run() {
                o.j(this.f1132a, c0Var);
            }
        };
        Objects.requireNonNull(c0Var);
        p(runnable, new RunnableC0354k(c0Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f1152g.get() || (surfaceTexture2 = this.f1154i) == null || this.f1155j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f1155j.updateTexImage();
        for (Map.Entry<c0, Surface> entry : this.f1153h.entrySet()) {
            Surface value = entry.getValue();
            c0 key = entry.getKey();
            if (key.e() == 34) {
                try {
                    this.f1146a.v(surfaceTexture.getTimestamp(), value, key, this.f1154i, this.f1155j);
                } catch (RuntimeException e5) {
                    O.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e5);
                }
            }
        }
    }

    o(C1402x c1402x, Map<I.d.e, C> map, N n5, N n6) {
        this.f1150e = 0;
        this.f1151f = false;
        this.f1152g = new AtomicBoolean(false);
        this.f1153h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f1147b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f1149d = handler;
        this.f1148c = p122z.a.e(handler);
        this.f1146a = new c(n5, n6);
        try {
            q(c1402x, map);
        } catch (RuntimeException e5) {
            a();
            throw e5;
        }
    }

    public static /* synthetic */ void f() {
    }
}
