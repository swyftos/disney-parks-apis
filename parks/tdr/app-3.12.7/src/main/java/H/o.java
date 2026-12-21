package H;

import G.C;
import G.RunnableC0808k;
import G.RunnableC0810m;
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
import p261u.C5151x;
import p261u.N;
import p261u.O;
import p261u.c0;
import p261u.n0;

/* JADX INFO: compiled from: DualSurfaceProcessor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o implements S, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final HandlerThread f2424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Handler f2426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f2429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map<c0, Surface> f2430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SurfaceTexture f2431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SurfaceTexture f2432j;

    /* JADX INFO: compiled from: DualSurfaceProcessor.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Ka.q<C5151x, N, N, S> f2433a = new Ka.q() { // from class: H.n
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new o((C5151x) obj, (N) obj2, (N) obj3);
            }
        };

        public static S a(C5151x c5151x, N n10, N n11) {
            return f2433a.invoke(c5151x, n10, n11);
        }
    }

    o(C5151x c5151x, N n10, N n11) {
        this(c5151x, Collections.EMPTY_MAP, n10, n11);
    }

    public static /* synthetic */ void e(o oVar, Runnable runnable, Runnable runnable2) {
        if (oVar.f2428f) {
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
        oVar.f2427e--;
        oVar.n();
    }

    public static /* synthetic */ void h(o oVar) {
        oVar.f2428f = true;
        oVar.n();
    }

    public static /* synthetic */ void i(o oVar, c0 c0Var, c0.b bVar) {
        oVar.getClass();
        c0Var.close();
        Surface surfaceRemove = oVar.f2430h.remove(c0Var);
        if (surfaceRemove != null) {
            oVar.f2423a.r(surfaceRemove);
        }
    }

    public static /* synthetic */ void j(final o oVar, final c0 c0Var) {
        Surface surfaceM = c0Var.m(oVar.f2425c, new p146l0.a() { // from class: H.j
            @Override // p146l0.a
            public final void accept(Object obj) {
                o.i(this.f2415a, c0Var, (c0.b) obj);
            }
        });
        oVar.f2423a.j(surfaceM);
        oVar.f2430h.put(c0Var, surfaceM);
    }

    public static /* synthetic */ void k(final o oVar, n0 n0Var) {
        oVar.f2427e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(oVar.f2423a.t(n0Var.r()));
        surfaceTexture.setDefaultBufferSize(n0Var.o().getWidth(), n0Var.o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        n0Var.s(surface, oVar.f2425c, new p146l0.a() { // from class: H.m
            @Override // p146l0.a
            public final void accept(Object obj) {
                o.g(this.f2420a, surfaceTexture, surface, (n0.g) obj);
            }
        });
        if (n0Var.r()) {
            oVar.f2431i = surfaceTexture;
        } else {
            oVar.f2432j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(oVar, oVar.f2426d);
        }
    }

    public static /* synthetic */ void l(o oVar, C5151x c5151x, Map map, androidx.concurrent.futures.c.a aVar) {
        oVar.getClass();
        try {
            oVar.f2423a.h(c5151x, map);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    public static /* synthetic */ Object m(final o oVar, final C5151x c5151x, final Map map, final androidx.concurrent.futures.c.a aVar) {
        oVar.getClass();
        oVar.o(new Runnable() { // from class: H.i
            @Override // java.lang.Runnable
            public final void run() {
                o.l(this.f2411a, c5151x, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    private void n() {
        if (this.f2428f && this.f2427e == 0) {
            Iterator<c0> it = this.f2430h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f2430h.clear();
            this.f2423a.k();
            this.f2424b.quit();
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
            this.f2425c.execute(new Runnable() { // from class: H.k
                @Override // java.lang.Runnable
                public final void run() {
                    o.e(this.f2417a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            O.m("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    private void q(final C5151x c5151x, final Map<I.d.e, C> map) {
        try {
            androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: H.g
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(androidx.concurrent.futures.c.a aVar) {
                    return o.m(this.f2406a, c5151x, map, aVar);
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

    @Override // G.S
    public void a() {
        if (this.f2429g.getAndSet(true)) {
            return;
        }
        o(new Runnable() { // from class: H.e
            @Override // java.lang.Runnable
            public final void run() {
                o.h(this.f2403a);
            }
        });
    }

    @Override // p261u.d0
    public void b(final n0 n0Var) throws ProcessingException {
        if (this.f2429g.get()) {
            n0Var.v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: H.f
            @Override // java.lang.Runnable
            public final void run() {
                o.k(this.f2404a, n0Var);
            }
        };
        Objects.requireNonNull(n0Var);
        p(runnable, new RunnableC0810m(n0Var));
    }

    @Override // p261u.d0
    public void d(final c0 c0Var) throws ProcessingException {
        if (this.f2429g.get()) {
            c0Var.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: H.h
            @Override // java.lang.Runnable
            public final void run() {
                o.j(this.f2409a, c0Var);
            }
        };
        Objects.requireNonNull(c0Var);
        p(runnable, new RunnableC0808k(c0Var));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f2429g.get() || (surfaceTexture2 = this.f2431i) == null || this.f2432j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f2432j.updateTexImage();
        for (Map.Entry<c0, Surface> entry : this.f2430h.entrySet()) {
            Surface value = entry.getValue();
            c0 key = entry.getKey();
            if (key.e() == 34) {
                try {
                    this.f2423a.v(surfaceTexture.getTimestamp(), value, key, this.f2431i, this.f2432j);
                } catch (RuntimeException e10) {
                    O.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    o(C5151x c5151x, Map<I.d.e, C> map, N n10, N n11) {
        this.f2427e = 0;
        this.f2428f = false;
        this.f2429g = new AtomicBoolean(false);
        this.f2430h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f2424b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f2426d = handler;
        this.f2425c = p326z.a.e(handler);
        this.f2423a = new c(n10, n11);
        try {
            q(c5151x, map);
        } catch (RuntimeException e10) {
            a();
            throw e10;
        }
    }

    public static /* synthetic */ void f() {
    }
}
