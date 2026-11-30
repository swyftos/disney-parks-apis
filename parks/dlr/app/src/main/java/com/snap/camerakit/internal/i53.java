package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i53 implements Runnable {
    public final /* synthetic */ x20 a;

    public i53(x20 x20Var) {
        this.a = x20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.x.a == bt3.IDLE) {
            this.a.j.a(uf3.INFO, "CONNECTING as requested");
            x20.f(this.a, bt3.CONNECTING);
            x20.e(this.a);
        }
    }
}
