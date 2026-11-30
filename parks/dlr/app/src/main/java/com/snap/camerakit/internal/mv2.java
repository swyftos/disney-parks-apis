package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mv2 implements Runnable {
    public final /* synthetic */ x20 a;

    public mv2(x20 x20Var) {
        this.a = x20Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x20 x20Var = this.a;
        x20Var.q = null;
        x20Var.j.a(uf3.INFO, "CONNECTING after backoff");
        x20.f(this.a, bt3.CONNECTING);
        x20.e(this.a);
    }
}
