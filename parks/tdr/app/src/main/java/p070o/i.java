package p070o;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: CameraCharacteristicsBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class i implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CameraCharacteristics f19058a;

    i(CameraCharacteristics cameraCharacteristics) {
        this.f19058a = cameraCharacteristics;
    }

    @Override // o.k.a
    public <T> T a(CameraCharacteristics.Key<T> key) {
        return (T) this.f19058a.get(key);
    }
}
