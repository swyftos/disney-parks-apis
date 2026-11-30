package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o14 implements Runnable {
    public final /* synthetic */ z75 a;

    public o14(z75 z75Var) {
        this.a = z75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.a.b;
        mt0Var.z = true;
        ir3 ir3Var = mt0Var.u;
        tb2 tb2Var = mt0Var.s;
        ir3Var.a(tb2Var.a, tb2Var.b, tb2Var.c);
    }
}
