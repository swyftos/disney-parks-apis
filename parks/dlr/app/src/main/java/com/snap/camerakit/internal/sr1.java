package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sr1 implements Runnable {
    public final p71 a;
    public final /* synthetic */ mt0 b;

    public sr1(mt0 mt0Var, p71 p71Var) {
        this.b = mt0Var;
        this.a = p71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.b;
        zh5 zh5VarK = mt0Var.k(mt0Var.o.e, false);
        if (zh5VarK == null) {
            return;
        }
        this.b.b.execute(new lh1(this, zh5VarK));
    }
}
