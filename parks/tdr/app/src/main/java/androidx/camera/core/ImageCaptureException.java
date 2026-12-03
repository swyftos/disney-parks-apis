package androidx.camera.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ImageCaptureException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7308a;

    public ImageCaptureException(int i5, String str, Throwable th) {
        super(str, th);
        this.f7308a = i5;
    }
}
