package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public final class nf5 implements Runnable {
    public final /* synthetic */ zb4 a;

    public nf5(zb4 zb4Var, yq2 yq2Var) {
        this.a = zb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.a.c(lg2.o.e("Keepalive failed. The connection is likely gone"));
    }
}
