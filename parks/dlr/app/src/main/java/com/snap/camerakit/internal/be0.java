package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class be0 extends pr3 implements Callable {
    public be0(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.c = Thread.currentThread();
        try {
            try {
                this.a.run();
                return null;
            } finally {
                lazySet(pr3.d);
                this.c = null;
            }
        } catch (Throwable th) {
            ud0.g(th);
            throw th;
        }
    }
}
