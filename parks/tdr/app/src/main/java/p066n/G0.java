package p066n;

import android.hardware.camera2.CameraCharacteristics;
import androidx.p005lifecycle.LiveData;
import p070o.k;
import p094t.h;
import p098u.InterfaceC1393n;
import p098u.q0;
import p117y.c;

/* JADX INFO: compiled from: Camera2PhysicalCameraInfoImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class G0 implements InterfaceC1393n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f18356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f18357c;

    @Override // p098u.InterfaceC1393n
    public int a() {
        return k(0);
    }

    public String b() {
        return this.f18355a;
    }

    @Override // p098u.InterfaceC1393n
    public int d() {
        Integer num = (Integer) this.f18356b.a(CameraCharacteristics.LENS_FACING);
        p062m0.h.b(num != null, "Unable to get the lens facing of the camera.");
        return C1273t1.a(num.intValue());
    }

    @Override // p098u.InterfaceC1393n
    public int k(int i5) {
        return c.a(c.b(i5), n(), 1 == d());
    }

    @Override // p098u.InterfaceC1393n
    public LiveData<q0> l() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    public h m() {
        return this.f18357c;
    }

    int n() {
        Integer num = (Integer) this.f18356b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        p062m0.h.g(num);
        return num.intValue();
    }
}
