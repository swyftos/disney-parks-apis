package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rs implements Runnable {
    public final /* synthetic */ mt0 a;

    public rs(mt0 mt0Var) {
        this.a = mt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.a;
        if (mt0Var.z) {
            return;
        }
        mt0Var.u.a();
    }
}
