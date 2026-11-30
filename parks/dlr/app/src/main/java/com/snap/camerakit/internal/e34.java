package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e34 extends bd4 {
    public final u0 a;

    public e34(u0 u0Var) {
        this.a = u0Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        bs3 bs3Var = new bs3(ik3Var);
        ik3Var.c(bs3Var);
        try {
            this.a.a(bs3Var);
        } catch (Throwable th) {
            lc4.a(th);
            if (bs3Var.b(th)) {
                return;
            }
            ud0.g(th);
        }
    }
}
