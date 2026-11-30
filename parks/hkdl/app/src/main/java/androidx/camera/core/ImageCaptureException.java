package androidx.camera.core;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ImageCaptureException extends Exception {
    private final int mImageCaptureError;

    public ImageCaptureException(int i6, String str, Throwable th) {
        super(str, th);
        this.mImageCaptureError = i6;
    }

    public int getImageCaptureError() {
        return this.mImageCaptureError;
    }
}
