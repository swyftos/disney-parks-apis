package p066n;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import p061m.a;
import p070o.k;

/* JADX INFO: renamed from: n.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1241i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1271t f18763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1244j1 f18764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f18765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18766d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Integer> f18767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C1271t.c f18768f;

    C1241i1(C1271t c1271t, k kVar, Executor executor) {
        this.f18763a = c1271t;
        this.f18764b = new C1244j1(kVar, 0);
        this.f18765c = executor;
    }

    private void a() {
        c.a<Integer> aVar = this.f18767e;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f18767e = null;
        }
        C1271t.c cVar = this.f18768f;
        if (cVar != null) {
            this.f18763a.R(cVar);
            this.f18768f = null;
        }
    }

    void b(boolean z4) {
        if (z4 == this.f18766d) {
            return;
        }
        this.f18766d = z4;
        if (z4) {
            return;
        }
        this.f18764b.b(0);
        a();
    }

    void c(a.C0191a c0191a) {
        c0191a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f18764b.a()), androidx.camera.core.impl.k.c.REQUIRED);
    }
}
