package p171n;

import A.n;
import B.e;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Looper;
import android.util.Range;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
import p183o.k;
import p261u.O;
import p261u.q0;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C4617t f48427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f48428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b2 f48429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t<q0> f48430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f48431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f48432f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C4617t.c f48433g = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    class a implements C4617t.c {
        a() {
        }

        @Override // p171n.C4617t.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a2.this.f48431e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    interface b {
        void a(TotalCaptureResult totalCaptureResult);

        void b(float f10, c.a<Void> aVar);

        float c();

        void d(p158m.a.C0445a c0445a);

        void e();

        float f();
    }

    a2(C4617t c4617t, k kVar, Executor executor) {
        this.f48427a = c4617t;
        this.f48428b = executor;
        b bVarD = d(kVar);
        this.f48431e = bVarD;
        b2 b2Var = new b2(bVarD.f(), bVarD.c());
        this.f48429c = b2Var;
        b2Var.f(1.0f);
        this.f48430d = new t<>(e.f(b2Var));
        c4617t.u(this.f48433g);
    }

    public static /* synthetic */ Object b(final a2 a2Var, final q0 q0Var, final c.a aVar) {
        a2Var.f48428b.execute(new Runnable() { // from class: n.Z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f48387a.k(aVar, q0Var);
            }
        });
        return "setZoomRatio";
    }

    private static b d(k kVar) {
        return h(kVar) ? new C4561a(kVar) : new C4578f1(kVar);
    }

    static q0 e(k kVar) {
        b bVarD = d(kVar);
        b2 b2Var = new b2(bVarD.f(), bVarD.c());
        b2Var.f(1.0f);
        return e.f(b2Var);
    }

    private static Range<Float> f(k kVar) {
        try {
            return (Range) kVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        } catch (AssertionError e10) {
            O.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    static boolean h(k kVar) {
        return f(kVar) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(c.a<Void> aVar, q0 q0Var) {
        q0 q0VarF;
        if (this.f48432f) {
            this.f48431e.b(q0Var.d(), aVar);
            this.f48427a.a0();
            return;
        }
        synchronized (this.f48429c) {
            this.f48429c.f(1.0f);
            q0VarF = e.f(this.f48429c);
        }
        l(q0VarF);
        aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    private void l(q0 q0Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f48430d.p(q0Var);
        } else {
            this.f48430d.m(q0Var);
        }
    }

    void c(p158m.a.C0445a c0445a) {
        this.f48431e.d(c0445a);
    }

    LiveData<q0> g() {
        return this.f48430d;
    }

    void i(boolean z10) {
        q0 q0VarF;
        if (this.f48432f == z10) {
            return;
        }
        this.f48432f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f48429c) {
            this.f48429c.f(1.0f);
            q0VarF = e.f(this.f48429c);
        }
        l(q0VarF);
        this.f48431e.e();
        this.f48427a.a0();
    }

    f<Void> j(float f10) {
        final q0 q0VarF;
        synchronized (this.f48429c) {
            try {
                this.f48429c.f(f10);
                q0VarF = e.f(this.f48429c);
            } catch (IllegalArgumentException e10) {
                return n.n(e10);
            }
        }
        l(q0VarF);
        return c.a(new c.InterfaceC0199c() { // from class: n.Y1
            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public final Object a(c.a aVar) {
                return a2.b(this.f48337a, q0VarF, aVar);
            }
        });
    }
}
