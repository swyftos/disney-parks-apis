package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wg5 implements Runnable {
    public final /* synthetic */ uq5 a;

    public wg5(uq5 uq5Var) {
        this.a = uq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uq5 uq5Var = this.a;
        hj4 hj4Var = uq5Var.b;
        hj4Var.b(new w65(uq5Var));
        hj4Var.a();
    }
}
