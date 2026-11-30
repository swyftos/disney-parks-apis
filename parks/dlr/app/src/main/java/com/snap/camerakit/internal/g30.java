package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g30 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ ug3 b;
    public final /* synthetic */ jg1 c;
    public final /* synthetic */ mt0 d;

    public g30(mt0 mt0Var, lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        this.d = mt0Var;
        this.a = lg2Var;
        this.b = ug3Var;
        this.c = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.d;
        mt0Var.z = true;
        mt0Var.u.a(this.a, this.b, this.c);
    }
}
