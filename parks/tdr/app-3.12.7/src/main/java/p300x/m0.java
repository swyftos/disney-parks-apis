package p300x;

import A.n;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.m;
import com.google.common.util.concurrent.f;
import p313y.o;

/* JADX INFO: compiled from: RestrictedCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m0 extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraControlInternal f60020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q0 f60021d;

    public m0(CameraControlInternal cameraControlInternal, q0 q0Var) {
        super(cameraControlInternal);
        this.f60020c = cameraControlInternal;
        this.f60021d = q0Var;
    }

    @Override // androidx.camera.core.impl.m, androidx.camera.core.CameraControl
    public f<Void> c(float f10) {
        return !o.a(this.f60021d, 0) ? n.n(new IllegalStateException("Zoom is not supported")) : this.f60020c.c(f10);
    }
}
