package androidx.media3.exoplayer.drm;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class UnsupportedDrmException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10645a;

    public UnsupportedDrmException(int i5) {
        this.f10645a = i5;
    }

    public UnsupportedDrmException(int i5, Exception exc) {
        super(exc);
        this.f10645a = i5;
    }
}
