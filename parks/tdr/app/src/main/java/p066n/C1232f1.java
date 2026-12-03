package p066n;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import p061m.a;
import p062m0.h;
import p070o.k;

/* JADX INFO: renamed from: n.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1232f1 implements a2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18722a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.a<Void> f18724c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f18723b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f18725d = null;

    C1232f1(k kVar) {
        this.f18722a = kVar;
    }

    private static Rect g(Rect rect, float f5) {
        float fWidth = rect.width() / f5;
        float fHeight = rect.height() / f5;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    private Rect h() {
        return (Rect) h.g((Rect) this.f18722a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // n.a2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f18724c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f18725d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f18724c.c(null);
            this.f18724c = null;
            this.f18725d = null;
        }
    }

    @Override // n.a2.b
    public void b(float f5, c.a<Void> aVar) {
        this.f18723b = g(h(), f5);
        c.a<Void> aVar2 = this.f18724c;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f18725d = this.f18723b;
        this.f18724c = aVar;
    }

    @Override // n.a2.b
    public float c() {
        return 1.0f;
    }

    @Override // n.a2.b
    public void d(a.C0191a c0191a) {
        Rect rect = this.f18723b;
        if (rect != null) {
            c0191a.g(CaptureRequest.SCALER_CROP_REGION, rect, androidx.camera.core.impl.k.c.REQUIRED);
        }
    }

    @Override // n.a2.b
    public void e() {
        this.f18725d = null;
        this.f18723b = null;
        c.a<Void> aVar = this.f18724c;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f18724c = null;
        }
    }

    @Override // n.a2.b
    public float f() {
        Float f5 = (Float) this.f18722a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f5 == null) {
            return 1.0f;
        }
        return f5.floatValue() < c() ? c() : f5.floatValue();
    }
}
