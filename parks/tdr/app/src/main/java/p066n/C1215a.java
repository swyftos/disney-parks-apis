package p066n;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import p061m.a;
import p070o.k;
import p074p.b;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1215a implements a2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f18643b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a<Void> f18645d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f18647f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f18644c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f18646e = 1.0f;

    C1215a(k kVar) {
        this.f18647f = false;
        this.f18642a = kVar;
        this.f18643b = (Range) kVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f18647f = kVar.d();
    }

    @Override // n.a2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f18645d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f5 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f5 == null) {
                return;
            }
            if (this.f18646e == f5.floatValue()) {
                this.f18645d.c(null);
                this.f18645d = null;
            }
        }
    }

    @Override // n.a2.b
    public void b(float f5, c.a<Void> aVar) {
        this.f18644c = f5;
        c.a<Void> aVar2 = this.f18645d;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f18646e = this.f18644c;
        this.f18645d = aVar;
    }

    @Override // n.a2.b
    public float c() {
        return ((Float) this.f18643b.getLower()).floatValue();
    }

    @Override // n.a2.b
    public void d(a.C0191a c0191a) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f18644c);
        androidx.camera.core.impl.k.c cVar = androidx.camera.core.impl.k.c.REQUIRED;
        c0191a.g(key, fValueOf, cVar);
        if (this.f18647f) {
            b.a(c0191a, cVar);
        }
    }

    @Override // n.a2.b
    public void e() {
        this.f18644c = 1.0f;
        c.a<Void> aVar = this.f18645d;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f18645d = null;
        }
    }

    @Override // n.a2.b
    public float f() {
        return ((Float) this.f18643b.getUpper()).floatValue();
    }
}
