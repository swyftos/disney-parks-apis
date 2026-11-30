package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oy0 implements gc0, Runnable {
    public final Runnable a;
    public final ms1 b;
    public Thread c;

    public oy0(Runnable runnable, ms1 ms1Var) {
        this.a = runnable;
        this.b = ms1Var;
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        if (this.c == Thread.currentThread()) {
            ms1 ms1Var = this.b;
            if (ms1Var instanceof s63) {
                s63 s63Var = (s63) ms1Var;
                if (s63Var.b) {
                    return;
                }
                s63Var.b = true;
                s63Var.a.shutdown();
                return;
            }
        }
        this.b.c();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.b.o();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c = Thread.currentThread();
        try {
            this.a.run();
            c();
            this.c = null;
        } catch (Throwable th) {
            try {
                ud0.g(th);
                throw th;
            } catch (Throwable th2) {
                c();
                this.c = null;
                throw th2;
            }
        }
    }
}
