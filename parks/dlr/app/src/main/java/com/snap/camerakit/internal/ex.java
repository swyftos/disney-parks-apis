package com.snap.camerakit.internal;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ex implements Runnable, gc0 {
    public final Handler a;
    public final Runnable b;
    public volatile boolean c;

    public ex(Handler handler, Runnable runnable) {
        this.a = handler;
        this.b = runnable;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c = true;
        this.a.removeCallbacks(this);
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.run();
    }
}
