package p171n;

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
import androidx.camera.core.impl.AbstractC2272a;
import androidx.camera.core.impl.C;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.D;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.x;
import androidx.concurrent.futures.c;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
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
import p183o.q;
import p261u.AbstractC5145q;
import p261u.O;
import p261u.X;
import p261u.o0;
import p300x.C5673v;
import p300x.E;
import p300x.InterfaceC5676y;
import p300x.InterfaceC5677z;
import p300x.T;
import p300x.Y;
import p300x.c0;
import p300x.q0;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class L implements InterfaceC5677z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private C4628w1 f48172A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C4575e1 f48173B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final H1.b f48174C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Set<String> f48175D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private androidx.camera.core.impl.f f48176E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    final Object f48177F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private q0 f48178G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    boolean f48179H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final C4581g1 f48180I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final p183o.k f48181J;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final p196p.g f48182V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final G1 f48183W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private final h f48184X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f48185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f48186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f48187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f48188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile i f48189e = i.INITIALIZED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Y<InterfaceC5677z.a> f48190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final P0 f48191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C4617t f48192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f48193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final S f48194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    CameraDevice f48195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f48196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    InterfaceC4566b1 f48197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final AtomicInteger f48198n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    androidx.concurrent.futures.c.a<Void> f48199o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Map<InterfaceC4566b1, com.google.common.util.concurrent.f<Void>> f48200p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f48201q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final e f48202r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final f f48203s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final p274v.a f48204t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final E f48205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f48206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f48207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f48208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f48209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f48210z;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class a implements InterfaceC4570d {
        a() {
        }

        @Override // p171n.InterfaceC4570d
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p171n.InterfaceC4570d
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.concurrent.futures.c.a f48212a;

        b(androidx.concurrent.futures.c.a aVar) {
            this.f48212a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera closed");
            this.f48212a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera disconnected");
            this.f48212a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            L.this.U("openCameraConfigAndClose camera error " + i10);
            this.f48212a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            L.this.U("openCameraConfigAndClose camera opened");
            com.google.common.util.concurrent.f fVarR = L.this.R(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            fVarR.i(new Runnable() { // from class: n.M
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, L.this.f48187c);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class d implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC4566b1 f48216a;

        d(InterfaceC4566b1 interfaceC4566b1) {
            this.f48216a = interfaceC4566b1;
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
            i iVar = L.this.f48189e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                L.this.t0(iVar2, AbstractC5145q.a.b(4, th));
            }
            O.d("Camera2CameraImpl", "Unable to configure camera " + L.this, th);
            L l10 = L.this;
            if (l10.f48197m == this.f48216a) {
                l10.q0(false);
            }
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            if (L.this.f48204t.b() == 2 && L.this.f48189e == i.OPENED) {
                L.this.s0(i.CONFIGURED);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class e extends CameraManager.AvailabilityCallback implements E.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f48218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f48219b = true;

        e(String str) {
            this.f48218a = str;
        }

        @Override // x.E.c
        public void a() {
            if (L.this.f48189e == i.PENDING_OPEN) {
                L.this.B0(false);
            }
        }

        boolean b() {
            return this.f48219b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(String str) {
            if (this.f48218a.equals(str)) {
                this.f48219b = true;
                if (L.this.f48189e == i.PENDING_OPEN) {
                    L.this.B0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(String str) {
            if (this.f48218a.equals(str)) {
                this.f48219b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class f implements E.b {
        f() {
        }

        @Override // x.E.b
        public void a() {
            if (L.this.f48189e == i.OPENED) {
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
            L.this.v0((List) p146l0.h.g(list));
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
        private final Executor f48239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f48240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f48241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ScheduledFuture<?> f48242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a f48243e;

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f48245a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f48246b = -1;

            a(long j10) {
                this.f48245a = j10;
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
                if (this.f48246b == -1) {
                    this.f48246b = jUptimeMillis;
                }
                return jUptimeMillis - this.f48246b;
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
                if (!j.this.f()) {
                    long j10 = this.f48245a;
                    return j10 > 0 ? Math.min((int) j10, ModuleDescriptor.MODULE_VERSION) : ModuleDescriptor.MODULE_VERSION;
                }
                long j11 = this.f48245a;
                if (j11 > 0) {
                    return Math.min((int) j11, 1800000);
                }
                return 1800000;
            }

            void e() {
                this.f48246b = -1L;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Executor f48248a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f48249b = false;

            b(Executor executor) {
                this.f48248a = executor;
            }

            public static /* synthetic */ void a(b bVar) {
                if (bVar.f48249b) {
                    return;
                }
                p146l0.h.i(L.this.f48189e == i.REOPENING || L.this.f48189e == i.REOPENING_QUIRK);
                if (j.this.f()) {
                    L.this.A0(true);
                } else {
                    L.this.B0(true);
                }
            }

            void b() {
                this.f48249b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f48248a.execute(new Runnable() { // from class: n.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        L.j.b.a(this.f48278a);
                    }
                });
            }
        }

        j(Executor executor, ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f48239a = executor;
            this.f48240b = scheduledExecutorService;
            this.f48243e = new a(j10);
        }

        private void b(CameraDevice cameraDevice, int i10) {
            p146l0.h.j(L.this.f48189e == i.OPENING || L.this.f48189e == i.OPENED || L.this.f48189e == i.CONFIGURED || L.this.f48189e == i.REOPENING || L.this.f48189e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + L.this.f48189e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                O.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), L.a0(i10)));
                c(i10);
                return;
            }
            O.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + L.a0(i10) + " closing camera.");
            L.this.t0(i.CLOSING, AbstractC5145q.a.a(i10 == 3 ? 5 : 6));
            L.this.P(false);
        }

        private void c(int i10) {
            int i11 = 1;
            p146l0.h.j(L.this.f48196l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            if (i10 == 1) {
                i11 = 2;
            } else if (i10 != 2) {
                i11 = 3;
            }
            L.this.t0(i.REOPENING, AbstractC5145q.a.a(i11));
            L.this.P(false);
        }

        boolean a() {
            if (this.f48242d == null) {
                return false;
            }
            L.this.U("Cancelling scheduled re-open: " + this.f48241c);
            this.f48241c.b();
            this.f48241c = null;
            this.f48242d.cancel(false);
            this.f48242d = null;
            return true;
        }

        void d() {
            this.f48243e.e();
        }

        void e() {
            p146l0.h.i(this.f48241c == null);
            p146l0.h.i(this.f48242d == null);
            if (!this.f48243e.a()) {
                O.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f48243e.d() + "ms without success.");
                L.this.u0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f48241c = new b(this.f48239a);
            L.this.U("Attempting camera re-open in " + this.f48243e.c() + "ms: " + this.f48241c + " activeResuming = " + L.this.f48179H);
            this.f48242d = this.f48240b.schedule(this.f48241c, (long) this.f48243e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            L l10 = L.this;
            if (!l10.f48179H) {
                return false;
            }
            int i10 = l10.f48196l;
            return i10 == 1 || i10 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onClosed()");
            p146l0.h.j(L.this.f48195k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = L.this.f48189e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p146l0.h.i(L.this.e0());
                L.this.S();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                throw new IllegalStateException("Camera closed while in state: " + L.this.f48189e);
            }
            L l10 = L.this;
            if (l10.f48196l == 0) {
                l10.B0(false);
                return;
            }
            l10.U("Camera closed due to error: " + L.a0(L.this.f48196l));
            e();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            L l10 = L.this;
            l10.f48195k = cameraDevice;
            l10.f48196l = i10;
            l10.f48184X.b();
            int iOrdinal = L.this.f48189e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case 5:
                    case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                    case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                    case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                    case 9:
                        O.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), L.a0(i10), L.this.f48189e.name()));
                        b(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + L.this.f48189e);
                }
            }
            O.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), L.a0(i10), L.this.f48189e.name()));
            L.this.P(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            L.this.U("CameraDevice.onOpened()");
            L l10 = L.this;
            l10.f48195k = cameraDevice;
            l10.f48196l = 0;
            d();
            int iOrdinal = L.this.f48189e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                p146l0.h.i(L.this.e0());
                L.this.f48195k.close();
                L.this.f48195k = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + L.this.f48189e);
                }
                L.this.s0(i.OPENED);
                E e10 = L.this.f48205u;
                String id = cameraDevice.getId();
                L l11 = L.this;
                if (e10.j(id, l11.f48204t.a(l11.f48195k.getId()))) {
                    L.this.l0();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    static abstract class k {
        k() {
        }

        static k a(String str, Class<?> cls, w wVar, D<?> d10, Size size, x xVar, List<androidx.camera.core.impl.E.b> list) {
            return new C4564b(str, cls, wVar, d10, size, xVar, list);
        }

        static k b(o0 o0Var, boolean z10) {
            return a(L.c0(o0Var), o0Var.getClass(), z10 ? o0Var.w() : o0Var.u(), o0Var.j(), o0Var.f(), o0Var.e(), L.Z(o0Var));
        }

        abstract List<androidx.camera.core.impl.E.b> c();

        abstract w d();

        abstract x e();

        abstract Size f();

        abstract D<?> g();

        abstract String h();

        abstract Class<?> i();
    }

    L(Context context, q qVar, String str, S s10, p274v.a aVar, E e10, Executor executor, Handler handler, C4581g1 c4581g1, long j10) throws CameraUnavailableException {
        Y<InterfaceC5677z.a> y10 = new Y<>();
        this.f48190f = y10;
        this.f48196l = 0;
        this.f48198n = new AtomicInteger(0);
        this.f48200p = new LinkedHashMap();
        this.f48201q = 0;
        this.f48208x = false;
        this.f48209y = false;
        this.f48210z = true;
        this.f48175D = new HashSet();
        this.f48176E = C5673v.a();
        this.f48177F = new Object();
        this.f48179H = false;
        this.f48184X = new h(this, null);
        this.f48186b = qVar;
        this.f48204t = aVar;
        this.f48205u = e10;
        ScheduledExecutorService scheduledExecutorServiceE = p326z.a.e(handler);
        this.f48188d = scheduledExecutorServiceE;
        Executor executorF = p326z.a.f(executor);
        this.f48187c = executorF;
        this.f48193i = new j(executorF, scheduledExecutorServiceE, j10);
        this.f48185a = new C(str);
        y10.e(InterfaceC5677z.a.CLOSED);
        P0 p10 = new P0(e10);
        this.f48191g = p10;
        C4575e1 c4575e1 = new C4575e1(executorF);
        this.f48173B = c4575e1;
        this.f48180I = c4581g1;
        try {
            p183o.k kVarC = qVar.c(str);
            this.f48181J = kVarC;
            C4617t c4617t = new C4617t(kVarC, scheduledExecutorServiceE, executorF, new g(), s10.f());
            this.f48192h = c4617t;
            this.f48194j = s10;
            s10.q(c4617t);
            s10.t(p10.a());
            this.f48182V = p196p.g.a(kVarC);
            this.f48197m = g0();
            this.f48174C = new H1.b(executorF, scheduledExecutorServiceE, handler, c4575e1, s10.f(), androidx.camera.camera2.internal.compat.quirk.b.c());
            this.f48206v = s10.f().a(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f48207w = s10.f().a(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f48202r = eVar;
            f fVar = new f();
            this.f48203s = fVar;
            e10.g(this, executorF, fVar, eVar);
            qVar.g(executorF, eVar);
            this.f48183W = new G1(context, str, qVar, new a());
        } catch (CameraAccessExceptionCompat e11) {
            throw Q0.a(e11);
        }
    }

    public static /* synthetic */ void B(L l10) {
        if (l10.d0()) {
            l10.r0(b0(l10.f48172A), l10.f48172A.h(), l10.f48172A.i(), null, Collections.singletonList(androidx.camera.core.impl.E.b.METERING_REPEATING));
        }
    }

    public static /* synthetic */ void C(L l10, androidx.concurrent.futures.c.a aVar) {
        C4628w1 c4628w1 = l10.f48172A;
        if (c4628w1 == null) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.valueOf(l10.f48185a.o(b0(c4628w1))));
        }
    }

    public static /* synthetic */ void D(L l10, String str, w wVar, D d10, x xVar, List list) {
        l10.getClass();
        l10.U("Use case " + str + " ACTIVE");
        l10.f48185a.q(str, wVar, d10, xVar, list);
        l10.f48185a.u(str, wVar, d10, xVar, list);
        l10.C0();
    }

    private void D0() {
        Iterator<D<?>> it = this.f48185a.i().iterator();
        boolean zM = false;
        while (it.hasNext()) {
            zM |= it.next().M(false);
        }
        this.f48192h.X(zM);
    }

    public static /* synthetic */ void E(L l10, String str, w wVar, D d10, x xVar, List list) {
        l10.getClass();
        l10.U("Use case " + str + " RESET");
        l10.f48185a.u(str, wVar, d10, xVar, list);
        l10.N();
        l10.q0(false);
        l10.C0();
        if (l10.f48189e == i.OPENED) {
            l10.l0();
        }
    }

    public static /* synthetic */ void F(L l10, List list) {
        l10.getClass();
        try {
            l10.y0(list);
        } finally {
            l10.f48192h.w();
        }
    }

    private void M() {
        C4628w1 c4628w1 = this.f48172A;
        if (c4628w1 != null) {
            String strB0 = b0(c4628w1);
            C c10 = this.f48185a;
            w wVarH = this.f48172A.h();
            D<?> dI = this.f48172A.i();
            androidx.camera.core.impl.E.b bVar = androidx.camera.core.impl.E.b.METERING_REPEATING;
            c10.r(strB0, wVarH, dI, null, Collections.singletonList(bVar));
            this.f48185a.q(strB0, this.f48172A.h(), this.f48172A.i(), null, Collections.singletonList(bVar));
        }
    }

    private void N() {
        w wVarC = this.f48185a.g().c();
        androidx.camera.core.impl.i iVarK = wVarC.k();
        int size = iVarK.i().size();
        int size2 = wVarC.o().size();
        if (wVarC.o().isEmpty()) {
            return;
        }
        if (iVarK.i().isEmpty()) {
            if (this.f48172A == null) {
                this.f48172A = new C4628w1(this.f48194j.n(), this.f48180I, new C4628w1.c() { // from class: n.B
                    @Override // p171n.C4628w1.c
                    public final void a() {
                        L.B(this.f48055a);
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
        if (this.f48172A != null && !f0()) {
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
        Iterator<w> it = this.f48185a.f().iterator();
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
        boolean z10 = true;
        switch (this.f48189e.ordinal()) {
            case 3:
                p146l0.h.i(this.f48195k == null);
                s0(i.INITIALIZED);
                break;
            case 4:
            default:
                U("close() ignored due to being in state: " + this.f48189e);
                break;
            case 5:
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!this.f48193i.a() && !this.f48184X.c()) {
                    z10 = false;
                }
                this.f48184X.a();
                s0(i.CLOSING);
                if (z10) {
                    p146l0.h.i(e0());
                    S();
                }
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
                s0(i.CLOSING);
                P(false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.common.util.concurrent.f<Void> R(CameraDevice cameraDevice) {
        final C4563a1 c4563a1 = new C4563a1(this.f48182V);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        final Surface surface = new Surface(surfaceTexture);
        final T t10 = new T(surface);
        t10.k().i(new Runnable() { // from class: n.C
            @Override // java.lang.Runnable
            public final void run() {
                L.u(surface, surfaceTexture);
            }
        }, p326z.a.a());
        w.b bVar = new w.b();
        bVar.h(t10);
        bVar.w(1);
        U("Start configAndClose.");
        return A.d.a(n.z(c4563a1.i(bVar.o(), cameraDevice, this.f48174C.a()))).e(new A.a() { // from class: n.D
            @Override // A.a
            public final f apply(Object obj) {
                return L.z(c4563a1, t10, (Void) obj);
            }
        }, this.f48187c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        p146l0.h.i(this.f48189e == i.RELEASING || this.f48189e == i.CLOSING);
        p146l0.h.i(this.f48200p.isEmpty());
        if (!this.f48208x) {
            X();
            return;
        }
        if (this.f48209y) {
            U("Ignored since configAndClose is processing");
            return;
        }
        if (!this.f48202r.b()) {
            this.f48208x = false;
            X();
            U("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            U("Open camera to configAndClose");
            com.google.common.util.concurrent.f<Void> fVarJ0 = j0();
            this.f48209y = true;
            fVarJ0.i(new Runnable() { // from class: n.F
                @Override // java.lang.Runnable
                public final void run() {
                    L.t(this.f48095a);
                }
            }, this.f48187c);
        }
    }

    private CameraDevice.StateCallback T() {
        ArrayList arrayList = new ArrayList(this.f48185a.g().c().c());
        arrayList.add(this.f48173B.c());
        arrayList.add(this.f48193i);
        return M0.a(arrayList);
    }

    private void V(String str, Throwable th) {
        O.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    private int Y() {
        synchronized (this.f48177F) {
            try {
                return this.f48204t.b() == 2 ? 1 : 0;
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

    static String a0(int i10) {
        if (i10 == 0) {
            return "ERROR_NONE";
        }
        if (i10 == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i10 == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i10 == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i10 != 4) {
            return i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    static String b0(C4628w1 c4628w1) {
        return c4628w1.f() + c4628w1.hashCode();
    }

    static String c0(o0 o0Var) {
        return o0Var.o() + o0Var.hashCode();
    }

    private boolean f0() {
        ArrayList arrayList = new ArrayList();
        int iY = Y();
        for (C.b bVar : this.f48185a.j()) {
            if (bVar.c() == null || bVar.c().get(0) != androidx.camera.core.impl.E.b.METERING_REPEATING) {
                if (bVar.e() == null || bVar.c() == null) {
                    O.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                w wVarD = bVar.d();
                D<?> dF = bVar.f();
                for (DeferrableSurface deferrableSurface : wVarD.o()) {
                    arrayList.add(AbstractC2272a.a(this.f48183W.M(iY, dF.n(), deferrableSurface.h()), dF.n(), deferrableSurface.h(), bVar.e().b(), bVar.c(), bVar.e().d(), dF.z(null)));
                }
            }
        }
        p146l0.h.g(this.f48172A);
        HashMap map = new HashMap();
        map.put(this.f48172A.i(), Collections.singletonList(this.f48172A.e()));
        try {
            this.f48183W.A(iY, arrayList, map, false, false);
            U("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e10) {
            V("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    private InterfaceC4566b1 g0() {
        synchronized (this.f48177F) {
            try {
                if (this.f48178G == null) {
                    return new C4563a1(this.f48182V, this.f48194j.f());
                }
                return new C1(this.f48178G, this.f48194j, this.f48182V, this.f48187c, this.f48188d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void h0(List<o0> list) {
        for (o0 o0Var : list) {
            String strC0 = c0(o0Var);
            if (!this.f48175D.contains(strC0)) {
                this.f48175D.add(strC0);
                o0Var.L();
                o0Var.J();
            }
        }
    }

    private void i0(List<o0> list) {
        for (o0 o0Var : list) {
            String strC0 = c0(o0Var);
            if (this.f48175D.contains(strC0)) {
                o0Var.M();
                this.f48175D.remove(strC0);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private com.google.common.util.concurrent.f<Void> j0() {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: n.A
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return L.r(this.f48051a, aVar);
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    private void k0(boolean z10) {
        if (!z10) {
            this.f48193i.d();
        }
        this.f48193i.a();
        this.f48184X.a();
        U("Opening camera.");
        s0(i.OPENING);
        try {
            this.f48186b.f(this.f48194j.b(), this.f48187c, T());
        } catch (CameraAccessExceptionCompat e10) {
            U("Unable to open camera due to " + e10.getMessage());
            if (e10.c() != 10001) {
                this.f48184X.d();
            } else {
                t0(i.INITIALIZED, AbstractC5145q.a.b(7, e10));
            }
        } catch (SecurityException e11) {
            U("Unable to open camera due to " + e11.getMessage());
            s0(i.REOPENING);
            this.f48193i.e();
        }
    }

    private void m0() {
        int iOrdinal = this.f48189e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            A0(false);
            return;
        }
        if (iOrdinal != 4) {
            U("open() ignored due to being in state: " + this.f48189e);
            return;
        }
        s0(i.REOPENING);
        if (e0() || this.f48209y || this.f48196l != 0) {
            return;
        }
        p146l0.h.j(this.f48195k != null, "Camera Device should be open if session close is not complete");
        s0(i.OPENED);
        l0();
    }

    private void p0() {
        if (this.f48172A != null) {
            this.f48185a.s(this.f48172A.f() + this.f48172A.hashCode());
            this.f48185a.t(this.f48172A.f() + this.f48172A.hashCode());
            this.f48172A.c();
            this.f48172A = null;
        }
    }

    public static /* synthetic */ Object r(L l10, androidx.concurrent.futures.c.a aVar) {
        l10.getClass();
        try {
            ArrayList arrayList = new ArrayList(l10.f48185a.g().c().c());
            arrayList.add(l10.f48173B.c());
            arrayList.add(l10.new b(aVar));
            l10.f48186b.f(l10.f48194j.b(), l10.f48187c, M0.a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | SecurityException e10) {
            l10.V("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.f(e10);
            return "configAndCloseTask";
        }
    }

    private void r0(final String str, final w wVar, final D<?> d10, final x xVar, final List<androidx.camera.core.impl.E.b> list) {
        this.f48187c.execute(new Runnable() { // from class: n.y
            @Override // java.lang.Runnable
            public final void run() {
                L.E(this.f48655a, str, wVar, d10, xVar, list);
            }
        });
    }

    public static /* synthetic */ Object s(final L l10, final androidx.concurrent.futures.c.a aVar) {
        l10.getClass();
        try {
            l10.f48187c.execute(new Runnable() { // from class: n.E
                @Override // java.lang.Runnable
                public final void run() {
                    L.C(this.f48088a, aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    public static /* synthetic */ void t(L l10) {
        l10.f48209y = false;
        l10.f48208x = false;
        l10.U("OpenCameraConfigAndClose is done, state: " + l10.f48189e);
        int iOrdinal = l10.f48189e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            p146l0.h.i(l10.e0());
            l10.X();
            return;
        }
        if (iOrdinal != 6) {
            l10.U("OpenCameraConfigAndClose finished while in state: " + l10.f48189e);
            return;
        }
        if (l10.f48196l == 0) {
            l10.B0(false);
            return;
        }
        l10.U("OpenCameraConfigAndClose in error: " + a0(l10.f48196l));
        l10.f48193i.e();
    }

    public static /* synthetic */ void u(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void v(L l10, String str) {
        l10.getClass();
        l10.U("Use case " + str + " INACTIVE");
        l10.f48185a.t(str);
        l10.C0();
    }

    public static /* synthetic */ void w(L l10, boolean z10) {
        l10.f48179H = z10;
        if (z10 && l10.f48189e == i.PENDING_OPEN) {
            l10.A0(false);
        }
    }

    private Collection<k> w0(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<o0> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.b(it.next(), this.f48210z));
        }
        return arrayList;
    }

    public static /* synthetic */ void x(L l10, String str, w wVar, D d10, x xVar, List list) {
        l10.getClass();
        l10.U("Use case " + str + " UPDATED");
        l10.f48185a.u(str, wVar, d10, xVar, list);
        l10.C0();
    }

    private void y0(Collection<k> collection) {
        Size sizeF;
        boolean zIsEmpty = this.f48185a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f48185a.o(kVar.h())) {
                this.f48185a.r(kVar.h(), kVar.d(), kVar.g(), kVar.e(), kVar.c());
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
            this.f48192h.U(true);
            this.f48192h.L();
        }
        N();
        D0();
        C0();
        q0(false);
        if (this.f48189e == i.OPENED) {
            l0();
        } else {
            m0();
        }
        if (rational != null) {
            this.f48192h.V(rational);
        }
    }

    public static /* synthetic */ com.google.common.util.concurrent.f z(C4563a1 c4563a1, DeferrableSurface deferrableSurface, Void r10) {
        c4563a1.close();
        deferrableSurface.d();
        return c4563a1.d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (k kVar : collection) {
            if (this.f48185a.o(kVar.h())) {
                this.f48185a.p(kVar.h());
                arrayList.add(kVar.h());
                if (kVar.i() == X.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        U("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z10) {
            this.f48192h.V(null);
        }
        N();
        if (this.f48185a.i().isEmpty()) {
            this.f48192h.X(false);
        } else {
            D0();
        }
        if (this.f48185a.h().isEmpty()) {
            this.f48192h.w();
            q0(false);
            this.f48192h.U(false);
            this.f48197m = g0();
            Q();
            return;
        }
        C0();
        q0(false);
        if (this.f48189e == i.OPENED) {
            l0();
        }
    }

    void A0(boolean z10) {
        U("Attempting to force open the camera.");
        if (this.f48205u.i(this)) {
            k0(z10);
        } else {
            U("No cameras available. Waiting for available camera before opening camera.");
            s0(i.PENDING_OPEN);
        }
    }

    void B0(boolean z10) {
        U("Attempting to open the camera.");
        if (this.f48202r.b() && this.f48205u.i(this)) {
            k0(z10);
        } else {
            U("No cameras available. Waiting for available camera before opening camera.");
            s0(i.PENDING_OPEN);
        }
    }

    void C0() {
        w.h hVarE = this.f48185a.e();
        if (!hVarE.f()) {
            this.f48192h.T();
            this.f48197m.g(this.f48192h.B());
            return;
        }
        this.f48192h.W(hVarE.c().p());
        hVarE.b(this.f48192h.B());
        this.f48197m.g(hVarE.c());
    }

    void P(boolean z10) {
        p146l0.h.j(this.f48189e == i.CLOSING || this.f48189e == i.RELEASING || (this.f48189e == i.REOPENING && this.f48196l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f48189e + " (error: " + a0(this.f48196l) + ")");
        q0(z10);
        this.f48197m.c();
    }

    void U(String str) {
        V(str, null);
    }

    w W(DeferrableSurface deferrableSurface) {
        for (w wVar : this.f48185a.h()) {
            if (wVar.o().contains(deferrableSurface)) {
                return wVar;
            }
        }
        return null;
    }

    void X() {
        p146l0.h.i(this.f48189e == i.RELEASING || this.f48189e == i.CLOSING);
        p146l0.h.i(this.f48200p.isEmpty());
        this.f48195k = null;
        if (this.f48189e == i.CLOSING) {
            s0(i.INITIALIZED);
            return;
        }
        this.f48186b.h(this.f48202r);
        s0(i.RELEASED);
        androidx.concurrent.futures.c.a<Void> aVar = this.f48199o;
        if (aVar != null) {
            aVar.c(null);
            this.f48199o = null;
        }
    }

    @Override // u.o0.b
    public void c(o0 o0Var) {
        p146l0.h.g(o0Var);
        r0(c0(o0Var), this.f48210z ? o0Var.w() : o0Var.u(), o0Var.j(), o0Var.e(), Z(o0Var));
    }

    @Override // p300x.InterfaceC5677z
    public CameraControlInternal d() {
        return this.f48192h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean d0() {
        try {
            return ((Boolean) androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: n.w
                @Override // androidx.concurrent.futures.c.InterfaceC0199c
                public final Object a(c.a aVar) {
                    return L.s(this.f48636a, aVar);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    @Override // p300x.InterfaceC5677z
    public androidx.camera.core.impl.f e() {
        return this.f48176E;
    }

    boolean e0() {
        return this.f48200p.isEmpty();
    }

    @Override // p300x.InterfaceC5677z
    public void f(final boolean z10) {
        this.f48187c.execute(new Runnable() { // from class: n.z
            @Override // java.lang.Runnable
            public final void run() {
                L.w(this.f48666a, z10);
            }
        });
    }

    @Override // u.o0.b
    public void g(o0 o0Var) {
        p146l0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        final w wVarW = this.f48210z ? o0Var.w() : o0Var.u();
        final D<?> dJ = o0Var.j();
        final x xVarE = o0Var.e();
        final List<androidx.camera.core.impl.E.b> listZ = Z(o0Var);
        this.f48187c.execute(new Runnable() { // from class: n.J
            @Override // java.lang.Runnable
            public final void run() {
                L.D(this.f48157a, strC0, wVarW, dJ, xVarE, listZ);
            }
        });
    }

    @Override // u.o0.b
    public void h(o0 o0Var) {
        p146l0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        this.f48187c.execute(new Runnable() { // from class: n.I
            @Override // java.lang.Runnable
            public final void run() {
                L.v(this.f48152a, strC0);
            }
        });
    }

    @Override // p300x.InterfaceC5677z
    public void i(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f48192h.L();
        h0(new ArrayList(arrayList));
        final ArrayList arrayList2 = new ArrayList(w0(arrayList));
        try {
            this.f48187c.execute(new Runnable() { // from class: n.G
                @Override // java.lang.Runnable
                public final void run() {
                    L.F(this.f48101a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            V("Unable to attach use cases.", e10);
            this.f48192h.w();
        }
    }

    @Override // p300x.InterfaceC5677z
    public void j(Collection<o0> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(w0(arrayList));
        i0(new ArrayList(arrayList));
        this.f48187c.execute(new Runnable() { // from class: n.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f48649a.z0(arrayList2);
            }
        });
    }

    @Override // p300x.InterfaceC5677z
    public InterfaceC5676y k() {
        return this.f48194j;
    }

    void l0() {
        p146l0.h.i(this.f48189e == i.OPENED);
        w.h hVarG = this.f48185a.g();
        if (!hVarG.f()) {
            U("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.f48205u.j(this.f48195k.getId(), this.f48204t.a(this.f48195k.getId()))) {
            U("Unable to create capture session in camera operating mode = " + this.f48204t.b());
            return;
        }
        HashMap map = new HashMap();
        E1.m(this.f48185a.h(), this.f48185a.i(), map);
        this.f48197m.h(map);
        InterfaceC4566b1 interfaceC4566b1 = this.f48197m;
        n.j(interfaceC4566b1.i(hVarG.c(), (CameraDevice) p146l0.h.g(this.f48195k), this.f48174C.a()), new d(interfaceC4566b1), this.f48187c);
    }

    @Override // p300x.InterfaceC5677z
    public void m(androidx.camera.core.impl.f fVar) {
        if (fVar == null) {
            fVar = C5673v.a();
        }
        q0 q0VarA = fVar.A(null);
        this.f48176E = fVar;
        synchronized (this.f48177F) {
            this.f48178G = q0VarA;
        }
    }

    @Override // p300x.InterfaceC5677z
    public c0<InterfaceC5677z.a> n() {
        return this.f48190f;
    }

    void n0(final w wVar) {
        ScheduledExecutorService scheduledExecutorServiceD = p326z.a.d();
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
        p146l0.h.g(o0Var);
        final String strC0 = c0(o0Var);
        final w wVarW = this.f48210z ? o0Var.w() : o0Var.u();
        final D<?> dJ = o0Var.j();
        final x xVarE = o0Var.e();
        final List<androidx.camera.core.impl.E.b> listZ = Z(o0Var);
        this.f48187c.execute(new Runnable() { // from class: n.H
            @Override // java.lang.Runnable
            public final void run() {
                L.x(this.f48131a, strC0, wVarW, dJ, xVarE, listZ);
            }
        });
    }

    com.google.common.util.concurrent.f<Void> o0(InterfaceC4566b1 interfaceC4566b1, boolean z10) {
        interfaceC4566b1.close();
        com.google.common.util.concurrent.f<Void> fVarD = interfaceC4566b1.d(z10);
        U("Releasing session in state " + this.f48189e.name());
        this.f48200p.put(interfaceC4566b1, fVarD);
        n.j(fVarD, new c(interfaceC4566b1), p326z.a.a());
        return fVarD;
    }

    @Override // p300x.InterfaceC5677z
    public void q(boolean z10) {
        this.f48210z = z10;
    }

    void q0(boolean z10) {
        p146l0.h.i(this.f48197m != null);
        U("Resetting Capture Session");
        InterfaceC4566b1 interfaceC4566b1 = this.f48197m;
        w wVarF = interfaceC4566b1.f();
        List<androidx.camera.core.impl.i> listE = interfaceC4566b1.e();
        InterfaceC4566b1 interfaceC4566b1G0 = g0();
        this.f48197m = interfaceC4566b1G0;
        interfaceC4566b1G0.g(wVarF);
        this.f48197m.a(listE);
        if (this.f48189e.ordinal() != 8) {
            U("Skipping Capture Session state check due to current camera state: " + this.f48189e + " and previous session status: " + interfaceC4566b1.b());
        } else if (this.f48206v && interfaceC4566b1.b()) {
            U("Close camera before creating new session");
            s0(i.REOPENING_QUIRK);
        }
        if (this.f48207w && interfaceC4566b1.b()) {
            U("ConfigAndClose is required when close the camera.");
            this.f48208x = true;
        }
        o0(interfaceC4566b1, z10);
    }

    void s0(i iVar) {
        t0(iVar, null);
    }

    void t0(i iVar, AbstractC5145q.a aVar) {
        u0(iVar, aVar, true);
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f48194j.b());
    }

    void u0(i iVar, AbstractC5145q.a aVar, boolean z10) {
        InterfaceC5677z.a aVar2;
        U("Transitioning camera internal state: " + this.f48189e + " --> " + iVar);
        x0(iVar, aVar);
        this.f48189e = iVar;
        switch (iVar.ordinal()) {
            case 0:
                aVar2 = InterfaceC5677z.a.RELEASED;
                break;
            case 1:
                aVar2 = InterfaceC5677z.a.RELEASING;
                break;
            case 2:
                aVar2 = InterfaceC5677z.a.CLOSED;
                break;
            case 3:
                aVar2 = InterfaceC5677z.a.PENDING_OPEN;
                break;
            case 4:
            case 5:
                aVar2 = InterfaceC5677z.a.CLOSING;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                aVar2 = InterfaceC5677z.a.OPENING;
                break;
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
                aVar2 = InterfaceC5677z.a.OPEN;
                break;
            case 9:
                aVar2 = InterfaceC5677z.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.f48205u.e(this, aVar2, z10);
        this.f48190f.e(aVar2);
        this.f48191g.c(aVar2, aVar);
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
        this.f48197m.a(arrayList);
    }

    void x0(i iVar, AbstractC5145q.a aVar) {
        if (V1.a.c()) {
            V1.a.d("CX:C2State[" + this + "]", iVar.ordinal());
            if (aVar != null) {
                this.f48201q++;
            }
            if (this.f48201q > 0) {
                V1.a.d("CX:C2StateErrorCode[" + this + "]", aVar != null ? aVar.d() : 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a f48223a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ScheduledFuture<?> f48225a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f48226b = new AtomicBoolean(false);

            a() {
                this.f48225a = L.this.f48188d.schedule(new Runnable() { // from class: n.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48259a.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f48226b.getAndSet(true)) {
                    return;
                }
                L.this.f48187c.execute(new Runnable() { // from class: n.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f48276a.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (L.this.f48189e == i.OPENING) {
                    L.this.U("Camera onError timeout, reopen it.");
                    L.this.s0(i.REOPENING);
                    L.this.f48193i.e();
                } else {
                    L.this.U("Camera skip reopen at state: " + L.this.f48189e);
                }
            }

            public void c() {
                this.f48226b.set(true);
                this.f48225a.cancel(true);
            }

            public boolean f() {
                return this.f48226b.get();
            }
        }

        private h() {
            this.f48223a = null;
        }

        public void a() {
            a aVar = this.f48223a;
            if (aVar != null) {
                aVar.c();
            }
            this.f48223a = null;
        }

        public void b() {
            L.this.U("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f48223a;
            return (aVar == null || aVar.f()) ? false : true;
        }

        public void d() {
            if (L.this.f48189e != i.OPENING) {
                L.this.U("Don't need the onError timeout handler.");
                return;
            }
            L.this.U("Camera waiting for onError.");
            a();
            this.f48223a = new a();
        }

        /* synthetic */ h(L l10, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class c implements A.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC4566b1 f48214a;

        c(InterfaceC4566b1 interfaceC4566b1) {
            this.f48214a = interfaceC4566b1;
        }

        @Override // A.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            L.this.f48200p.remove(this.f48214a);
            int iOrdinal = L.this.f48189e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || L.this.f48196l == 0)) {
                    return;
                } else {
                    L.this.U("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (L.this.e0()) {
                L l10 = L.this;
                if (l10.f48195k != null) {
                    l10.U("closing camera");
                    p183o.a.a(L.this.f48195k);
                    L.this.f48195k = null;
                }
            }
        }

        @Override // A.c
        public void a(Throwable th) {
        }
    }
}
