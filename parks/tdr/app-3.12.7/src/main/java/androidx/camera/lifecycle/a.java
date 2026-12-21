package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p013lifecycle.InterfaceC2340m;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends LifecycleCameraRepository.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2340m f17031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraUseCaseAdapter.a f17032b;

    a(InterfaceC2340m interfaceC2340m, CameraUseCaseAdapter.a aVar) {
        if (interfaceC2340m == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f17031a = interfaceC2340m;
        if (aVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f17032b = aVar;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public CameraUseCaseAdapter.a b() {
        return this.f17032b;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public InterfaceC2340m c() {
        return this.f17031a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LifecycleCameraRepository.a) {
            LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
            if (this.f17031a.equals(aVar.c()) && this.f17032b.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f17032b.hashCode() ^ ((this.f17031a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f17031a + ", cameraId=" + this.f17032b + "}";
    }
}
