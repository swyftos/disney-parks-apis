package androidx.camera.core.processing;

import androidx.camera.core.SurfaceRequest;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SurfaceRequest f2377a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f2377a.willNotProvideSurface();
    }
}
