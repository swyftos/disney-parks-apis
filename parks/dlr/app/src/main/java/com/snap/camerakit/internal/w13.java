package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w13 implements Runnable {
    public final /* synthetic */ tm3 a;

    public w13(tm3 tm3Var) {
        this.a = tm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wn1 wn1Var = this.a.b;
        wn1Var.o.c();
        if (wn1Var.z) {
            wn1Var.y.a.c();
        }
    }
}
