package p070o;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class r extends u {
    r(Context context) {
        super(context, null);
    }

    @Override // o.q.a
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f19068a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // o.q.a
    public void f(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f19068a.unregisterAvailabilityCallback(availabilityCallback);
    }
}
