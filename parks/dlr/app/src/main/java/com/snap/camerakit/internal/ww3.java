package com.snap.camerakit.internal;

import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ww3 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ wj4 b;

    public ww3(wj4 wj4Var, lg2 lg2Var) {
        this.b = wj4Var;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wj4 wj4Var = this.b;
        lg2 lg2Var = this.a;
        wj4Var.getClass();
        wn1.e0.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{wj4Var.c.a, lg2Var});
        lo loVar = wj4Var.c.R;
        if (loVar.a.get() == wn1.i0) {
            loVar.g(null);
        }
        wn1 wn1Var = wj4Var.c;
        cz czVar = wn1Var.S;
        cz czVar2 = cz.ERROR;
        if (czVar != czVar2) {
            wn1Var.P.b(uf3.WARNING, "Failed to resolve name: {0}", lg2Var);
            wj4Var.c.S = czVar2;
        }
        tm3 tm3Var = wj4Var.a;
        if (tm3Var != wj4Var.c.A) {
            return;
        }
        tm3Var.a.b.c(lg2Var);
    }
}
