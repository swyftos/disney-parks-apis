package p171n;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import p158m.a;
import p183o.k;
import p196p.b;

/* JADX INFO: renamed from: n.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidRZoomImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C4561a implements a2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f48391b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c.a<Void> f48393d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f48395f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f48392c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f48394e = 1.0f;

    C4561a(k kVar) {
        this.f48395f = false;
        this.f48390a = kVar;
        this.f48391b = (Range) kVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f48395f = kVar.d();
    }

    @Override // n.a2.b
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f48393d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f10 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f10 == null) {
                return;
            }
            if (this.f48394e == f10.floatValue()) {
                this.f48393d.c(null);
                this.f48393d = null;
            }
        }
    }

    @Override // n.a2.b
    public void b(float f10, c.a<Void> aVar) {
        this.f48392c = f10;
        c.a<Void> aVar2 = this.f48393d;
        if (aVar2 != null) {
            aVar2.f(new CameraControl.OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f48394e = this.f48392c;
        this.f48393d = aVar;
    }

    @Override // n.a2.b
    public float c() {
        return ((Float) this.f48391b.getLower()).floatValue();
    }

    @Override // n.a2.b
    public void d(a.C0445a c0445a) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f48392c);
        androidx.camera.core.impl.k.c cVar = androidx.camera.core.impl.k.c.REQUIRED;
        c0445a.g(key, fValueOf, cVar);
        if (this.f48395f) {
            b.a(c0445a, cVar);
        }
    }

    @Override // n.a2.b
    public void e() {
        this.f48392c = 1.0f;
        c.a<Void> aVar = this.f48393d;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f48393d = null;
        }
    }

    @Override // n.a2.b
    public float f() {
        return ((Float) this.f48391b.getUpper()).floatValue();
    }
}
