package androidx.camera.core.internal;

import p300x.Q;

/* JADX INFO: compiled from: AutoValue_CameraUseCaseAdapter_CameraId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a extends CameraUseCaseAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q f16943b;

    a(String str, Q q10) {
        if (str == null) {
            throw new NullPointerException("Null cameraIdString");
        }
        this.f16942a = str;
        if (q10 == null) {
            throw new NullPointerException("Null cameraConfigId");
        }
        this.f16943b = q10;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public Q b() {
        return this.f16943b;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public String c() {
        return this.f16942a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CameraUseCaseAdapter.a) {
            CameraUseCaseAdapter.a aVar = (CameraUseCaseAdapter.a) obj;
            if (this.f16942a.equals(aVar.c()) && this.f16943b.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f16943b.hashCode() ^ ((this.f16942a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f16942a + ", cameraConfigId=" + this.f16943b + "}";
    }
}
