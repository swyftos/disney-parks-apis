package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j24 implements Runnable {
    public final Runnable a;
    public final tm2 b;

    public j24(Runnable runnable, tm2 tm2Var) {
        vc0.j(runnable, "action");
        this.a = runnable;
        this.b = tm2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } finally {
            this.b.a();
        }
    }
}
