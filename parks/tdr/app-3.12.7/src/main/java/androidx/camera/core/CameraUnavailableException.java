package androidx.camera.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class CameraUnavailableException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16659a;

    public CameraUnavailableException(int i10, String str) {
        super(str);
        this.f16659a = i10;
    }

    public CameraUnavailableException(int i10, Throwable th) {
        super(th);
        this.f16659a = i10;
    }
}
