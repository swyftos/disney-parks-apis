package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y53 implements Runnable {
    public final /* synthetic */ jg1 a;
    public final /* synthetic */ z75 b;

    public y53(z75 z75Var, jg1 jg1Var) {
        this.b = z75Var;
        this.a = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.u.b(this.a);
    }
}
