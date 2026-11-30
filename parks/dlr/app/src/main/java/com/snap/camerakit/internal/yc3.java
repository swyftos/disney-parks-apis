package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yc3 implements Runnable {
    public final x23 a;
    public final wj0 b;

    public yc3(x23 x23Var, wj0 wj0Var) {
        this.a = x23Var;
        this.b = wj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.i(this.a);
    }
}
