package androidx.camera.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class CameraUnavailableException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7307a;

    public CameraUnavailableException(int i5, String str) {
        super(str);
        this.f7307a = i5;
    }

    public CameraUnavailableException(int i5, Throwable th) {
        super(th);
        this.f7307a = i5;
    }
}
