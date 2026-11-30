package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pn implements Runnable {
    public final a84 a;

    public pn(a84 a84Var) {
        this.a = a84Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a84 a84Var = this.a;
        for (m63 m63Var : a84Var.r) {
            m63Var.n(true);
            dg3 dg3Var = m63Var.i;
            if (dg3Var != null) {
                dg3Var.d(m63Var.e);
                m63Var.i = null;
                m63Var.h = null;
            }
        }
        a84Var.k.f();
    }
}
