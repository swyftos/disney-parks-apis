package p098u;

import B.k;
import android.os.Handler;
import androidx.camera.core.impl.E;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p112x.InterfaceC1461w;
import p112x.InterfaceC1462x;
import p112x.h0;

/* JADX INFO: renamed from: u.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1400v implements k<C1399u> {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<InterfaceC1462x.a> f20140J = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraFactoryProvider", InterfaceC1462x.a.class);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<InterfaceC1461w.a> f20141K = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", InterfaceC1461w.a.class);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<E.c> f20142L = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", E.c.class);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Executor> f20143M = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Handler> f20144N = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Integer> f20145O = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<C1395p> f20146P = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.availableCamerasLimiter", C1395p.class);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Long> f20147Q = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<Z> f20148R = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", Z.class);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    static final androidx.camera.core.impl.k.a<h0> f20149S = androidx.camera.core.impl.k.a.a("camerax.core.appConfig.quirksSettings", h0.class);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final t f20150I;

    /* JADX INFO: renamed from: u.v$a */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f20151a;

        public a() {
            this(s.b0());
        }

        private r b() {
            return this.f20151a;
        }

        public C1400v a() {
            return new C1400v(t.a0(this.f20151a));
        }

        public a c(InterfaceC1462x.a aVar) {
            b().r(C1400v.f20140J, aVar);
            return this;
        }

        public a d(InterfaceC1461w.a aVar) {
            b().r(C1400v.f20141K, aVar);
            return this;
        }

        public a e(Class<C1399u> cls) {
            b().r(k.f155c, cls);
            if (b().g(k.f154b, null) == null) {
                f(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        public a f(String str) {
            b().r(k.f154b, str);
            return this;
        }

        public a g(E.c cVar) {
            b().r(C1400v.f20142L, cVar);
            return this;
        }

        private a(s sVar) {
            this.f20151a = sVar;
            Class cls = (Class) sVar.g(k.f155c, null);
            if (cls == null || cls.equals(C1399u.class)) {
                e(C1399u.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: renamed from: u.v$b */
    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        C1400v getCameraXConfig();
    }

    C1400v(t tVar) {
        this.f20150I = tVar;
    }

    public C1395p Y(C1395p c1395p) {
        return (C1395p) this.f20150I.g(f20146P, c1395p);
    }

    public Executor Z(Executor executor) {
        return (Executor) this.f20150I.g(f20143M, executor);
    }

    public InterfaceC1462x.a a0(InterfaceC1462x.a aVar) {
        return (InterfaceC1462x.a) this.f20150I.g(f20140J, aVar);
    }

    public long b0() {
        return ((Long) this.f20150I.g(f20147Q, -1L)).longValue();
    }

    public Z c0() {
        Z z4 = (Z) this.f20150I.g(f20148R, Z.f19969b);
        Objects.requireNonNull(z4);
        return z4;
    }

    public InterfaceC1461w.a d0(InterfaceC1461w.a aVar) {
        return (InterfaceC1461w.a) this.f20150I.g(f20141K, aVar);
    }

    public h0 e0() {
        return (h0) this.f20150I.g(f20149S, null);
    }

    public Handler f0(Handler handler) {
        return (Handler) this.f20150I.g(f20144N, handler);
    }

    public E.c g0(E.c cVar) {
        return (E.c) this.f20150I.g(f20142L, cVar);
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.f20150I;
    }
}
