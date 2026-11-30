package com.snap.camerakit.internal;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ea0 implements Runnable, gc0 {
    public final Handler a;
    public final Runnable b;
    public volatile boolean c;

    public ea0(Handler handler, Runnable runnable) {
        this.a = handler;
        this.b = runnable;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.removeCallbacks(this);
        this.c = true;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } catch (Throwable th) {
            ud0.g(th);
        }
    }
}
