package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tf implements Runnable {
    public final /* synthetic */ hw1 a;
    public final /* synthetic */ rd3 b;

    public tf(rd3 rd3Var, hw1 hw1Var) {
        this.b = rd3Var;
        this.a = hw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.i(this.a);
    }
}
