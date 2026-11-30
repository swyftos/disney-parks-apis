package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bj2 implements Runnable {
    public final /* synthetic */ jg1 a;
    public final /* synthetic */ io3 b;

    public bj2(io3 io3Var, jg1 jg1Var) {
        this.b = io3Var;
        this.a = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.b(this.a);
    }
}
