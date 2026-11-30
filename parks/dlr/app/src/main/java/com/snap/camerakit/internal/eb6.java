package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class eb6 implements mo2 {
    public final /* synthetic */ m71 a;

    public eb6(m71 m71Var) {
        this.a = m71Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        a13 a13Var = (a13) obj;
        vc0.j(a13Var, "locationRequest");
        x53 x53Var = (x53) this.a.c.getValue();
        x53Var.getClass();
        er3 er3Var = z14.a;
        if (x53Var.h) {
            return;
        }
        if (x53Var.k != 0) {
            throw new IllegalStateException("offer() should not be called in fusion mode!");
        }
        if (x53Var.g.offer(a13Var)) {
            x53Var.K();
        }
    }
}
