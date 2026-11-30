package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ub4 implements Runnable {
    public final /* synthetic */ zh5 a;
    public final /* synthetic */ z75 b;

    public ub4(z75 z75Var, zh5 zh5Var) {
        this.b = z75Var;
        this.a = zh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.b.b;
        zh5 zh5Var = this.a;
        mr mrVar = mt0.E;
        mt0Var.q(zh5Var);
    }
}
