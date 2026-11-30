package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ya0 implements Runnable {
    public final /* synthetic */ c66 a;
    public final /* synthetic */ rd3 b;

    public ya0(rd3 rd3Var, c66 c66Var) {
        this.b = rd3Var;
        this.a = c66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.j(this.a);
    }
}
