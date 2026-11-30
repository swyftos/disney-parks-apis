package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r5 implements Runnable {
    public final /* synthetic */ ic2 a;
    public final /* synthetic */ rd3 b;

    public r5(rd3 rd3Var, ic2 ic2Var) {
        this.b = rd3Var;
        this.a = ic2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.f(this.a);
    }
}
