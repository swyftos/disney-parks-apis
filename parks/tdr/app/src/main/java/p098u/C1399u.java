package p098u;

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
import p062m0.h;
import p112x.B;
import p112x.F;
import p112x.InterfaceC1461w;
import p112x.InterfaceC1462x;
import p112x.h0;
import p112x.i0;
import p112x.j0;
import p117y.e;

/* JADX INFO: renamed from: u.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1399u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f20118o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final SparseArray<Integer> f20119p = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final B f20120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f20121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C1400v f20122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f20123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f20124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HandlerThread f20125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC1462x f20126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1461w f20127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private E f20128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Z f20129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f<Void> f20130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f20131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f<Void> f20132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f20133n;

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

    public C1399u(Context context, C1400v.b bVar) {
        this(context, bVar, new j0());
    }

    public static /* synthetic */ void a(final C1399u c1399u, Context context, final Executor executor, final int i5, final c.a aVar, final long j5) {
        c1399u.getClass();
        W1.a.a("CX:initAndRetryRecursively");
        final Context contextA = e.a(context);
        try {
            try {
                InterfaceC1462x.a aVarA0 = c1399u.f20122c.a0(null);
                if (aVarA0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                F fA = F.a(c1399u.f20123d, c1399u.f20124e);
                C1395p c1395pY = c1399u.f20122c.Y(null);
                c1399u.f20126g = aVarA0.a(contextA, fA, c1395pY, c1399u.f20122c.b0());
                InterfaceC1461w.a aVarD0 = c1399u.f20122c.d0(null);
                if (aVarD0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                c1399u.f20127h = aVarD0.a(contextA, c1399u.f20126g.c(), c1399u.f20126g.b());
                E.c cVarG0 = c1399u.f20122c.g0(null);
                if (cVarG0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                c1399u.f20128i = cVarG0.a(contextA);
                if (executor instanceof ExecutorC1391l) {
                    ((ExecutorC1391l) executor).c(c1399u.f20126g);
                }
                c1399u.f20120a.b(c1399u.f20126g);
                CameraValidator.a(contextA, c1399u.f20120a, c1395pY);
                if (i5 > 1) {
                    c1399u.n(null);
                }
                c1399u.m();
                aVar.c(null);
                W1.a.b();
            } catch (InitializationException | CameraValidator.CameraIdListIncorrectException | RuntimeException e5) {
                g gVar = new g(j5, i5, e5);
                Z.c cVarE = c1399u.f20129j.e(gVar);
                c1399u.n(gVar);
                if (!cVarE.d() || i5 >= Integer.MAX_VALUE) {
                    synchronized (c1399u.f20121b) {
                        c1399u.f20131l = a.INITIALIZING_ERROR;
                        if (cVarE.c()) {
                            c1399u.m();
                            aVar.c(null);
                        } else if (e5 instanceof CameraValidator.CameraIdListIncorrectException) {
                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator.CameraIdListIncorrectException) e5).a();
                            O.d("CameraX", str, e5);
                            aVar.f(new InitializationException(new CameraUnavailableException(3, str)));
                        } else if (e5 instanceof InitializationException) {
                            aVar.f(e5);
                        } else {
                            aVar.f(new InitializationException(e5));
                        }
                    }
                } else {
                    O.m("CameraX", "Retry init. Start time " + j5 + " current time " + SystemClock.elapsedRealtime(), e5);
                    p047j0.g.b(c1399u.f20124e, new Runnable() { // from class: u.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f20112a.k(executor, j5, i5 + 1, contextA, aVar);
                        }
                    }, "retry_token", cVarE.b());
                }
                W1.a.b();
            }
        } catch (Throwable th) {
            W1.a.b();
            throw th;
        }
    }

    public static /* synthetic */ Object b(C1399u c1399u, Context context, c.a aVar) {
        c1399u.k(c1399u.f20123d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    private static C1400v.b g(Context context) {
        ComponentCallbacks2 componentCallbacks2B = e.b(context);
        if (componentCallbacks2B instanceof C1400v.b) {
            return (C1400v.b) componentCallbacks2B;
        }
        try {
            Context contextA = e.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (C1400v.b) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            }
            O.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e5) {
            O.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e5);
            return null;
        }
    }

    private static void j(Integer num) {
        synchronized (f20118o) {
            try {
                if (num == null) {
                    return;
                }
                h.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f20119p;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                o();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final Executor executor, final long j5, final int i5, final Context context, final c.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: u.s
            @Override // java.lang.Runnable
            public final void run() {
                C1399u.a(this.f20106a, context, executor, i5, aVar, j5);
            }
        });
    }

    private f<Void> l(final Context context) {
        f<Void> fVarA;
        synchronized (this.f20121b) {
            h.j(this.f20131l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f20131l = a.INITIALIZING;
            fVarA = c.a(new c.InterfaceC0083c() { // from class: u.r
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return C1399u.b(this.f20104a, context, aVar);
                }
            });
        }
        return fVarA;
    }

    private void m() {
        synchronized (this.f20121b) {
            this.f20131l = a.INITIALIZED;
        }
    }

    private void n(Z.b bVar) {
        if (W1.a.c()) {
            W1.a.d("CX:CameraProvider-RetryStatus", bVar != null ? bVar.a() : -1);
        }
    }

    private static void o() {
        SparseArray<Integer> sparseArray = f20119p;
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

    private static void p(Context context, h0 h0Var, p051k.a<Context, h0> aVar) {
        if (h0Var != null) {
            O.a("CameraX", "QuirkSettings from CameraXConfig: " + h0Var);
        } else {
            h0Var = aVar.apply(context);
            O.a("CameraX", "QuirkSettings from app metadata: " + h0Var);
        }
        if (h0Var == null) {
            h0Var = i0.f21197b;
            O.a("CameraX", "QuirkSettings by default: " + h0Var);
        }
        i0.b().d(h0Var);
    }

    public InterfaceC1461w d() {
        InterfaceC1461w interfaceC1461w = this.f20127h;
        if (interfaceC1461w != null) {
            return interfaceC1461w;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public InterfaceC1462x e() {
        InterfaceC1462x interfaceC1462x = this.f20126g;
        if (interfaceC1462x != null) {
            return interfaceC1462x;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public B f() {
        return this.f20120a;
    }

    public E h() {
        E e5 = this.f20128i;
        if (e5 != null) {
            return e5;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    public f<Void> i() {
        return this.f20130k;
    }

    C1399u(Context context, C1400v.b bVar, p051k.a<Context, h0> aVar) {
        this.f20120a = new B();
        this.f20121b = new Object();
        this.f20131l = a.UNINITIALIZED;
        this.f20132m = n.p(null);
        if (bVar != null) {
            this.f20122c = bVar.getCameraXConfig();
        } else {
            C1400v.b bVarG = g(context);
            if (bVarG == null) {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
            this.f20122c = bVarG.getCameraXConfig();
        }
        p(context, this.f20122c.e0(), aVar);
        Executor executorZ = this.f20122c.Z(null);
        Handler handlerF0 = this.f20122c.f0(null);
        this.f20123d = executorZ == null ? new ExecutorC1391l() : executorZ;
        if (handlerF0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f20125f = handlerThread;
            handlerThread.start();
            this.f20124e = p047j0.g.a(handlerThread.getLooper());
        } else {
            this.f20125f = null;
            this.f20124e = handlerF0;
        }
        Integer num = (Integer) this.f20122c.g(C1400v.f20145O, null);
        this.f20133n = num;
        j(num);
        this.f20129j = new Z.a(this.f20122c.c0()).a();
        this.f20130k = l(context);
    }
}
