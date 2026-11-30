package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kt extends AtomicBoolean implements Runnable, gc0 {
    public final Runnable a;

    public kt(Runnable runnable) {
        this.a = runnable;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        lazySet(true);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get()) {
            return;
        }
        try {
            this.a.run();
            lazySet(true);
        } catch (Throwable th) {
            try {
                ud0.g(th);
                throw th;
            } catch (Throwable th2) {
                lazySet(true);
                throw th2;
            }
        }
    }
}
