package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e51 implements Runnable {
    public final /* synthetic */ rd3 a;

    public e51(rd3 rd3Var) {
        this.a = rd3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.c.flush();
    }
}
