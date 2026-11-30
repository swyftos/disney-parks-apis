package androidx.camera.camera2.internal;

import androidx.camera.core.SafeCloseImageReaderProxy;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final /* synthetic */ class a4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SafeCloseImageReaderProxy f1919a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f1919a.safeClose();
    }
}
