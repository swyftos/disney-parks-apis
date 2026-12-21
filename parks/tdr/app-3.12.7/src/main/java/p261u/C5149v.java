package p261u;

import B.k;
import android.os.Handler;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p300x.InterfaceC5674w;
import p300x.InterfaceC5675x;
import p300x.h0;

/* JADX INFO: renamed from: u.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C5149v implements k<C5148u> {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<InterfaceC5675x.a> f54821J = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC5675x.a.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<InterfaceC5674w.a> f54822K = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC5674w.a.class);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<E.c> f54823L = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", E.c.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Executor> f54824M = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Handler> f54825N = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Integer> f54826O = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<C5144p> f54827P = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.availableCamerasLimiter", C5144p.class);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Long> f54828Q = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Z> f54829R = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", Z.class);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<h0> f54830S = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.quirksSettings", h0.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f54831I;

    /* JADX INFO: renamed from: u.v$a */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f54832a;

        public a() {
            this(s.b0());
        }

        private r b() {
            return this.f54832a;
        }

        public C5149v a() {
            return new C5149v(t.a0(this.f54832a));
        }

        public a c(InterfaceC5675x.a aVar) {
            b().r(C5149v.f54821J, aVar);
            return this;
        }

        public a d(InterfaceC5674w.a aVar) {
            b().r(C5149v.f54822K, aVar);
            return this;
        }

        public a e(Class<C5148u> cls) {
            b().r(k.f429c, cls);
            if (b().g(k.f428b, null) == null) {
                f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a f(String str) {
            b().r(k.f428b, str);
            return this;
        }

        public a g(E.c cVar) {
            b().r(C5149v.f54823L, cVar);
            return this;
        }

        private a(s sVar) {
            this.f54832a = sVar;
            Class cls = (Class) sVar.g(k.f429c, null);
            if (cls == null || cls.equals(C5148u.class)) {
                e(C5148u.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: u.v$b */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        C5149v getCameraXConfig();
    }

    C5149v(t tVar) {
        this.f54831I = tVar;
    }

    public C5144p Y(C5144p c5144p) {
        return (C5144p) this.f54831I.g(f54827P, c5144p);
    }

    public Executor Z(Executor executor) {
        return (Executor) this.f54831I.g(f54824M, executor);
    }

    public InterfaceC5675x.a a0(InterfaceC5675x.a aVar) {
        return (InterfaceC5675x.a) this.f54831I.g(f54821J, aVar);
    }

    public long b0() {
        return ((Long) this.f54831I.g(f54828Q, -1L)).longValue();
    }

    public Z c0() {
        Z z10 = (Z) this.f54831I.g(f54829R, Z.f54650b);
        Objects.requireNonNull(z10);
        return z10;
    }

    public InterfaceC5674w.a d0(InterfaceC5674w.a aVar) {
        return (InterfaceC5674w.a) this.f54831I.g(f54822K, aVar);
    }

    public h0 e0() {
        return (h0) this.f54831I.g(f54830S, null);
    }

    public Handler f0(Handler handler) {
        return (Handler) this.f54831I.g(f54825N, handler);
    }

    public E.c g0(E.c cVar) {
        return (E.c) this.f54831I.g(f54823L, cVar);
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.f54831I;
    }
}
