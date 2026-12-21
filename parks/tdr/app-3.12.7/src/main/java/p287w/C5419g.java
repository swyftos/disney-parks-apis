package p287w;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: renamed from: w.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_TakePictureManager_CaptureError.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C5419g extends Z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageCaptureException f57854b;

    C5419g(int i10, ImageCaptureException imageCaptureException) {
        this.f57853a = i10;
        if (imageCaptureException == null) {
            throw new NullPointerException("Null imageCaptureException");
        }
        this.f57854b = imageCaptureException;
    }

    @Override // w.Z.b
    ImageCaptureException a() {
        return this.f57854b;
    }

    @Override // w.Z.b
    int b() {
        return this.f57853a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Z.b) {
            Z.b bVar = (Z.b) obj;
            if (this.f57853a == bVar.b() && this.f57854b.equals(bVar.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f57854b.hashCode() ^ ((this.f57853a ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CaptureError{requestId=" + this.f57853a + ", imageCaptureException=" + this.f57854b + "}";
    }
}
