package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xd implements Runnable {
    public final /* synthetic */ wn1 a;

    public xd(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.P.a(uf3.INFO, "Entering SHUTDOWN state");
        this.a.t.a(bt3.SHUTDOWN);
    }
}
