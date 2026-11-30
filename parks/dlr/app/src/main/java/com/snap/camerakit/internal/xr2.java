package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xr2 implements Runnable {
    public final /* synthetic */ wn1 a;

    public xr2(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wn1 wn1Var = this.a;
        if (wn1Var.A == null) {
            return;
        }
        wn1Var.j(true);
        wn1Var.G.f(null);
        wn1Var.P.a(uf3.INFO, "Entering IDLE state");
        wn1Var.t.a(bt3.IDLE);
        lh2 lh2Var = wn1Var.b0;
        Object[] objArr = {wn1Var.E, wn1Var.G};
        lh2Var.getClass();
        for (int i = 0; i < 2; i++) {
            if (lh2Var.a.contains(objArr[i])) {
                wn1Var.k();
                return;
            }
        }
    }
}
