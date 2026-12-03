package p108w;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: renamed from: w.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C1411g extends Z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageCaptureException f20539b;

    C1411g(int i5, ImageCaptureException imageCaptureException) {
        this.f20538a = i5;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f20539b = imageCaptureException;
    }

    @Override // w.Z.b
    ImageCaptureException a() {
        return this.f20539b;
    }

    @Override // w.Z.b
    int b() {
        return this.f20538a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z.b) {
            Z.b bVar = (Z.b) obj;
            if (this.f20538a == bVar.b() && this.f20539b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f20539b.hashCode() ^ ((this.f20538a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f20538a + ", imageCaptureException=" + this.f20539b + "}";
    }
}
