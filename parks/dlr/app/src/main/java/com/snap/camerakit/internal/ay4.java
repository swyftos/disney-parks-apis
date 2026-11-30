package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ay4 implements Runnable {
    public final /* synthetic */ z75 a;

    public ay4(z75 z75Var) {
        this.a = z75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.a.b;
        if (mt0Var.z) {
            return;
        }
        mt0Var.u.a();
    }
}
