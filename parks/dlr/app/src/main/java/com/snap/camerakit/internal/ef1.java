package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ef1 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ rd3 b;

    public ef1(rd3 rd3Var, lg2 lg2Var) {
        this.b = rd3Var;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.d(this.a);
    }
}
