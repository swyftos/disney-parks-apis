package androidx.camera.core.internal;

import p112x.Q;

/* JADX INFO: compiled from: AutoValue_CameraUseCaseAdapter_CameraId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a extends CameraUseCaseAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f7591b;

    a(String str, Q q5) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f7590a = str;
        if (q5 == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f7591b = q5;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public Q b() {
        return this.f7591b;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public String c() {
        return this.f7590a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraUseCaseAdapter.a) {
            CameraUseCaseAdapter.a aVar = (CameraUseCaseAdapter.a) obj;
            if (this.f7590a.equals(aVar.c()) && this.f7591b.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f7591b.hashCode() ^ ((this.f7590a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f7590a + ", cameraConfigId=" + this.f7591b + "}";
    }
}
