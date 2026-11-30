package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hq implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ rd3 b;

    public hq(rd3 rd3Var, int i) {
        this.b = rd3Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.b(this.a);
    }
}
