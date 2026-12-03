package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.p005lifecycle.InterfaceC0867m;

/* JADX INFO: compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends LifecycleCameraRepository.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0867m f7679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraUseCaseAdapter.a f7680b;

    a(InterfaceC0867m interfaceC0867m, CameraUseCaseAdapter.a aVar) {
        if (interfaceC0867m == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.f7679a = interfaceC0867m;
        if (aVar == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.f7680b = aVar;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public CameraUseCaseAdapter.a b() {
        return this.f7680b;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public InterfaceC0867m c() {
        return this.f7679a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LifecycleCameraRepository.a) {
            LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
            if (this.f7679a.equals(aVar.c()) && this.f7680b.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f7680b.hashCode() ^ ((this.f7679a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f7679a + ", cameraId=" + this.f7680b + "}";
    }
}
