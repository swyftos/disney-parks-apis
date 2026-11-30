package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k81 implements gc0, Runnable {
    public final Runnable a;
    public final ms1 b;
    public volatile boolean c;

    public k81(Runnable runnable, ms1 ms1Var) {
        this.a = runnable;
        this.b = ms1Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.c = true;
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c) {
            return;
        }
        try {
            this.a.run();
        } catch (Throwable th) {
            this.c = true;
            this.b.c();
            ud0.g(th);
            throw th;
        }
    }
}
