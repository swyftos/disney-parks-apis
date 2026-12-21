package p171n;

import android.hardware.camera2.CameraCharacteristics;
import androidx.p013lifecycle.LiveData;
import p183o.k;
import p248t.h;
import p261u.InterfaceC5142n;
import p261u.q0;
import p313y.c;

/* JADX INFO: compiled from: Camera2PhysicalCameraInfoImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class G0 implements InterfaceC5142n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f48104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f48105c;

    @Override // p261u.InterfaceC5142n
    public int a() {
        return k(0);
    }

    public String b() {
        return this.f48103a;
    }

    @Override // p261u.InterfaceC5142n
    public int d() {
        Integer num = (Integer) this.f48104b.a(CameraCharacteristics.LENS_FACING);
        p146l0.h.b(num != null, "Unable to get the lens facing of the camera.");
        return C4619t1.a(num.intValue());
    }

    @Override // p261u.InterfaceC5142n
    public int k(int i10) {
        return c.a(c.b(i10), n(), 1 == d());
    }

    @Override // p261u.InterfaceC5142n
    public LiveData<q0> l() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    public h m() {
        return this.f48105c;
    }

    int n() {
        Integer num = (Integer) this.f48104b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        p146l0.h.g(num);
        return num.intValue();
    }
}
