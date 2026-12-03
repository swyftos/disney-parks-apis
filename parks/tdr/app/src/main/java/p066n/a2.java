package p066n;

import A.n;
import B.e;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Looper;
import android.util.Range;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.t;
import com.google.common.util.concurrent.f;
import java.util.concurrent.Executor;
import p070o.k;
import p098u.O;
import p098u.q0;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1271t f18679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f18680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b2 f18681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t<q0> f18682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f18683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18684f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1271t.c f18685g = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    class a implements C1271t.c {
        a() {
        }

        @Override // p066n.C1271t.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a2.this.f18683e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    interface b {
        void a(TotalCaptureResult totalCaptureResult);

        void b(float f5, c.a<Void> aVar);

        float c();

        void d(p061m.a.C0191a c0191a);

        void e();

        float f();
    }

    a2(C1271t c1271t, k kVar, Executor executor) {
        this.f18679a = c1271t;
        this.f18680b = executor;
        b bVarD = d(kVar);
        this.f18683e = bVarD;
        b2 b2Var = new b2(bVarD.f(), bVarD.c());
        this.f18681c = b2Var;
        b2Var.f(1.0f);
        this.f18682d = new t<>(e.f(b2Var));
        c1271t.u(this.f18685g);
    }

    public static /* synthetic */ Object b(final a2 a2Var, final q0 q0Var, final c.a aVar) {
        a2Var.f18680b.execute(new Runnable() { // from class: n.Z1
            @Override // java.lang.Runnable
            public final void run() {
                this.f18639a.k(aVar, q0Var);
            }
        });
        return "setZoomRatio";
    }

    private static b d(k kVar) {
        return h(kVar) ? new C1215a(kVar) : new C1232f1(kVar);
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
        } catch (AssertionError e5) {
            O.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e5);
            return null;
        }
    }

    static boolean h(k kVar) {
        return f(kVar) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(c.a<Void> aVar, q0 q0Var) {
        q0 q0VarF;
        if (this.f18684f) {
            this.f18683e.b(q0Var.d(), aVar);
            this.f18679a.a0();
            return;
        }
        synchronized (this.f18681c) {
            this.f18681c.f(1.0f);
            q0VarF = e.f(this.f18681c);
        }
        l(q0VarF);
        aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    private void l(q0 q0Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f18682d.p(q0Var);
        } else {
            this.f18682d.m(q0Var);
        }
    }

    void c(p061m.a.C0191a c0191a) {
        this.f18683e.d(c0191a);
    }

    LiveData<q0> g() {
        return this.f18682d;
    }

    void i(boolean z4) {
        q0 q0VarF;
        if (this.f18684f == z4) {
            return;
        }
        this.f18684f = z4;
        if (z4) {
            return;
        }
        synchronized (this.f18681c) {
            this.f18681c.f(1.0f);
            q0VarF = e.f(this.f18681c);
        }
        l(q0VarF);
        this.f18683e.e();
        this.f18679a.a0();
    }

    f<Void> j(float f5) {
        final q0 q0VarF;
        synchronized (this.f18681c) {
            try {
                this.f18681c.f(f5);
                q0VarF = e.f(this.f18681c);
            } catch (IllegalArgumentException e5) {
                return n.n(e5);
            }
        }
        l(q0VarF);
        return c.a(new c.InterfaceC0083c() { // from class: n.Y1
            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public final Object a(c.a aVar) {
                return a2.b(this.f18589a, q0VarF, aVar);
            }
        });
    }
}
