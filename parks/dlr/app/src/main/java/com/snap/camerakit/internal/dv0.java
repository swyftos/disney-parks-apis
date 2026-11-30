package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dv0 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ ee b;

    public dv0(ee eeVar, lg2 lg2Var) {
        this.b = eeVar;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nd0 nd0Var = this.b.f;
        lg2 lg2Var = this.a;
        nd0Var.e(lg2Var.b, lg2Var.c);
    }
}
