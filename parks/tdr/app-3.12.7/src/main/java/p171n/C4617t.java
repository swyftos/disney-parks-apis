package p171n;

import A.d;
import A.n;
import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.w;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p146l0.h;
import p183o.k;
import p222r.C4868a;
import p222r.C4869b;
import p248t.g;
import p248t.j;
import p261u.G;
import p261u.O;
import p287w.InterfaceC5422j;
import p300x.AbstractC5660h;
import p300x.C5662j;
import p300x.k0;
import p300x.r;
import p300x.w0;

/* JADX INFO: renamed from: n.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4617t implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f48593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f48594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f48595d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f48596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraControlInternal.c f48597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w.b f48598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C4611q1 f48599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a2 f48600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final V1 f48601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C4587i1 f48602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c2 f48603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f48604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Z f48605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final X1 f48606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f48607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private G.i f48608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f48609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f48610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C4868a f48611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C4869b f48612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicLong f48613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile f<Void> f48614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f48615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f48616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final a f48617z;

    /* JADX INFO: renamed from: n.t$a */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class a extends AbstractC5660h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<AbstractC5660h> f48618a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<AbstractC5660h, Executor> f48619b = new ArrayMap();

        a() {
        }

        @Override // p300x.AbstractC5660h
        public void a(final int i10) {
            for (final AbstractC5660h abstractC5660h : this.f48618a) {
                try {
                    this.f48619b.get(abstractC5660h).execute(new Runnable() { // from class: n.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC5660h.a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // p300x.AbstractC5660h
        public void b(final int i10, final r rVar) {
            for (final AbstractC5660h abstractC5660h : this.f48618a) {
                try {
                    this.f48619b.get(abstractC5660h).execute(new Runnable() { // from class: n.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC5660h.b(i10, rVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // p300x.AbstractC5660h
        public void c(final int i10, final C5662j c5662j) {
            for (final AbstractC5660h abstractC5660h : this.f48618a) {
                try {
                    this.f48619b.get(abstractC5660h).execute(new Runnable() { // from class: n.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC5660h.c(i10, c5662j);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(Executor executor, AbstractC5660h abstractC5660h) {
            this.f48618a.add(abstractC5660h);
            this.f48619b.put(abstractC5660h, executor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void j(AbstractC5660h abstractC5660h) {
            this.f48618a.remove(abstractC5660h);
            this.f48619b.remove(abstractC5660h);
        }
    }

    /* JADX INFO: renamed from: n.t$b */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f48620a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f48621b;

        b(Executor executor) {
            this.f48621b = executor;
        }

        public static /* synthetic */ void a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f48620a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f48620a.removeAll(hashSet);
        }

        void b(c cVar) {
            this.f48620a.add(cVar);
        }

        void c(c cVar) {
            this.f48620a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f48621b.execute(new Runnable() { // from class: n.u
                @Override // java.lang.Runnable
                public final void run() {
                    C4617t.b.a(this.f48623a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n.t$c */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    C4617t(k kVar, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.c cVar, k0 k0Var) {
        w.b bVar = new w.b();
        this.f48598g = bVar;
        this.f48607p = 0;
        this.f48609r = false;
        this.f48610s = 2;
        this.f48613v = new AtomicLong(0L);
        this.f48614w = n.p(null);
        this.f48615x = 1;
        this.f48616y = 0L;
        a aVar = new a();
        this.f48617z = aVar;
        this.f48596e = kVar;
        this.f48597f = cVar;
        this.f48594c = executor;
        this.f48606o = new X1(executor);
        b bVar2 = new b(executor);
        this.f48593b = bVar2;
        bVar.w(this.f48615x);
        bVar.j(S0.f(bVar2));
        bVar.j(aVar);
        this.f48602k = new C4587i1(this, kVar, executor);
        this.f48599h = new C4611q1(this, scheduledExecutorService, executor, k0Var);
        this.f48600i = new a2(this, kVar, executor);
        this.f48601j = new V1(this, kVar, executor);
        this.f48603l = new g2(kVar);
        this.f48611t = new C4868a(k0Var);
        this.f48612u = new C4869b(k0Var);
        this.f48604m = new g(this, executor);
        this.f48605n = new Z(this, kVar, k0Var, executor, scheduledExecutorService);
    }

    public static int E(k kVar, int i10) {
        int[] iArr = (int[]) kVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i10, iArr)) {
            return i10;
        }
        return O(1, iArr) ? 1 : 0;
    }

    private int G(int i10) {
        int[] iArr = (int[]) this.f48596e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i10, iArr)) {
            return i10;
        }
        return O(1, iArr) ? 1 : 0;
    }

    private boolean M() {
        return I() > 0;
    }

    private static boolean O(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    static boolean P(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof w0) && (l10 = (Long) ((w0) tag).d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    private f<Void> b0(final long j10) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: n.p
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return C4617t.p(this.f48544a, j10, aVar);
            }
        });
    }

    public static /* synthetic */ Object p(C4617t c4617t, final long j10, final androidx.concurrent.futures.c.a aVar) {
        c4617t.getClass();
        c4617t.u(new c() { // from class: n.g
            @Override // p171n.C4617t.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return C4617t.t(j10, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    public static /* synthetic */ Object q(final C4617t c4617t, final androidx.concurrent.futures.c.a aVar) {
        c4617t.f48594c.execute(new Runnable() { // from class: n.o
            @Override // java.lang.Runnable
            public final void run() {
                C4617t c4617t2 = this.f48538a;
                n.t(c4617t2.b0(c4617t2.a0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    public static /* synthetic */ boolean t(long j10, androidx.concurrent.futures.c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!P(totalCaptureResult, j10)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    public G.i A() {
        return this.f48608q;
    }

    public w B() {
        this.f48598g.w(this.f48615x);
        this.f48598g.s(C());
        this.f48598g.n("CameraControlSessionUpdateId", Long.valueOf(this.f48616y));
        return this.f48598g.o();
    }

    androidx.camera.core.impl.k C() {
        p158m.a.C0445a c0445a = new p158m.a.C0445a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        androidx.camera.core.impl.k.c cVar = androidx.camera.core.impl.k.c.REQUIRED;
        c0445a.g(key, 1, cVar);
        this.f48599h.g(c0445a);
        this.f48611t.a(c0445a);
        this.f48600i.c(c0445a);
        int iA = this.f48599h.s() ? 5 : 1;
        if (this.f48609r) {
            c0445a.g(CaptureRequest.FLASH_MODE, 2, cVar);
        } else {
            int i10 = this.f48610s;
            if (i10 == 0) {
                iA = this.f48612u.a(2);
            } else if (i10 == 1) {
                iA = 3;
            } else if (i10 == 2) {
                iA = 1;
            }
        }
        c0445a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(D(iA)), cVar);
        c0445a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(G(1)), cVar);
        this.f48602k.c(c0445a);
        this.f48604m.i(c0445a);
        return c0445a.c();
    }

    int D(int i10) {
        return E(this.f48596e, i10);
    }

    int F(int i10) {
        int[] iArr = (int[]) this.f48596e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i10, iArr)) {
            return i10;
        }
        if (O(4, iArr)) {
            return 4;
        }
        return O(1, iArr) ? 1 : 0;
    }

    public V1 H() {
        return this.f48601j;
    }

    int I() {
        int i10;
        synchronized (this.f48595d) {
            i10 = this.f48607p;
        }
        return i10;
    }

    public a2 J() {
        return this.f48600i;
    }

    public c2 K() {
        return this.f48603l;
    }

    void L() {
        synchronized (this.f48595d) {
            this.f48607p++;
        }
    }

    public boolean N() {
        int iA = this.f48606o.a();
        O.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iA);
        return iA > 0;
    }

    boolean Q() {
        return this.f48609r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(c cVar) {
        this.f48593b.c(cVar);
    }

    void S(final AbstractC5660h abstractC5660h) {
        this.f48594c.execute(new Runnable() { // from class: n.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f48528a.f48617z.j(abstractC5660h);
            }
        });
    }

    void T() {
        W(1);
    }

    void U(boolean z10) {
        O.a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f48599h.t(z10);
        this.f48600i.i(z10);
        this.f48601j.d(z10);
        this.f48602k.b(z10);
        this.f48604m.o(z10);
        if (z10) {
            return;
        }
        this.f48608q = null;
        this.f48606o.b();
    }

    public void V(Rational rational) {
        this.f48599h.u(rational);
    }

    void W(int i10) {
        this.f48615x = i10;
        this.f48599h.v(i10);
        this.f48605n.g(this.f48615x);
    }

    public void X(boolean z10) {
        this.f48603l.d(z10);
    }

    void Y(List<i> list) {
        this.f48597f.b(list);
    }

    public f<Void> Z() {
        return n.s(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0199c() { // from class: n.m
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return C4617t.q(this.f48531a, aVar);
            }
        }));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(w.b bVar) {
        this.f48603l.a(bVar);
    }

    long a0() {
        this.f48616y = this.f48613v.getAndIncrement();
        this.f48597f.a();
        return this.f48616y;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public f<List<Void>> b(final List<i> list, final int i10, final int i11) {
        if (M()) {
            final int iY = y();
            return d.a(n.s(this.f48614w)).e(new A.a() { // from class: n.h
                @Override // A.a
                public final f apply(Object obj) {
                    return this.f48499a.f48605n.h(list, i10, iY, i11);
                }
            }, this.f48594c);
        }
        O.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.CameraControl
    public f<Void> c(float f10) {
        return !M() ? n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : n.s(this.f48600i.j(f10));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        Rect rect = (Rect) this.f48596e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) h.g(rect);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i10) {
        if (!M()) {
            O.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f48610s = i10;
        O.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f48610s);
        c2 c2Var = this.f48603l;
        boolean z10 = true;
        if (this.f48610s != 1 && this.f48610s != 0) {
            z10 = false;
        }
        c2Var.c(z10);
        this.f48614w = Z();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public androidx.camera.core.impl.k f() {
        return this.f48604m.n();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g(G.i iVar) {
        this.f48608q = iVar;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h(androidx.camera.core.impl.k kVar) {
        this.f48604m.g(j.a.e(kVar).d()).i(new Runnable() { // from class: n.j
            @Override // java.lang.Runnable
            public final void run() {
                C4617t.k();
            }
        }, p326z.a.a());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public f<InterfaceC5422j> i(final int i10, final int i11) {
        if (M()) {
            final int iY = y();
            return d.a(n.s(this.f48614w)).e(new A.a() { // from class: n.k
                @Override // A.a
                public final f apply(Object obj) {
                    return n.p(this.f48521a.f48605n.c(i10, iY, i11));
                }
            }, this.f48594c);
        }
        O.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f48604m.j().i(new Runnable() { // from class: n.n
            @Override // java.lang.Runnable
            public final void run() {
                C4617t.l();
            }
        }, p326z.a.a());
    }

    void u(c cVar) {
        this.f48593b.b(cVar);
    }

    void v(final Executor executor, final AbstractC5660h abstractC5660h) {
        this.f48594c.execute(new Runnable() { // from class: n.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f48508a.f48617z.i(executor, abstractC5660h);
            }
        });
    }

    void w() {
        synchronized (this.f48595d) {
            try {
                int i10 = this.f48607p;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f48607p = i10 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void x(boolean z10) {
        this.f48609r = z10;
        if (!z10) {
            i.a aVar = new i.a();
            aVar.u(this.f48615x);
            aVar.v(true);
            p158m.a.C0445a c0445a = new p158m.a.C0445a();
            c0445a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(D(1)));
            c0445a.f(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0445a.c());
            Y(Collections.singletonList(aVar.h()));
        }
        a0();
    }

    public int y() {
        return this.f48610s;
    }

    public C4611q1 z() {
        return this.f48599h;
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void l() {
    }
}
