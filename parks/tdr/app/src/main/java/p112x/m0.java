package p112x;

import A.n;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.m;
import com.google.common.util.concurrent.f;
import p117y.o;

/* JADX INFO: compiled from: RestrictedCameraControl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m0 extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CameraControlInternal f21225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q0 f21226d;

    public m0(CameraControlInternal cameraControlInternal, q0 q0Var) {
        super(cameraControlInternal);
        this.f21225c = cameraControlInternal;
        this.f21226d = q0Var;
    }

    @Override // androidx.camera.core.impl.m, androidx.camera.core.CameraControl
    public f<Void> c(float f5) {
        return !o.a(this.f21226d, 0) ? n.n(new IllegalStateException("Zoom is not supported")) : this.f21225c.c(f5);
    }
}
