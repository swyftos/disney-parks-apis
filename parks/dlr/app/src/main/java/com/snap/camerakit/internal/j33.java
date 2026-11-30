package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j33 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ jg1 b;
    public final /* synthetic */ io3 c;

    public j33(io3 io3Var, lg2 lg2Var, jg1 jg1Var) {
        this.c = io3Var;
        this.a = lg2Var;
        this.b = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.c(this.a, this.b);
    }
}
