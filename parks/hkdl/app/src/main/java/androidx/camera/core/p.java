package androidx.camera.core;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeCloseImageReaderProxy f2216a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f2216a.safeClose();
    }
}
