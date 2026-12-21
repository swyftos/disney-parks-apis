package p183o;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: CameraCharacteristicsBaseImpl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class i implements k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final CameraCharacteristics f49197a;

    i(CameraCharacteristics cameraCharacteristics) {
        this.f49197a = cameraCharacteristics;
    }

    @Override // o.k.a
    public <T> T a(CameraCharacteristics.Key<T> key) {
        return (T) this.f49197a.get(key);
    }
}
