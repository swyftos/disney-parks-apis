package p183o;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraManagerCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class r extends u {
    r(Context context) {
        super(context, null);
    }

    @Override // o.q.a
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f49207a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // o.q.a
    public void f(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f49207a.unregisterAvailabilityCallback(availabilityCallback);
    }
}
