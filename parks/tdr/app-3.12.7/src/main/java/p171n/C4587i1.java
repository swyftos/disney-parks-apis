package p171n;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import java.util.concurrent.Executor;
import p158m.a;
import p183o.k;

/* JADX INFO: renamed from: n.i1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4587i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C4617t f48511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C4590j1 f48512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f48513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f48514d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c.a<Integer> f48515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C4617t.c f48516f;

    C4587i1(C4617t c4617t, k kVar, Executor executor) {
        this.f48511a = c4617t;
        this.f48512b = new C4590j1(kVar, 0);
        this.f48513c = executor;
    }

    private void a() {
        c.a<Integer> aVar = this.f48515e;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f48515e = null;
        }
        C4617t.c cVar = this.f48516f;
        if (cVar != null) {
            this.f48511a.R(cVar);
            this.f48516f = null;
        }
    }

    void b(boolean z10) {
        if (z10 == this.f48514d) {
            return;
        }
        this.f48514d = z10;
        if (z10) {
            return;
        }
        this.f48512b.b(0);
        a();
    }

    void c(a.C0445a c0445a) {
        c0445a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f48512b.a()), androidx.camera.core.impl.k.c.REQUIRED);
    }
}
