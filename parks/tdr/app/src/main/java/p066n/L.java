package p066n;

import A.n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.AbstractC0799a;
import androidx.camera.core.impl.C;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p070o.q;
import p098u.AbstractC1396q;
import p098u.O;
import p098u.X;
import p098u.o0;
import p112x.C1460v;
import p112x.E;
import p112x.InterfaceC1463y;
import p112x.InterfaceC1464z;
import p112x.T;
import p112x.Y;
import p112x.c0;
import p112x.q0;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class L implements InterfaceC1464z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C1282w1 f18424A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1229e1 f18425B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final H1.b f18426C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Set<String> f18427D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private androidx.camera.core.impl.f f18428E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final Object f18429F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private q0 f18430G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f18431H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C1235g1 f18432I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p070o.k f18433J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final p074p.g f18434V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final G1 f18435W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final h f18436X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f18437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f18438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f18439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f18440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile i f18441e = i.INITIALIZED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Y<InterfaceC1464z.a> f18442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final P0 f18443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1271t f18444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f18445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final S f18446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    CameraDevice f18447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f18448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    InterfaceC1220b1 f18449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final AtomicInteger f18450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f18451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Map<InterfaceC1220b1, com.google.common.util.concurrent.f<Void>> f18452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f18453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final e f18454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final f f18455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final p103v.a f18456t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final E f18457u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f18458v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f18459w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f18460x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f18461y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f18462z;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class a implements InterfaceC1224d {
        a() {
        }

        @Override // p066n.InterfaceC1224d
        public CamcorderProfile a(int i5, int i6) {
            return CamcorderProfile.get(i5, i6);
        }

        @Override // p066n.InterfaceC1224d
        public boolean b(int i5, int i6) {
            return CamcorderProfile.hasProfile(i5, i6);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f18464a;

        b(androidx.concurrent.futures.c.a aVar) {
            this.f18464a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera closed");
            this.f18464a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera disconnected");
            this.f18464a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i5) {
            L.this.U("openCameraConfigAndClose camera error " + i5);
            this.f18464a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera opened");
            com.google.common.util.concurrent.f fVarR = L.this.R(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            fVarR.b(new Runnable() { // from class: n.M
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, L.this.f18439c);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class d implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1220b1 f18468a;

        d(InterfaceC1220b1 interfaceC1220b1) {
            this.f18468a = interfaceC1220b1;
        }

        @Override // A.c
        public void a(Throwable th) {
            if (th instanceof DeferrableSurface.SurfaceClosedException) {
                w wVarW = L.this.W(((DeferrableSurface.SurfaceClosedException) th).a());
                if (wVarW != null) {
                    L.this.n0(wVarW);
                    return;
                }
                return;
            }
            if (th instanceof CancellationException) {
                L.this.U("Unable to configure camera cancelled");
                return;
            }
            i iVar = L.this.f18441e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                L.this.t0(iVar2, AbstractC1396q.a.b(4, th));
            }
            O.d("Camera2CameraImpl", "Unable to configure camera " + L.this, th);
            L l5 = L.this;
            if (l5.f18449m == this.f18468a) {
                l5.q0(false);
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            if (L.this.f18456t.b() == 2 && L.this.f18441e == i.OPENED) {
                L.this.s0(i.CONFIGURED);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class e extends CameraManager.AvailabilityCallback implements E.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f18471b = true;

        e(String str) {
            this.f18470a = str;
        }

        @Override // x.E.c
        public void a() {
            if (L.this.f18441e == i.PENDING_OPEN) {
                L.this.B0(false);
            }
        }

        boolean b() {
            return this.f18471b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f18470a.equals(str)) {
                this.f18471b = true;
                if (L.this.f18441e == i.PENDING_OPEN) {
                    L.this.B0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f18470a.equals(str)) {
                this.f18471b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class f implements E.b {
        f() {
        }

        @Override // x.E.b
        public void a() {
            if (L.this.f18441e == i.OPENED) {
                L.this.l0();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class g implements CameraControlInternal.c {
        g() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void a() {
            L.this.C0();
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void b(List<androidx.camera.core.impl.i> list) {
            L.this.v0((List) p062m0.h.g(list));
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f18491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f18492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f18493c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ScheduledFuture<?> f18494d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f18495e;

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f18497a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f18498b = -1;

            a(long j5) {
                this.f18497a = j5;
            }

            boolean a() {
                if (b() < d()) {
                    return true;
                }
                e();
                return false;
            }

            long b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f18498b == -1) {
                    this.f18498b = jUptimeMillis;
                }
                return jUptimeMillis - this.f18498b;
            }

            int c() {
                if (!j.this.f()) {
                    return 700;
                }
                long jB = b();
                if (jB <= 120000) {
                    return 1000;
                }
                return jB <= 300000 ? 2000 : 4000;
            }

            int d() {
                if (j.this.f()) {
                    long j5 = this.f18497a;
                    if (j5 > 0) {
                        return Math.min((int) j5, 1800000);
                    }
                    return 1800000;
                }
                long j6 = this.f18497a;
                if (j6 > 0) {
                    return Math.min((int) j6, 10000);
                }
                return 10000;
            }

            void e() {
                this.f18498b = -1L;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Executor f18500a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f18501b = false;

            b(Executor executor) {
                this.f18500a = executor;
            }

            public static /* synthetic */ void a(b bVar) {
                if (bVar.f18501b) {
                    return;
                }
                p062m0.h.i(L.this.f18441e == i.REOPENING || L.this.f18441e == i.REOPENING_QUIRK);
                if (j.this.f()) {
                    L.this.A0(true);
                } else {
                    L.this.B0(true);
                }
            }

            void b() {
                this.f18501b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f18500a.execute(new Runnable() { // from class: n.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        L.j.b.a(this.f18530a);
                    }
                });
            }
        }

        j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j5) {
            this.f18491a = executor;
            this.f18492b = scheduledExecutorService;
            this.f18495e = new a(j5);
        }

        private void b(CameraDevice cameraDevice, int i5) {
            p062m0.h.j(L.this.f18441e == i.OPENING || L.this.f18441e == i.OPENED || L.this.f18441e == i.CONFIGURED || L.this.f18441e == i.REOPENING || L.this.f18441e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + L.this.f18441e);
            if (i5 == 1 || i5 == 2 || i5 == 4) {
                O.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), L.a0(i5)));
                c(i5);
                return;
            }
            O.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + L.a0(i5) + " closing camera.");
            L.this.t0(i.CLOSING, AbstractC1396q.a.a(i5 == 3 ? 5 : 6));
            L.this.P(false);
        }

        private void c(int i5) {
            int i6 = 1;
            p062m0.h.j(L.this.f18448l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i5 == 1) {
                i6 = 2;
            } else if (i5 != 2) {
                i6 = 3;
            }
            L.this.t0(i.REOPENING, AbstractC1396q.a.a(i6));
            L.this.P(false);
        }

        boolean a() {
            if (this.f18494d == null) {
                return false;
            }
            L.this.U("Cancelling scheduled re-open: " + this.f18493c);
            this.f18493c.b();
            this.f18493c = null;
            this.f18494d.cancel(false);
            this.f18494d = null;
            return true;
        }

        void d() {
            this.f18495e.e();
        }

        void e() {
            p062m0.h.i(this.f18493c == null);
            p062m0.h.i(this.f18494d == null);
            if (!this.f18495e.a()) {
                O.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f18495e.d() + "ms without success.");
                L.this.u0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f18493c = new b(this.f18491a);
            L.this.U("Attempting camera re-open in " + this.f18495e.c() + "ms: " + this.f18493c + " activeResuming = " + L.this.f18431H);
            this.f18494d = this.f18492b.schedule(this.f18493c, (long) this.f18495e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            L l5 = L.this;
            if (!l5.f18431H) {
                return false;
            }
            int i5 = l5.f18448l;
            return i5 == 1 || i5 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onClosed()");
            p062m0.h.j(L.this.f18447k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = L.this.f18441e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p062m0.h.i(L.this.e0());
                L.this.S();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                throw new IllegalStateException("Camera closed while in state: " + L.this.f18441e);
            }
            L l5 = L.this;
            if (l5.f18448l == 0) {
                l5.B0(false);
                return;
            }
            l5.U("Camera closed due to error: " + L.a0(L.this.f18448l));
            e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i5) {
            L l5 = L.this;
            l5.f18447k = cameraDevice;
            l5.f18448l = i5;
            l5.f18436X.b();
            int iOrdinal = L.this.f18441e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case 5:
                    case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                    case 9:
                        O.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), L.a0(i5), L.this.f18441e.name()));
                        b(cameraDevice, i5);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + L.this.f18441e);
                }
            }
            O.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), L.a0(i5), L.this.f18441e.name()));
            L.this.P(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onOpened()");
            L l5 = L.this;
            l5.f18447k = cameraDevice;
            l5.f18448l = 0;
            d();
            int iOrdinal = L.this.f18441e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p062m0.h.i(L.this.e0());
                L.this.f18447k.close();
                L.this.f18447k = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + L.this.f18441e);
                }
                L.this.s0(i.OPENED);
                E e5 = L.this.f18457u;
                String id = cameraDevice.getId();
                L l6 = L.this;
                if (e5.j(id, l6.f18456t.a(l6.f18447k.getId()))) {
                    L.this.l0();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    static abstract class k {
        k() {
        }

        static k a(String str, Class<?> cls, w wVar, D<?> d5, Size size, x xVar, List<androidx.camera.core.impl.E.b> list) {
            return new C1218b(str, cls, wVar, d5, size, xVar, list);
        }

        static k b(o0 o0Var, boolean z4) {
            return a(L.c0(o0Var), o0Var.getClass(), z4 ? o0Var.w() : o0Var.u(), o0Var.j(), o0Var.f(), o0Var.e(), L.Z(o0Var));
        }

        abstract List<androidx.camera.core.impl.E.b> c();

        abstract w d();

        abstract x e();

        abstract Size f();

        abstract D<?> g();

        abstract String h();

        abstract Class<?> i();
    }

    L(Context context, q qVar, String str, S s5, p103v.a aVar, E e5, Executor executor, Handler handler, C1235g1 c1235g1, long j5) throws CameraUnavailableException {
        Y<InterfaceC1464z.a> y4 = new Y<>();
        this.f18442f = y4;
        this.f18448l = 0;
        this.f18450n = new AtomicInteger(0);
        this.f18452p = new LinkedHashMap();
        this.f18453q = 0;
        this.f18460x = false;
        this.f18461y = false;
        this.f18462z = true;
        this.f18427D = new HashSet();
        this.f18428E = C1460v.a();
        this.f18429F = new Object();
        this.f18431H = false;
        this.f18436X = new h(this, null);
        this.f18438b = qVar;
        this.f18456t = aVar;
        this.f18457u = e5;
        ScheduledExecutorService scheduledExecutorServiceE = p122z.a.e(handler);
        this.f18440d = scheduledExecutorServiceE;
        Executor executorF = p122z.a.f(executor);
        this.f18439c = executorF;
        this.f18445i = new j(executorF, scheduledExecutorServiceE, j5);
        this.f18437a = new C(str);
        y4.e(InterfaceC1464z.a.CLOSED);
        P0 p5 = new P0(e5);
        this.f18443g = p5;
        C1229e1 c1229e1 = new C1229e1(executorF);
        this.f18425B = c1229e1;
        this.f18432I = c1235g1;
        try {
            p070o.k kVarC = qVar.c(str);
            this.f18433J = kVarC;
            C1271t c1271t = new C1271t(kVarC, scheduledExecutorServiceE, executorF, new g(), s5.f());
            this.f18444h = c1271t;
            this.f18446j = s5;
            s5.q(c1271t);
            s5.t(p5.a());
            this.f18434V = p074p.g.a(kVarC);
            this.f18449m = g0();
            this.f18426C = new H1.b(executorF, scheduledExecutorServiceE, handler, c1229e1, s5.f(), androidx.camera.camera2.internal.compat.quirk.b.c());
            this.f18458v = s5.f().a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f18459w = s5.f().a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f18454r = eVar;
            f fVar = new f();
            this.f18455s = fVar;
            e5.g(this, executorF, fVar, eVar);
            qVar.g(executorF, eVar);
            this.f18435W = new G1(context, str, qVar, new a());
        } catch (CameraAccessExceptionCompat e6) {
            throw Q0.a(e6);
        }
    }

    public static /* synthetic */ void B(L l5) {
        if (l5.d0()) {
            l5.r0(b0(l5.f18424A), l5.f18424A.h(), l5.f18424A.i(), null, Collections.singletonList(androidx.camera.core.impl.E.b.METERING_REPEATING));
        }
    }

    public static /* synthetic */ void C(L l5, androidx.concurrent.futures.c.a aVar) {
        C1282w1 c1282w1 = l5.f18424A;
        if (c1282w1 == null) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.valueOf(l5.f18437a.o(b0(c1282w1))));
        }
    }

    public static /* synthetic */ void D(L l5, String str, w wVar, D d5, x xVar, List list) {
        l5.getClass();
        l5.U("Use case " + str + " ACTIVE");
        l5.f18437a.q(str, wVar, d5, xVar, list);
        l5.f18437a.u(str, wVar, d5, xVar, list);
        l5.C0();
    }

    private void D0() {
        Iterator<D<?>> it = this.f18437a.i().iterator();
        boolean zM = false;
        while (it.hasNext()) {
            zM |= it.next().M(false);
        }
        this.f18444h.X(zM);
    }

    public static /* synthetic */ void E(L l5, String str, w wVar, D d5, x xVar, List list) {
        l5.getClass();
        l5.U("Use case " + str + " RESET");
        l5.f18437a.u(str, wVar, d5, xVar, list);
        l5.N();
        l5.q0(false);
        l5.C0();
        if (l5.f18441e == i.OPENED) {
            l5.l0();
        }
    }

    public static /* synthetic */ void F(L l5, List list) {
        l5.getClass();
        try {
            l5.y0(list);
        } finally {
            l5.f18444h.w();
        }
    }

    private void M() {
        C1282w1 c1282w1 = this.f18424A;
        if (c1282w1 != null) {
            String strB0 = b0(c1282w1);
            C c5 = this.f18437a;
            w wVarH = this.f18424A.h();
            D<?> dI = this.f18424A.i();
            androidx.camera.core.impl.E.b bVar = androidx.camera.core.impl.E.b.METERING_REPEATING;
            c5.r(strB0, wVarH, dI, null, Collections.singletonList(bVar));
            this.f18437a.q(strB0, this.f18424A.h(), this.f18424A.i(), null, Collections.singletonList(bVar));
        }
    }

    private void N() {
        w wVarC = this.f18437a.g().c();
        androidx.camera.core.impl.i iVarK = wVarC.k();
        int size = iVarK.i().size();
        int size2 = wVarC.o().size();
        if (wVarC.o().isEmpty()) {
            return;
        }
        if (iVarK.i().isEmpty()) {
            if (this.f18424A == null) {
                this.f18424A = new C1282w1(this.f18446j.n(), this.f18432I, new C1282w1.c() { // from class: n.B
                    @Override // p066n.C1282w1.c
                    public final void a() {
                        L.B(this.f18307a);
                    }
                });
            }
            if (f0()) {
                M();
                return;
            } else {
                O.c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                return;
            }
        }
        if (size2 == 1 && size == 1) {
            p0();
            return;
        }
        if (size >= 2) {
            p0();
            return;
        }
        if (this.f18424A != null && !f0()) {
            p0();
            return;
        }
        O.a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
    }

    private boolean O(androidx.camera.core.impl.i.a aVar) {
        if (!aVar.m().isEmpty()) {
            O.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<w> it = this.f18437a.f().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.i iVarK = it.next().k();
            List<DeferrableSurface> listI = iVarK.i();
            if (!listI.isEmpty()) {
                if (iVarK.h() != 0) {
                    aVar.t(iVarK.h());
                }
                if (iVarK.l() != 0) {
                    aVar.w(iVarK.l());
                }
                Iterator<DeferrableSurface> it2 = listI.iterator();
                while (it2.hasNext()) {
                    aVar.f(it2.next());
                }
            }
        }
        if (!aVar.m().isEmpty()) {
            return true;
        }
        O.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    private void Q() {
        U("Closing camera.");
        boolean z4 = true;
        switch (this.f18441e.ordinal()) {
            case 3:
                p062m0.h.i(this.f18447k == null);
                s0(i.INITIALIZED);
                break;
            case 4:
            default:
                U("close() ignored due to being in state: " + this.f18441e);
                break;
            case 5:
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!this.f18445i.a() && !this.f18436X.c()) {
                    z4 = false;
                }
                this.f18436X.a();
                s0(i.CLOSING);
                if (z4) {
                    p062m0.h.i(e0());
                    S();
                }
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                s0(i.CLOSING);
                P(false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.f<Void> R(CameraDevice cameraDevice) {
        final C1217a1 c1217a1 = new C1217a1(this.f18434V);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final T t5 = new T(surface);
        t5.k().b(new Runnable() { // from class: n.C
            @Override // java.lang.Runnable
            public final void run() {
                L.u(surface, surfaceTexture);
            }
        }, p122z.a.a());
        w.b bVar = new w.b();
        bVar.h(t5);
        bVar.w(1);
        U("Start configAndClose.");
        return A.d.a(n.z(c1217a1.i(bVar.o(), cameraDevice, this.f18426C.a()))).f(new A.a() { // from class: n.D
            @Override // A.a
            public final f apply(Object obj) {
                return L.z(c1217a1, t5, (Void) obj);
            }
        }, this.f18439c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        p062m0.h.i(this.f18441e == i.RELEASING || this.f18441e == i.CLOSING);
        p062m0.h.i(this.f18452p.isEmpty());
        if (!this.f18460x) {
            X();
            return;
        }
        if (this.f18461y) {
            U("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f18454r.b()) {
            this.f18460x = false;
            X();
            U("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            U("Open camera to configAndClose");
            com.google.common.util.concurrent.f<Void> fVarJ0 = j0();
            this.f18461y = true;
            fVarJ0.b(new Runnable() { // from class: n.F
                @Override // java.lang.Runnable
                public final void run() {
                    L.t(this.f18347a);
                }
            }, this.f18439c);
        }
    }

    private CameraDevice.StateCallback T() {
        ArrayList arrayList = new ArrayList(this.f18437a.g().c().c());
        arrayList.add(this.f18425B.c());
        arrayList.add(this.f18445i);
        return M0.a(arrayList);
    }

    private void V(String str, Throwable th) {
        O.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    private int Y() {
        synchronized (this.f18429F) {
            try {
                return this.f18456t.b() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static List<androidx.camera.core.impl.E.b> Z(o0 o0Var) {
        if (o0Var.g() == null) {
            return null;
        }
        return K.e.g0(o0Var);
    }

    static String a0(int i5) {
        if (i5 == 0) {
            return "ERROR_NONE";
        }
        if (i5 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i5 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i5 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i5 != 4) {
            return i5 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    static String b0(C1282w1 c1282w1) {
        return c1282w1.f() + c1282w1.hashCode();
    }

    static String c0(o0 o0Var) {
        return o0Var.o() + o0Var.hashCode();
    }

    private boolean f0() {
        ArrayList arrayList = new ArrayList();
        int iY = Y();
        for (C.b bVar : this.f18437a.j()) {
            if (bVar.c() == null || bVar.c().get(0) != androidx.camera.core.impl.E.b.METERING_REPEATING) {
                if (bVar.e() == null || bVar.c() == null) {
                    O.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                w wVarD = bVar.d();
                D<?> dF = bVar.f();
                for (DeferrableSurface deferrableSurface : wVarD.o()) {
                    arrayList.add(AbstractC0799a.a(this.f18435W.M(iY, dF.n(), deferrableSurface.h()), dF.n(), deferrableSurface.h(), bVar.e().b(), bVar.c(), bVar.e().d(), dF.z(null)));
                }
            }
        }
        p062m0.h.g(this.f18424A);
        HashMap map = new HashMap();
        map.put(this.f18424A.i(), Collections.singletonList(this.f18424A.e()));
        try {
            this.f18435W.A(iY, arrayList, map, false, false);
            U("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e5) {
            V("Surface combination with metering repeating  not supported!", e5);
            return false;
        }
    }

    private InterfaceC1220b1 g0() {
        synchronized (this.f18429F) {
            try {
                if (this.f18430G == null) {
                    return new C1217a1(this.f18434V, this.f18446j.f());
                }
                return new C1(this.f18430G, this.f18446j, this.f18434V, this.f18439c, this.f18440d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h0(List<o0> list) {
        for (o0 o0Var : list) {
            String strC0 = c0(o0Var);
            if (!this.f18427D.contains(strC0)) {
                this.f18427D.add(strC0);
                o0Var.L();
                o0Var.J();
            }
        }
    }

    private void i0(List<o0> list) {
        for (o0 o0Var : list) {
            String strC0 = c0(o0Var);
            if (this.f18427D.contains(strC0)) {
                o0Var.M();
                this.f18427D.remove(strC0);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private com.google.common.util.concurrent.f<Void> j0() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.A
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return L.r(this.f18303a, aVar);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    private void k0(boolean z4) {
        if (!z4) {
            this.f18445i.d();
        }
        this.f18445i.a();
        this.f18436X.a();
        U("Opening camera.");
        s0(i.OPENING);
        try {
            this.f18438b.f(this.f18446j.b(), this.f18439c, T());
        } catch (CameraAccessExceptionCompat e5) {
            U("Unable to open camera due to " + e5.getMessage());
            if (e5.c() != 10001) {
                this.f18436X.d();
            } else {
                t0(i.INITIALIZED, AbstractC1396q.a.b(7, e5));
            }
        } catch (SecurityException e6) {
            U("Unable to open camera due to " + e6.getMessage());
            s0(i.REOPENING);
            this.f18445i.e();
        }
    }

    private void m0() {
        int iOrdinal = this.f18441e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            A0(false);
            return;
        }
        if (iOrdinal != 4) {
            U("open() ignored due to being in state: " + this.f18441e);
            return;
        }
        s0(i.REOPENING);
        if (e0() || this.f18461y || this.f18448l != 0) {
            return;
        }
        p062m0.h.j(this.f18447k != null, "Camera Device should be open if session close is not complete");
        s0(i.OPENED);
        l0();
    }

    private void p0() {
        if (this.f18424A != null) {
            this.f18437a.s(this.f18424A.f() + this.f18424A.hashCode());
            this.f18437a.t(this.f18424A.f() + this.f18424A.hashCode());
            this.f18424A.c();
            this.f18424A = null;
        }
    }

    public static /* synthetic */ Object r(L l5, androidx.concurrent.futures.c.a aVar) {
        l5.getClass();
        try {
            ArrayList arrayList = new ArrayList(l5.f18437a.g().c().c());
            arrayList.add(l5.f18425B.c());
            arrayList.add(l5.new b(aVar));
            l5.f18438b.f(l5.f18446j.b(), l5.f18439c, M0.a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | SecurityException e5) {
            l5.V("Unable to open camera for configAndClose: " + e5.getMessage(), e5);
            aVar.f(e5);
            return "configAndCloseTask";
        }
    }

    private void r0(final String str, final w wVar, final D<?> d5, final x xVar, final List<androidx.camera.core.impl.E.b> list) {
        this.f18439c.execute(new Runnable() { // from class: n.y
            @Override // java.lang.Runnable
            public final void run() {
                L.E(this.f18907a, str, wVar, d5, xVar, list);
            }
        });
    }

    public static /* synthetic */ Object s(final L l5, final androidx.concurrent.futures.c.a aVar) {
        l5.getClass();
        try {
            l5.f18439c.execute(new Runnable() { // from class: n.E
                @Override // java.lang.Runnable
                public final void run() {
                    L.C(this.f18340a, aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    public static /* synthetic */ void t(L l5) {
        l5.f18461y = false;
        l5.f18460x = false;
        l5.U("OpenCameraConfigAndClose is done, state: " + l5.f18441e);
        int iOrdinal = l5.f18441e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            p062m0.h.i(l5.e0());
            l5.X();
            return;
        }
        if (iOrdinal != 6) {
            l5.U("OpenCameraConfigAndClose finished while in state: " + l5.f18441e);
            return;
        }
        if (l5.f18448l == 0) {
            l5.B0(false);
            return;
        }
        l5.U("OpenCameraConfigAndClose in error: " + a0(l5.f18448l));
        l5.f18445i.e();
    }

    public static /* synthetic */ void u(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void v(L l5, String str) {
        l5.getClass();
        l5.U("Use case " + str + " INACTIVE");
        l5.f18437a.t(str);
        l5.C0();
    }

    public static /* synthetic */ void w(L l5, boolean z4) {
        l5.f18431H = z4;
        if (z4 && l5.f18441e == i.PENDING_OPEN) {
            l5.A0(false);
        }
    }

    private Collection<k> w0(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<o0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.b(it.next(), this.f18462z));
        }
        return arrayList;
    }

    public static /* synthetic */ void x(L l5, String str, w wVar, D d5, x xVar, List list) {
        l5.getClass();
        l5.U("Use case " + str + " UPDATED");
        l5.f18437a.u(str, wVar, d5, xVar, list);
        l5.C0();
    }

    private void y0(Collection<k> collection) {
        Size sizeF;
        boolean zIsEmpty = this.f18437a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f18437a.o(kVar.h())) {
                this.f18437a.r(kVar.h(), kVar.d(), kVar.g(), kVar.e(), kVar.c());
                arrayList.add(kVar.h());
                if (kVar.i() == X.class && (sizeF = kVar.f()) != null) {
                    rational = new Rational(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        U("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.f18444h.U(true);
            this.f18444h.L();
        }
        N();
        D0();
        C0();
        q0(false);
        if (this.f18441e == i.OPENED) {
            l0();
        } else {
            m0();
        }
        if (rational != null) {
            this.f18444h.V(rational);
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f z(C1217a1 c1217a1, DeferrableSurface deferrableSurface, Void r5) {
        c1217a1.close();
        deferrableSurface.d();
        return c1217a1.d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z4 = false;
        for (k kVar : collection) {
            if (this.f18437a.o(kVar.h())) {
                this.f18437a.p(kVar.h());
                arrayList.add(kVar.h());
                if (kVar.i() == X.class) {
                    z4 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        U("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z4) {
            this.f18444h.V(null);
        }
        N();
        if (this.f18437a.i().isEmpty()) {
            this.f18444h.X(false);
        } else {
            D0();
        }
        if (this.f18437a.h().isEmpty()) {
            this.f18444h.w();
            q0(false);
            this.f18444h.U(false);
            this.f18449m = g0();
            Q();
            return;
        }
        C0();
        q0(false);
        if (this.f18441e == i.OPENED) {
            l0();
        }
    }

    void A0(boolean z4) {
        U("Attempting to force open the camera.");
        if (this.f18457u.i(this)) {
            k0(z4);
        } else {
            U("No cameras available. Waiting for available camera before opening camera.");
            s0(i.PENDING_OPEN);
        }
    }

    void B0(boolean z4) {
        U("Attempting to open the camera.");
        if (this.f18454r.b() && this.f18457u.i(this)) {
            k0(z4);
        } else {
            U("No cameras available. Waiting for available camera before opening camera.");
            s0(i.PENDING_OPEN);
        }
    }

    void C0() {
        w.h hVarE = this.f18437a.e();
        if (!hVarE.f()) {
            this.f18444h.T();
            this.f18449m.g(this.f18444h.B());
            return;
        }
        this.f18444h.W(hVarE.c().p());
        hVarE.b(this.f18444h.B());
        this.f18449m.g(hVarE.c());
    }

    void P(boolean z4) {
        p062m0.h.j(this.f18441e == i.CLOSING || this.f18441e == i.RELEASING || (this.f18441e == i.REOPENING && this.f18448l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f18441e + " (error: " + a0(this.f18448l) + ")");
        q0(z4);
        this.f18449m.c();
    }

    void U(String str) {
        V(str, null);
    }

    w W(DeferrableSurface deferrableSurface) {
        for (w wVar : this.f18437a.h()) {
            if (wVar.o().contains(deferrableSurface)) {
                return wVar;
            }
        }
        return null;
    }

    void X() {
        p062m0.h.i(this.f18441e == i.RELEASING || this.f18441e == i.CLOSING);
        p062m0.h.i(this.f18452p.isEmpty());
        this.f18447k = null;
        if (this.f18441e == i.CLOSING) {
            s0(i.INITIALIZED);
            return;
        }
        this.f18438b.h(this.f18454r);
        s0(i.RELEASED);
        androidx.concurrent.futures.c.a<Void> aVar = this.f18451o;
        if (aVar != null) {
            aVar.c(null);
            this.f18451o = null;
        }
    }

    @Override // u.o0.b
    public void c(o0 o0Var) {
        p062m0.h.g(o0Var);
        r0(c0(o0Var), this.f18462z ? o0Var.w() : o0Var.u(), o0Var.j(), o0Var.e(), Z(o0Var));
    }

    @Override // p112x.InterfaceC1464z
    public CameraControlInternal d() {
        return this.f18444h;
    }

    boolean d0() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.w
                @Override // androidx.concurrent.futures.c.InterfaceC0083c
                public final Object a(c.a aVar) {
                    return L.s(this.f18888a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e5) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e5);
        }
    }

    @Override // p112x.InterfaceC1464z
    public androidx.camera.core.impl.f e() {
        return this.f18428E;
    }

    boolean e0() {
        return this.f18452p.isEmpty();
    }

    @Override // p112x.InterfaceC1464z
    public void f(final boolean z4) {
        this.f18439c.execute(new Runnable() { // from class: n.z
            @Override // java.lang.Runnable
            public final void run() {
                L.w(this.f18918a, z4);
            }
        });
    }

    @Override // u.o0.b
    public void g(o0 o0Var) {
        p062m0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        final w wVarW = this.f18462z ? o0Var.w() : o0Var.u();
        final D<?> dJ = o0Var.j();
        final x xVarE = o0Var.e();
        final List<androidx.camera.core.impl.E.b> listZ = Z(o0Var);
        this.f18439c.execute(new Runnable() { // from class: n.J
            @Override // java.lang.Runnable
            public final void run() {
                L.D(this.f18409a, strC0, wVarW, dJ, xVarE, listZ);
            }
        });
    }

    @Override // u.o0.b
    public void h(o0 o0Var) {
        p062m0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        this.f18439c.execute(new Runnable() { // from class: n.I
            @Override // java.lang.Runnable
            public final void run() {
                L.v(this.f18404a, strC0);
            }
        });
    }

    @Override // p112x.InterfaceC1464z
    public void i(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f18444h.L();
        h0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(w0(arrayList));
        try {
            this.f18439c.execute(new Runnable() { // from class: n.G
                @Override // java.lang.Runnable
                public final void run() {
                    L.F(this.f18353a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e5) {
            V("Unable to attach use cases.", e5);
            this.f18444h.w();
        }
    }

    @Override // p112x.InterfaceC1464z
    public void j(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(w0(arrayList));
        i0(new ArrayList(arrayList));
        this.f18439c.execute(new Runnable() { // from class: n.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f18901a.z0(arrayList2);
            }
        });
    }

    @Override // p112x.InterfaceC1464z
    public InterfaceC1463y k() {
        return this.f18446j;
    }

    void l0() {
        p062m0.h.i(this.f18441e == i.OPENED);
        w.h hVarG = this.f18437a.g();
        if (!hVarG.f()) {
            U("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f18457u.j(this.f18447k.getId(), this.f18456t.a(this.f18447k.getId()))) {
            U("Unable to create capture session in camera operating mode = " + this.f18456t.b());
            return;
        }
        HashMap map = new HashMap();
        E1.m(this.f18437a.h(), this.f18437a.i(), map);
        this.f18449m.h(map);
        InterfaceC1220b1 interfaceC1220b1 = this.f18449m;
        n.j(interfaceC1220b1.i(hVarG.c(), (CameraDevice) p062m0.h.g(this.f18447k), this.f18426C.a()), new d(interfaceC1220b1), this.f18439c);
    }

    @Override // p112x.InterfaceC1464z
    public void m(androidx.camera.core.impl.f fVar) {
        if (fVar == null) {
            fVar = C1460v.a();
        }
        q0 q0VarA = fVar.A(null);
        this.f18428E = fVar;
        synchronized (this.f18429F) {
            this.f18430G = q0VarA;
        }
    }

    @Override // p112x.InterfaceC1464z
    public c0<InterfaceC1464z.a> n() {
        return this.f18442f;
    }

    void n0(final w wVar) {
        ScheduledExecutorService scheduledExecutorServiceD = p122z.a.d();
        final w.d dVarD = wVar.d();
        if (dVarD != null) {
            V("Posting surface closed", new Throwable());
            scheduledExecutorServiceD.execute(new Runnable() { // from class: n.K
                @Override // java.lang.Runnable
                public final void run() {
                    dVarD.a(wVar, w.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    @Override // u.o0.b
    public void o(o0 o0Var) {
        p062m0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        final w wVarW = this.f18462z ? o0Var.w() : o0Var.u();
        final D<?> dJ = o0Var.j();
        final x xVarE = o0Var.e();
        final List<androidx.camera.core.impl.E.b> listZ = Z(o0Var);
        this.f18439c.execute(new Runnable() { // from class: n.H
            @Override // java.lang.Runnable
            public final void run() {
                L.x(this.f18383a, strC0, wVarW, dJ, xVarE, listZ);
            }
        });
    }

    com.google.common.util.concurrent.f<Void> o0(InterfaceC1220b1 interfaceC1220b1, boolean z4) {
        interfaceC1220b1.close();
        com.google.common.util.concurrent.f<Void> fVarD = interfaceC1220b1.d(z4);
        U("Releasing session in state " + this.f18441e.name());
        this.f18452p.put(interfaceC1220b1, fVarD);
        n.j(fVarD, new c(interfaceC1220b1), p122z.a.a());
        return fVarD;
    }

    @Override // p112x.InterfaceC1464z
    public void q(boolean z4) {
        this.f18462z = z4;
    }

    void q0(boolean z4) {
        p062m0.h.i(this.f18449m != null);
        U("Resetting Capture Session");
        InterfaceC1220b1 interfaceC1220b1 = this.f18449m;
        w wVarF = interfaceC1220b1.f();
        List<androidx.camera.core.impl.i> listE = interfaceC1220b1.e();
        InterfaceC1220b1 interfaceC1220b1G0 = g0();
        this.f18449m = interfaceC1220b1G0;
        interfaceC1220b1G0.g(wVarF);
        this.f18449m.a(listE);
        if (this.f18441e.ordinal() != 8) {
            U("Skipping Capture Session state check due to current camera state: " + this.f18441e + " and previous session status: " + interfaceC1220b1.b());
        } else if (this.f18458v && interfaceC1220b1.b()) {
            U("Close camera before creating new session");
            s0(i.REOPENING_QUIRK);
        }
        if (this.f18459w && interfaceC1220b1.b()) {
            U("ConfigAndClose is required when close the camera.");
            this.f18460x = true;
        }
        o0(interfaceC1220b1, z4);
    }

    void s0(i iVar) {
        t0(iVar, null);
    }

    void t0(i iVar, AbstractC1396q.a aVar) {
        u0(iVar, aVar, true);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f18446j.b());
    }

    void u0(i iVar, AbstractC1396q.a aVar, boolean z4) {
        InterfaceC1464z.a aVar2;
        U("Transitioning camera internal state: " + this.f18441e + " --> " + iVar);
        x0(iVar, aVar);
        this.f18441e = iVar;
        switch (iVar.ordinal()) {
            case 0:
                aVar2 = InterfaceC1464z.a.RELEASED;
                break;
            case 1:
                aVar2 = InterfaceC1464z.a.RELEASING;
                break;
            case 2:
                aVar2 = InterfaceC1464z.a.CLOSED;
                break;
            case 3:
                aVar2 = InterfaceC1464z.a.PENDING_OPEN;
                break;
            case 4:
            case 5:
                aVar2 = InterfaceC1464z.a.CLOSING;
                break;
            case p123z0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p123z0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                aVar2 = InterfaceC1464z.a.OPENING;
                break;
            case p123z0.e.BYTES_FIELD_NUMBER /* 8 */:
                aVar2 = InterfaceC1464z.a.OPEN;
                break;
            case 9:
                aVar2 = InterfaceC1464z.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.f18457u.e(this, aVar2, z4);
        this.f18442f.e(aVar2);
        this.f18443g.c(aVar2, aVar);
    }

    void v0(List<androidx.camera.core.impl.i> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.i iVar : list) {
            androidx.camera.core.impl.i.a aVarK = androidx.camera.core.impl.i.a.k(iVar);
            if (iVar.k() == 5 && iVar.d() != null) {
                aVarK.o(iVar.d());
            }
            if (!iVar.i().isEmpty() || !iVar.n() || O(aVarK)) {
                arrayList.add(aVarK.h());
            }
        }
        U("Issue capture request");
        this.f18449m.a(arrayList);
    }

    void x0(i iVar, AbstractC1396q.a aVar) {
        if (W1.a.c()) {
            W1.a.d("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f18453q++;
            }
            if (this.f18453q > 0) {
                W1.a.d("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.d() : 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f18475a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ScheduledFuture<?> f18477a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f18478b = new AtomicBoolean(false);

            a() {
                this.f18477a = L.this.f18440d.schedule(new Runnable() { // from class: n.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18511a.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f18478b.getAndSet(true)) {
                    return;
                }
                L.this.f18439c.execute(new Runnable() { // from class: n.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f18528a.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (L.this.f18441e == i.OPENING) {
                    L.this.U("Camera onError timeout, reopen it.");
                    L.this.s0(i.REOPENING);
                    L.this.f18445i.e();
                } else {
                    L.this.U("Camera skip reopen at state: " + L.this.f18441e);
                }
            }

            public void c() {
                this.f18478b.set(true);
                this.f18477a.cancel(true);
            }

            public boolean f() {
                return this.f18478b.get();
            }
        }

        private h() {
            this.f18475a = null;
        }

        public void a() {
            a aVar = this.f18475a;
            if (aVar != null) {
                aVar.c();
            }
            this.f18475a = null;
        }

        public void b() {
            L.this.U("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f18475a;
            return (aVar == null || aVar.f()) ? false : true;
        }

        public void d() {
            if (L.this.f18441e != i.OPENING) {
                L.this.U("Don't need the onError timeout handler.");
                return;
            }
            L.this.U("Camera waiting for onError.");
            a();
            this.f18475a = new a();
        }

        /* synthetic */ h(L l5, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class c implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1220b1 f18466a;

        c(InterfaceC1220b1 interfaceC1220b1) {
            this.f18466a = interfaceC1220b1;
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r5) {
            L.this.f18452p.remove(this.f18466a);
            int iOrdinal = L.this.f18441e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || L.this.f18448l == 0)) {
                    return;
                } else {
                    L.this.U("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (L.this.e0()) {
                L l5 = L.this;
                if (l5.f18447k != null) {
                    l5.U("closing camera");
                    p070o.a.a(L.this.f18447k);
                    L.this.f18447k = null;
                }
            }
        }

        @Override // A.c
        public void a(Throwable th) {
        }
    }
}
