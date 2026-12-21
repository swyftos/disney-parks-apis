package p171n;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import p146l0.h;
import p158m.a;
import p183o.k;

/* JADX INFO: renamed from: n.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CropRegionZoomImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4578f1 implements a2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48470a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c.a<Void> f48472c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f48471b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f48473d = null;

    C4578f1(k kVar) {
        this.f48470a = kVar;
    }

    private static Rect g(Rect rect, float f10) {
        float fWidth = rect.width() / f10;
        float fHeight = rect.height() / f10;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    private Rect h() {
        return (Rect) h.g((Rect) this.f48470a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    @Override // n.a2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f48472c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f48473d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f48472c.c(null);
            this.f48472c = null;
            this.f48473d = null;
        }
    }

    @Override // n.a2.b
    public void b(float f10, c.a<Void> aVar) {
        this.f48471b = g(h(), f10);
        c.a<Void> aVar2 = this.f48472c;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f48473d = this.f48471b;
        this.f48472c = aVar;
    }

    @Override // n.a2.b
    public float c() {
        return 1.0f;
    }

    @Override // n.a2.b
    public void d(a.C0445a c0445a) {
        Rect rect = this.f48471b;
        if (rect != null) {
            c0445a.g(CaptureRequest.SCALER_CROP_REGION, rect, androidx.camera.core.impl.k.c.REQUIRED);
        }
    }

    @Override // n.a2.b
    public void e() {
        this.f48473d = null;
        this.f48471b = null;
        c.a<Void> aVar = this.f48472c;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f48472c = null;
        }
    }

    @Override // n.a2.b
    public float f() {
        Float f10 = (Float) this.f48470a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null) {
            return 1.0f;
        }
        return f10.floatValue() < c() ? c() : f10.floatValue();
    }
}
