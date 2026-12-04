package p066n;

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
import p062m0.h;
import p070o.k;
import p084r.C1378a;
import p084r.C1379b;
import p094t.g;
import p094t.j;
import p098u.G;
import p098u.O;
import p108w.InterfaceC1414j;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.k0;
import p112x.r;
import p112x.w0;

/* JADX INFO: renamed from: n.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1271t implements CameraControlInternal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f18845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f18846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f18847d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f18848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraControlInternal.c f18849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w.b f18850g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1265q1 f18851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a2 f18852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final V1 f18853j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C1241i1 f18854k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    c2 f18855l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final g f18856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Z f18857n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final X1 f18858o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f18859p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private G.i f18860q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f18861r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f18862s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final C1378a f18863t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C1379b f18864u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicLong f18865v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile f<Void> f18866w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f18867x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f18868y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final a f18869z;

    /* JADX INFO: renamed from: n.t$a */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class a extends AbstractC1447h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<AbstractC1447h> f18870a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<AbstractC1447h, Executor> f18871b = new ArrayMap();

        a() {
        }

        @Override // p112x.AbstractC1447h
        public void a(final int i5) {
            for (final AbstractC1447h abstractC1447h : this.f18870a) {
                try {
                    this.f18871b.get(abstractC1447h).execute(new Runnable() { // from class: n.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1447h.a(i5);
                        }
                    });
                } catch (RejectedExecutionException e5) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e5);
                }
            }
        }

        @Override // p112x.AbstractC1447h
        public void b(final int i5, final r rVar) {
            for (final AbstractC1447h abstractC1447h : this.f18870a) {
                try {
                    this.f18871b.get(abstractC1447h).execute(new Runnable() { // from class: n.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1447h.b(i5, rVar);
                        }
                    });
                } catch (RejectedExecutionException e5) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e5);
                }
            }
        }

        @Override // p112x.AbstractC1447h
        public void c(final int i5, final C1449j c1449j) {
            for (final AbstractC1447h abstractC1447h : this.f18870a) {
                try {
                    this.f18871b.get(abstractC1447h).execute(new Runnable() { // from class: n.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC1447h.c(i5, c1449j);
                        }
                    });
                } catch (RejectedExecutionException e5) {
                    O.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e5);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(Executor executor, AbstractC1447h abstractC1447h) {
            this.f18870a.add(abstractC1447h);
            this.f18871b.put(abstractC1447h, executor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void j(AbstractC1447h abstractC1447h) {
            this.f18870a.remove(abstractC1447h);
            this.f18871b.remove(abstractC1447h);
        }
    }

    /* JADX INFO: renamed from: n.t$b */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f18872a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f18873b;

        b(Executor executor) {
            this.f18873b = executor;
        }

        public static /* synthetic */ void a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f18872a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f18872a.removeAll(hashSet);
        }

        void b(c cVar) {
            this.f18872a.add(cVar);
        }

        void c(c cVar) {
            this.f18872a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f18873b.execute(new Runnable() { // from class: n.u
                @Override // java.lang.Runnable
                public final void run() {
                    C1271t.b.a(this.f18875a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: n.t$c */
    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    C1271t(k kVar, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.c cVar, k0 k0Var) {
        w.b bVar = new w.b();
        this.f18850g = bVar;
        this.f18859p = 0;
        this.f18861r = false;
        this.f18862s = 2;
        this.f18865v = new AtomicLong(0L);
        this.f18866w = n.p(null);
        this.f18867x = 1;
        this.f18868y = 0L;
        a aVar = new a();
        this.f18869z = aVar;
        this.f18848e = kVar;
        this.f18849f = cVar;
        this.f18846c = executor;
        this.f18858o = new X1(executor);
        b bVar2 = new b(executor);
        this.f18845b = bVar2;
        bVar.w(this.f18867x);
        bVar.j(S0.f(bVar2));
        bVar.j(aVar);
        this.f18854k = new C1241i1(this, kVar, executor);
        this.f18851h = new C1265q1(this, scheduledExecutorService, executor, k0Var);
        this.f18852i = new a2(this, kVar, executor);
        this.f18853j = new V1(this, kVar, executor);
        this.f18855l = new g2(kVar);
        this.f18863t = new C1378a(k0Var);
        this.f18864u = new C1379b(k0Var);
        this.f18856m = new g(this, executor);
        this.f18857n = new Z(this, kVar, k0Var, executor, scheduledExecutorService);
    }

    public static int E(k kVar, int i5) {
        int[] iArr = (int[]) kVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i5, iArr)) {
            return i5;
        }
        return O(1, iArr) ? 1 : 0;
    }

    private int G(int i5) {
        int[] iArr = (int[]) this.f18848e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i5, iArr)) {
            return i5;
        }
        return O(1, iArr) ? 1 : 0;
    }

    private boolean M() {
        return I() > 0;
    }

    private static boolean O(int i5, int[] iArr) {
        for (int i6 : iArr) {
            if (i5 == i6) {
                return true;
            }
        }
        return false;
    }

    static boolean P(TotalCaptureResult totalCaptureResult, long j5) {
        Long l5;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof w0) && (l5 = (Long) ((w0) tag).d("CameraControlSessionUpdateId")) != null && l5.longValue() >= j5;
    }

    private f<Void> b0(final long j5) {
        return androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.p
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return C1271t.p(this.f18796a, j5, aVar);
            }
        });
    }

    public static /* synthetic */ Object p(C1271t c1271t, final long j5, final androidx.concurrent.futures.c.a aVar) {
        c1271t.getClass();
        c1271t.u(new c() { // from class: n.g
            @Override // p066n.C1271t.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return C1271t.t(j5, aVar, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j5;
    }

    public static /* synthetic */ Object q(final C1271t c1271t, final androidx.concurrent.futures.c.a aVar) {
        c1271t.f18846c.execute(new Runnable() { // from class: n.o
            @Override // java.lang.Runnable
            public final void run() {
                C1271t c1271t2 = this.f18790a;
                n.t(c1271t2.b0(c1271t2.a0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    public static /* synthetic */ boolean t(long j5, androidx.concurrent.futures.c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!P(totalCaptureResult, j5)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    public G.i A() {
        return this.f18860q;
    }

    public w B() {
        this.f18850g.w(this.f18867x);
        this.f18850g.s(C());
        this.f18850g.n("CameraControlSessionUpdateId", Long.valueOf(this.f18868y));
        return this.f18850g.o();
    }

    androidx.camera.core.impl.k C() {
        p061m.a.C0191a c0191a = new p061m.a.C0191a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        androidx.camera.core.impl.k.c cVar = androidx.camera.core.impl.k.c.REQUIRED;
        c0191a.g(key, 1, cVar);
        this.f18851h.g(c0191a);
        this.f18863t.a(c0191a);
        this.f18852i.c(c0191a);
        int iA = this.f18851h.s() ? 5 : 1;
        if (this.f18861r) {
            c0191a.g(CaptureRequest.FLASH_MODE, 2, cVar);
        } else {
            int i5 = this.f18862s;
            if (i5 == 0) {
                iA = this.f18864u.a(2);
            } else if (i5 == 1) {
                iA = 3;
            } else if (i5 == 2) {
                iA = 1;
            }
        }
        c0191a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(D(iA)), cVar);
        c0191a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(G(1)), cVar);
        this.f18854k.c(c0191a);
        this.f18856m.i(c0191a);
        return c0191a.c();
    }

    int D(int i5) {
        return E(this.f18848e, i5);
    }

    int F(int i5) {
        int[] iArr = (int[]) this.f18848e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (O(i5, iArr)) {
            return i5;
        }
        if (O(4, iArr)) {
            return 4;
        }
        return O(1, iArr) ? 1 : 0;
    }

    public V1 H() {
        return this.f18853j;
    }

    int I() {
        int i5;
        synchronized (this.f18847d) {
            i5 = this.f18859p;
        }
        return i5;
    }

    public a2 J() {
        return this.f18852i;
    }

    public c2 K() {
        return this.f18855l;
    }

    void L() {
        synchronized (this.f18847d) {
            this.f18859p++;
        }
    }

    public boolean N() {
        int iA = this.f18858o.a();
        O.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iA);
        return iA > 0;
    }

    boolean Q() {
        return this.f18861r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R(c cVar) {
        this.f18845b.c(cVar);
    }

    void S(final AbstractC1447h abstractC1447h) {
        this.f18846c.execute(new Runnable() { // from class: n.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f18780a.f18869z.j(abstractC1447h);
            }
        });
    }

    void T() {
        W(1);
    }

    void U(boolean z4) {
        O.a("Camera2CameraControlImp", "setActive: isActive = " + z4);
        this.f18851h.t(z4);
        this.f18852i.i(z4);
        this.f18853j.d(z4);
        this.f18854k.b(z4);
        this.f18856m.o(z4);
        if (z4) {
            return;
        }
        this.f18860q = null;
        this.f18858o.b();
    }

    public void V(Rational rational) {
        this.f18851h.u(rational);
    }

    void W(int i5) {
        this.f18867x = i5;
        this.f18851h.v(i5);
        this.f18857n.g(this.f18867x);
    }

    public void X(boolean z4) {
        this.f18855l.d(z4);
    }

    void Y(List<i> list) {
        this.f18849f.b(list);
    }

    public f<Void> Z() {
        return n.s(androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0083c() { // from class: n.m
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return C1271t.q(this.f18783a, aVar);
            }
        }));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(w.b bVar) {
        this.f18855l.a(bVar);
    }

    long a0() {
        this.f18868y = this.f18865v.getAndIncrement();
        this.f18849f.a();
        return this.f18868y;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public f<List<Void>> b(final List<i> list, final int i5, final int i6) {
        if (M()) {
            final int iY = y();
            return d.a(n.s(this.f18866w)).f(new A.a() { // from class: n.h
                @Override // A.a
                public final f apply(Object obj) {
                    return this.f18751a.f18857n.h(list, i5, iY, i6);
                }
            }, this.f18846c);
        }
        O.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.CameraControl
    public f<Void> c(float f5) {
        return !M() ? n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : n.s(this.f18852i.j(f5));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        Rect rect = (Rect) this.f18848e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) h.g(rect);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i5) {
        if (!M()) {
            O.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f18862s = i5;
        O.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f18862s);
        c2 c2Var = this.f18855l;
        boolean z4 = true;
        if (this.f18862s != 1 && this.f18862s != 0) {
            z4 = false;
        }
        c2Var.c(z4);
        this.f18866w = Z();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public androidx.camera.core.impl.k f() {
        return this.f18856m.n();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g(G.i iVar) {
        this.f18860q = iVar;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void h(androidx.camera.core.impl.k kVar) {
        this.f18856m.g(j.a.e(kVar).d()).b(new Runnable() { // from class: n.j
            @Override // java.lang.Runnable
            public final void run() {
                C1271t.k();
            }
        }, p122z.a.a());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public f<InterfaceC1414j> i(final int i5, final int i6) {
        if (M()) {
            final int iY = y();
            return d.a(n.s(this.f18866w)).f(new A.a() { // from class: n.k
                @Override // A.a
                public final f apply(Object obj) {
                    return n.p(this.f18773a.f18857n.c(i5, iY, i6));
                }
            }, this.f18846c);
        }
        O.l("Camera2CameraControlImp", "Camera is not active.");
        return n.n(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f18856m.j().b(new Runnable() { // from class: n.n
            @Override // java.lang.Runnable
            public final void run() {
                C1271t.l();
            }
        }, p122z.a.a());
    }

    void u(c cVar) {
        this.f18845b.b(cVar);
    }

    void v(final Executor executor, final AbstractC1447h abstractC1447h) {
        this.f18846c.execute(new Runnable() { // from class: n.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f18760a.f18869z.i(executor, abstractC1447h);
            }
        });
    }

    void w() {
        synchronized (this.f18847d) {
            try {
                int i5 = this.f18859p;
                if (i5 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f18859p = i5 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void x(boolean z4) {
        this.f18861r = z4;
        if (!z4) {
            i.a aVar = new i.a();
            aVar.u(this.f18867x);
            aVar.v(true);
            p061m.a.C0191a c0191a = new p061m.a.C0191a();
            c0191a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(D(1)));
            c0191a.f(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0191a.c());
            Y(Collections.singletonList(aVar.h()));
        }
        a0();
    }

    public int y() {
        return this.f18862s;
    }

    public C1265q1 z() {
        return this.f18851h;
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void l() {
    }
}
