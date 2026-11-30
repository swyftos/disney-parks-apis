package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ti extends gp1 {
    public ti(Runnable runnable) {
        super(runnable);
    }

    @Override // com.snap.camerakit.internal.gp1
    public final void a(Object obj) {
        ((Runnable) obj).run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return "RunnableDisposable(disposed=" + o() + ", " + get() + ")";
    }
}
