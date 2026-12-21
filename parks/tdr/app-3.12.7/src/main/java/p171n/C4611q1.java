package p171n;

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
import p222r.l;
import p261u.O;
import p300x.AbstractC5660h;
import p300x.C5662j;
import p300x.k0;
import p300x.r;

/* JADX INFO: renamed from: n.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C4611q1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final MeteringRectangle[] f48555x = new MeteringRectangle[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C4617t f48556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f48557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f48558c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f48561f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f48564i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture<?> f48565j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MeteringRectangle[] f48572q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MeteringRectangle[] f48573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MeteringRectangle[] f48574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    c.a<Object> f48575t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c.a<Void> f48576u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f48577v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private C4617t.c f48578w;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f48559d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Rational f48560e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f48562g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Integer f48563h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f48566k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f48567l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f48568m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f48569n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private C4617t.c f48570o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private C4617t.c f48571p = null;

    /* JADX INFO: renamed from: n.q1$a */
    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class a extends AbstractC5660h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f48579a;

        a(c.a aVar) {
            this.f48579a = aVar;
        }

        @Override // p300x.AbstractC5660h
        public void a(int i10) {
            c.a aVar = this.f48579a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, r rVar) {
            c.a aVar = this.f48579a;
            if (aVar != null) {
                aVar.c(rVar);
            }
        }

        @Override // p300x.AbstractC5660h
        public void c(int i10, C5662j c5662j) {
            c.a aVar = this.f48579a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(c5662j));
            }
        }
    }

    /* JADX INFO: renamed from: n.q1$b */
    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class b extends AbstractC5660h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f48581a;

        b(c.a aVar) {
            this.f48581a = aVar;
        }

        @Override // p300x.AbstractC5660h
        public void a(int i10) {
            c.a aVar = this.f48581a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // p300x.AbstractC5660h
        public void b(int i10, r rVar) {
            if (this.f48581a != null) {
                O.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f48581a.c(null);
            }
        }

        @Override // p300x.AbstractC5660h
        public void c(int i10, C5662j c5662j) {
            c.a aVar = this.f48581a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(c5662j));
            }
        }
    }

    C4611q1(C4617t c4617t, ScheduledExecutorService scheduledExecutorService, Executor executor, k0 k0Var) {
        MeteringRectangle[] meteringRectangleArr = f48555x;
        this.f48572q = meteringRectangleArr;
        this.f48573r = meteringRectangleArr;
        this.f48574s = meteringRectangleArr;
        this.f48575t = null;
        this.f48576u = null;
        this.f48577v = false;
        this.f48578w = null;
        this.f48556a = c4617t;
        this.f48557b = executor;
        this.f48558c = scheduledExecutorService;
        this.f48561f = new l(k0Var);
    }

    public static /* synthetic */ boolean a(C4611q1 c4611q1, int i10, long j10, TotalCaptureResult totalCaptureResult) {
        c4611q1.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !C4617t.P(totalCaptureResult, j10)) {
            return false;
        }
        c4611q1.l();
        return true;
    }

    public static /* synthetic */ void b(C4611q1 c4611q1, boolean z10, c.a aVar) {
        c4611q1.f48556a.R(c4611q1.f48578w);
        c4611q1.f48577v = z10;
        c4611q1.o(aVar);
    }

    public static /* synthetic */ Object c(final C4611q1 c4611q1, final boolean z10, final c.a aVar) {
        c4611q1.f48557b.execute(new Runnable() { // from class: n.m1
            @Override // java.lang.Runnable
            public final void run() {
                C4611q1.b(this.f48533a, z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ boolean e(C4611q1 c4611q1, long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        c4611q1.getClass();
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        O.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != c4611q1.f48577v || !C4617t.P(totalCaptureResult, j10)) {
            return false;
        }
        O.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    public static /* synthetic */ Object f(final C4611q1 c4611q1, final c.a aVar) {
        c4611q1.f48557b.execute(new Runnable() { // from class: n.n1
            @Override // java.lang.Runnable
            public final void run() {
                this.f48536a.y(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    private void k() {
        ScheduledFuture<?> scheduledFuture = this.f48565j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f48565j = null;
        }
    }

    private void l() {
        c.a<Void> aVar = this.f48576u;
        if (aVar != null) {
            aVar.c(null);
            this.f48576u = null;
        }
    }

    private void m() {
        ScheduledFuture<?> scheduledFuture = this.f48564i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f48564i = null;
        }
    }

    private void o(final c.a<Void> aVar) {
        if (!this.f48559d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            final long jA0 = this.f48556a.a0();
            C4617t.c cVar = new C4617t.c() { // from class: n.o1
                @Override // p171n.C4617t.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C4611q1.e(this.f48541a, jA0, aVar, totalCaptureResult);
                }
            };
            this.f48578w = cVar;
            this.f48556a.u(cVar);
        }
    }

    private void p(String str) {
        this.f48556a.R(this.f48570o);
        c.a<Object> aVar = this.f48575t;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f48575t = null;
        }
    }

    private void q(String str) {
        this.f48556a.R(this.f48571p);
        c.a<Void> aVar = this.f48576u;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f48576u = null;
        }
    }

    private boolean w() {
        return this.f48572q.length > 0;
    }

    void g(p158m.a.C0445a c0445a) {
        int iR = this.f48562g ? 1 : r();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer numValueOf = Integer.valueOf(this.f48556a.F(iR));
        k.c cVar = k.c.REQUIRED;
        c0445a.g(key, numValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f48572q;
        if (meteringRectangleArr.length != 0) {
            c0445a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f48573r;
        if (meteringRectangleArr2.length != 0) {
            c0445a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f48574s;
        if (meteringRectangleArr3.length != 0) {
            c0445a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    void h(boolean z10, boolean z11) {
        if (this.f48559d) {
            i.a aVar = new i.a();
            aVar.v(true);
            aVar.u(this.f48569n);
            p158m.a.C0445a c0445a = new p158m.a.C0445a();
            if (z10) {
                c0445a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                c0445a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c0445a.c());
            this.f48556a.Y(Collections.singletonList(aVar.h()));
        }
    }

    void i(c.a<Void> aVar) {
        q("Cancelled by another cancelFocusAndMetering()");
        p("Cancelled by cancelFocusAndMetering()");
        this.f48576u = aVar;
        m();
        k();
        if (w()) {
            h(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f48555x;
        this.f48572q = meteringRectangleArr;
        this.f48573r = meteringRectangleArr;
        this.f48574s = meteringRectangleArr;
        this.f48562g = false;
        final long jA0 = this.f48556a.a0();
        if (this.f48576u != null) {
            final int iF = this.f48556a.F(r());
            C4617t.c cVar = new C4617t.c() { // from class: n.p1
                @Override // p171n.C4617t.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return C4611q1.a(this.f48548a, iF, jA0, totalCaptureResult);
                }
            };
            this.f48571p = cVar;
            this.f48556a.u(cVar);
        }
    }

    void j() {
        i(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f<Void> n(final boolean z10) {
        if (this.f48556a.D(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return n.p(null);
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return c.a(new c.InterfaceC0199c() { // from class: n.k1
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return C4611q1.c(this.f48526a, z10, aVar);
            }
        });
    }

    int r() {
        return this.f48569n != 3 ? 4 : 3;
    }

    boolean s() {
        return this.f48577v;
    }

    void t(boolean z10) {
        if (z10 == this.f48559d) {
            return;
        }
        this.f48559d = z10;
        if (this.f48559d) {
            return;
        }
        j();
    }

    public void u(Rational rational) {
        this.f48560e = rational;
    }

    void v(int i10) {
        this.f48569n = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f<Void> x() {
        return c.a(new c.InterfaceC0199c() { // from class: n.l1
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return C4611q1.f(this.f48530a, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(c.a<Void> aVar) {
        O.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f48559d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f48569n);
        aVar2.v(true);
        p158m.a.C0445a c0445a = new p158m.a.C0445a();
        c0445a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0445a.c());
        aVar2.c(new b(aVar));
        this.f48556a.Y(Collections.singletonList(aVar2.h()));
    }

    void z(c.a<r> aVar, boolean z10) {
        if (!this.f48559d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        i.a aVar2 = new i.a();
        aVar2.u(this.f48569n);
        aVar2.v(true);
        p158m.a.C0445a c0445a = new p158m.a.C0445a();
        c0445a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            c0445a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f48556a.D(1)), k.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c0445a.c());
        aVar2.c(new a(aVar));
        this.f48556a.Y(Collections.singletonList(aVar2.h()));
    }
}
