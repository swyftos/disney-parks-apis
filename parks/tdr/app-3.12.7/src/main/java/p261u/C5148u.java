package p261u;

import A.n;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.g;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import p146l0.h;
import p300x.B;
import p300x.F;
import p300x.InterfaceC5674w;
import p300x.InterfaceC5675x;
import p300x.h0;
import p300x.i0;
import p300x.j0;
import p313y.e;

/* JADX INFO: renamed from: u.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5148u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f54799o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final SparseArray<Integer> f54800p = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final B f54801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f54802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C5149v f54803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f54804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f54805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HandlerThread f54806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC5675x f54807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC5674w f54808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private E f54809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Z f54810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f<Void> f54811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f54812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f<Void> f54813m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f54814n;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u.u$a */
    /* JADX INFO: compiled from: CameraX.java */
    enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    public C5148u(Context context, C5149v.b bVar) {
        this(context, bVar, new j0());
    }

    public static /* synthetic */ void a(final C5148u c5148u, Context context, final Executor executor, final int i10, final c.a aVar, final long j10) {
        c5148u.getClass();
        V1.a.a("CX:initAndRetryRecursively");
        final Context contextA = e.a(context);
        try {
            try {
                InterfaceC5675x.a aVarA0 = c5148u.f54803c.a0(null);
                if (aVarA0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                F fA = F.a(c5148u.f54804d, c5148u.f54805e);
                C5144p c5144pY = c5148u.f54803c.Y(null);
                c5148u.f54807g = aVarA0.a(contextA, fA, c5144pY, c5148u.f54803c.b0());
                InterfaceC5674w.a aVarD0 = c5148u.f54803c.d0(null);
                if (aVarD0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                c5148u.f54808h = aVarD0.a(contextA, c5148u.f54807g.c(), c5148u.f54807g.b());
                E.c cVarG0 = c5148u.f54803c.g0(null);
                if (cVarG0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                c5148u.f54809i = cVarG0.a(contextA);
                if (executor instanceof ExecutorC5140l) {
                    ((ExecutorC5140l) executor).c(c5148u.f54807g);
                }
                c5148u.f54801a.b(c5148u.f54807g);
                CameraValidator.a(contextA, c5148u.f54801a, c5144pY);
                if (i10 > 1) {
                    c5148u.n(null);
                }
                c5148u.m();
                aVar.c(null);
                V1.a.b();
            } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e10) {
                g gVar = new g(j10, i10, e10);
                Z.c cVarE = c5148u.f54810j.e(gVar);
                c5148u.n(gVar);
                if (!cVarE.d() || i10 >= Integer.MAX_VALUE) {
                    synchronized (c5148u.f54802b) {
                        c5148u.f54812l = a.INITIALIZING_ERROR;
                        if (cVarE.c()) {
                            c5148u.m();
                            aVar.c(null);
                        } else if (e10 instanceof CameraValidator.CameraIdListIncorrectException) {
                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator.CameraIdListIncorrectException) e10).a();
                            O.d("CameraX", str, e10);
                            aVar.f(new InitializationException(new CameraUnavailableException(3, str)));
                        } else if (e10 instanceof InitializationException) {
                            aVar.f(e10);
                        } else {
                            aVar.f(new InitializationException(e10));
                        }
                    }
                } else {
                    O.m("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e10);
                    p106i0.g.b(c5148u.f54805e, new Runnable() { // from class: u.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f54793a.k(executor, j10, i10 + 1, contextA, aVar);
                        }
                    }, "retry_token", cVarE.b());
                }
                V1.a.b();
            }
        } catch (Throwable th) {
            V1.a.b();
            throw th;
        }
    }

    public static /* synthetic */ Object b(C5148u c5148u, Context context, c.a aVar) {
        c5148u.k(c5148u.f54804d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    private static C5149v.b g(Context context) {
        ComponentCallbacks2 componentCallbacks2B = e.b(context);
        if (componentCallbacks2B instanceof C5149v.b) {
            return (C5149v.b) componentCallbacks2B;
        }
        try {
            Context contextA = e.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C5149v.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            O.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            O.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e10);
            return null;
        }
    }

    private static void j(Integer num) {
        synchronized (f54799o) {
            try {
                if (num == null) {
                    return;
                }
                h.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f54800p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final Executor executor, final long j10, final int i10, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: u.s
            @Override // java.lang.Runnable
            public final void run() {
                C5148u.a(this.f54787a, context, executor, i10, aVar, j10);
            }
        });
    }

    private f<Void> l(final Context context) {
        f<Void> fVarA;
        synchronized (this.f54802b) {
            h.j(this.f54812l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f54812l = a.INITIALIZING;
            fVarA = c.a(new c.InterfaceC0199c() { // from class: u.r
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(c.a aVar) {
                    return C5148u.b(this.f54785a, context, aVar);
                }
            });
        }
        return fVarA;
    }

    private void m() {
        synchronized (this.f54802b) {
            this.f54812l = a.INITIALIZED;
        }
    }

    private void n(Z.b bVar) {
        if (V1.a.c()) {
            V1.a.d("CX:CameraProvider-RetryStatus", bVar != null ? bVar.a() : -1);
        }
    }

    private static void o() {
        SparseArray<Integer> sparseArray = f54800p;
        if (sparseArray.size() == 0) {
            O.i();
            return;
        }
        if (sparseArray.get(3) != null) {
            O.j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            O.j(4);
        } else if (sparseArray.get(5) != null) {
            O.j(5);
        } else if (sparseArray.get(6) != null) {
            O.j(6);
        }
    }

    private static void p(Context context, h0 h0Var, p131k.a<Context, h0> aVar) {
        if (h0Var != null) {
            O.a("CameraX", "QuirkSettings from CameraXConfig: " + h0Var);
        } else {
            h0Var = aVar.apply(context);
            O.a("CameraX", "QuirkSettings from app metadata: " + h0Var);
        }
        if (h0Var == null) {
            h0Var = i0.f59992b;
            O.a("CameraX", "QuirkSettings by default: " + h0Var);
        }
        i0.b().d(h0Var);
    }

    public InterfaceC5674w d() {
        InterfaceC5674w interfaceC5674w = this.f54808h;
        if (interfaceC5674w != null) {
            return interfaceC5674w;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public InterfaceC5675x e() {
        InterfaceC5675x interfaceC5675x = this.f54807g;
        if (interfaceC5675x != null) {
            return interfaceC5675x;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public B f() {
        return this.f54801a;
    }

    public E h() {
        E e10 = this.f54809i;
        if (e10 != null) {
            return e10;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public f<Void> i() {
        return this.f54811k;
    }

    C5148u(Context context, C5149v.b bVar, p131k.a<Context, h0> aVar) {
        this.f54801a = new B();
        this.f54802b = new Object();
        this.f54812l = a.UNINITIALIZED;
        this.f54813m = n.p(null);
        if (bVar != null) {
            this.f54803c = bVar.getCameraXConfig();
        } else {
            C5149v.b bVarG = g(context);
            if (bVarG == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f54803c = bVarG.getCameraXConfig();
        }
        p(context, this.f54803c.e0(), aVar);
        Executor executorZ = this.f54803c.Z(null);
        Handler handlerF0 = this.f54803c.f0(null);
        this.f54804d = executorZ == null ? new ExecutorC5140l() : executorZ;
        if (handlerF0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f54806f = handlerThread;
            handlerThread.start();
            this.f54805e = p106i0.g.a(handlerThread.getLooper());
        } else {
            this.f54806f = null;
            this.f54805e = handlerF0;
        }
        Integer num = (Integer) this.f54803c.g(C5149v.f54826O, null);
        this.f54814n = num;
        j(num);
        this.f54810j = new Z.a(this.f54803c.c0()).a();
        this.f54811k = l(context);
    }
}
