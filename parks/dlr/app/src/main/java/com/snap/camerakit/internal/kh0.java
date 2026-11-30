package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kh0 implements Runnable {
    public final Runnable a;
    public final l2 b;

    public kh0(Runnable runnable, l2 l2Var) {
        vc0.j(runnable, "actualRunnable");
        vc0.j(l2Var, "callsite");
        this.a = runnable;
        this.b = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ds3 ds3Var = d45.a;
            l2 l2Var = this.b;
            vc0.j(l2Var, "callsite");
            d45.a.a(new du4(l2Var));
            this.a.run();
        } finally {
            d45.a.a(fk4.b);
        }
    }
}
