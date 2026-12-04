package p066n;

import A.n;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import android.util.Rational;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.i;
import androidx.camera.core.impl.k;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.f;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p084r.l;
import p098u.O;
import p112x.AbstractC1447h;
import p112x.C1449j;
import p112x.k0;
import p112x.r;

/* JADX INFO: renamed from: n.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1265q1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final MeteringRectangle[] f18807x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1271t f18808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f18809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f18810c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f18813f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f18816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture<?> f18817j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MeteringRectangle[] f18824q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MeteringRectangle[] f18825r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MeteringRectangle[] f18826s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c.a<Object> f18827t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c.a<Void> f18828u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f18829v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C1271t.c f18830w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f18811d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Rational f18812e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18814g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Integer f18815h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f18818k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f18819l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f18820m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f18821n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C1271t.c f18822o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C1271t.c f18823p = null;

    /* JADX INFO: renamed from: n.q1$a */
    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class a extends AbstractC1447h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f18831a;

        a(c.a aVar) {
            this.f18831a = aVar;
        }

        @Override // p112x.AbstractC1447h
        public void a(int i5) {
            c.a aVar = this.f18831a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, r rVar) {
            c.a aVar = this.f18831a;
            if (aVar != null) {
                aVar.c(rVar);
            }
        }

        @Override // p112x.AbstractC1447h
        public void c(int i5, C1449j c1449j) {
            c.a aVar = this.f18831a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(c1449j));
            }
        }
    }

    /* JADX INFO: renamed from: n.q1$b */
    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class b extends AbstractC1447h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f18833a;

        b(c.a aVar) {
            this.f18833a = aVar;
        }

        @Override // p112x.AbstractC1447h
        public void a(int i5) {
            c.a aVar = this.f18833a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // p112x.AbstractC1447h
        public void b(int i5, r rVar) {
            if (this.f18833a != null) {
                O.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f18833a.c(null);
            }
        }

        @Override // p112x.AbstractC1447h
        public void c(int i5, C1449j c1449j) {
            c.a aVar = this.f18833a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(c1449j));
            }
        }
    }

    C1265q1(C1271t c1271t, ScheduledExecutorService scheduledExecutorService, Executor executor, k0 k0Var) {
        MeteringRectangle[] meteringRectangleArr = f18807x;
        this.f18824q = meteringRectangleArr;
        this.f18825r = meteringRectangleArr;
        this.f18826s = meteringRectangleArr;
        this.f18827t = null;
        this.f18828u = null;
        this.f18829v = false;
        this.f18830w = null;
        this.f18808a = c1271t;
        this.f18809b = executor;
        this.f18810c = scheduledExecutorService;
        this.f18813f = new l(k0Var);
    }

    public static /* synthetic */ boolean a(C1265q1 c1265q1, int i5, long j5, TotalCaptureResult totalCaptureResult) {
        c1265q1.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i5 || !C1271t.P(totalCaptureResult, j5)) {
            return false;
        }
        c1265q1.l();
        return true;
    }

    public static /* synthetic */ void b(C1265q1 c1265q1, boolean z4, c.a aVar) {
        c1265q1.f18808a.R(c1265q1.f18830w);
        c1265q1.f18829v = z4;
        c1265q1.o(aVar);
    }

    public static /* synthetic */ Object c(final C1265q1 c1265q1, final boolean z4, final c.a aVar) {
        c1265q1.f18809b.execute(new Runnable() { // from class: n.m1
            @Override // java.lang.Runnable
            public final void run() {
                C1265q1.b(this.f18785a, z4, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ boolean e(C1265q1 c1265q1, long j5, c.a aVar, TotalCaptureResult totalCaptureResult) {
        c1265q1.getClass();
        boolean z4 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        O.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z4);
        if (z4 != c1265q1.f18829v || !C1271t.P(totalCaptureResult, j5)) {
            return false;
        }
        O.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z4);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    public static /* synthetic */ Object f(final C1265q1 c1265q1, final c.a aVar) {
        c1265q1.f18809b.execute(new Runnable() { // from class: n.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f18788a.y(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    private void k() {
        ScheduledFuture<?> scheduledFuture = this.f18817j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f18817j = null;
        }
    }

    private void l() {
        c.a<Void> aVar = this.f18828u;
        if (aVar != null) {
            aVar.c(null);
            this.f18828u = null;
        }
    }

    private void m() {
        ScheduledFuture<?> scheduledFuture = this.f18816i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f18816i = null;
        }
    }

    private void o(final c.a<Void> aVar) {
        if (!this.f18811d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            final long jA0 = this.f18808a.a0();
            C1271t.c cVar = new C1271t.c() { // from class: n.o1
                @Override // p066n.C1271t.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C1265q1.e(this.f18793a, jA0, aVar, totalCaptureResult);
                }
            };
            this.f18830w = cVar;
            this.f18808a.u(cVar);
        }
    }

    private void p(String str) {
        this.f18808a.R(this.f18822o);
        c.a<Object> aVar = this.f18827t;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f18827t = null;
        }
    }

    private void q(String str) {
        this.f18808a.R(this.f18823p);
        c.a<Void> aVar = this.f18828u;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f18828u = null;
        }
    }

    private boolean w() {
        return this.f18824q.length > 0;
    }

    void g(p061m.a.C0191a c0191a) {
        int iR = this.f18814g ? 1 : r();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f18808a.F(iR));
        k.c cVar = k.c.REQUIRED;
        c0191a.g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f18824q;
        if (meteringRectangleArr.length != 0) {
            c0191a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f18825r;
        if (meteringRectangleArr2.length != 0) {
            c0191a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f18826s;
        if (meteringRectangleArr3.length != 0) {
            c0191a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    void h(boolean z4, boolean z5) {
        if (this.f18811d) {
            i.a aVar = new i.a();
            aVar.v(true);
            aVar.u(this.f18821n);
            p061m.a.C0191a c0191a = new p061m.a.C0191a();
            if (z4) {
                c0191a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z5) {
                c0191a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c0191a.c());
            this.f18808a.Y(Collections.singletonList(aVar.h()));
        }
    }

    void i(c.a<Void> aVar) {
        q("Cancelled by another cancelFocusAndMetering()");
        p("Cancelled by cancelFocusAndMetering()");
        this.f18828u = aVar;
        m();
        k();
        if (w()) {
            h(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f18807x;
        this.f18824q = meteringRectangleArr;
        this.f18825r = meteringRectangleArr;
        this.f18826s = meteringRectangleArr;
        this.f18814g = false;
        final long jA0 = this.f18808a.a0();
        if (this.f18828u != null) {
            final int iF = this.f18808a.F(r());
            C1271t.c cVar = new C1271t.c() { // from class: n.p1
                @Override // p066n.C1271t.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C1265q1.a(this.f18800a, iF, jA0, totalCaptureResult);
                }
            };
            this.f18823p = cVar;
            this.f18808a.u(cVar);
        }
    }

    void j() {
        i(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f<Void> n(final boolean z4) {
        if (this.f18808a.D(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return n.p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return c.a(new c.InterfaceC0083c() { // from class: n.k1
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return C1265q1.c(this.f18778a, z4, aVar);
            }
        });
    }

    int r() {
        return this.f18821n != 3 ? 4 : 3;
    }

    boolean s() {
        return this.f18829v;
    }

    void t(boolean z4) {
        if (z4 == this.f18811d) {
            return;
        }
        this.f18811d = z4;
        if (this.f18811d) {
            return;
        }
        j();
    }

    public void u(Rational rational) {
        this.f18812e = rational;
    }

    void v(int i5) {
        this.f18821n = i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f<Void> x() {
        return c.a(new c.InterfaceC0083c() { // from class: n.l1
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return C1265q1.f(this.f18782a, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(c.a<Void> aVar) {
        O.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f18811d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f18821n);
        aVar2.v(true);
        p061m.a.C0191a c0191a = new p061m.a.C0191a();
        c0191a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0191a.c());
        aVar2.c(new b(aVar));
        this.f18808a.Y(Collections.singletonList(aVar2.h()));
    }

    void z(c.a<r> aVar, boolean z4) {
        if (!this.f18811d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f18821n);
        aVar2.v(true);
        p061m.a.C0191a c0191a = new p061m.a.C0191a();
        c0191a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z4) {
            c0191a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f18808a.D(1)), k.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c0191a.c());
        aVar2.c(new a(aVar));
        this.f18808a.Y(Collections.singletonList(aVar2.h()));
    }
}
