package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ya extends bd4 {
    public final bd4 a;

    public ya(bd4 bd4Var) {
        this.a = bd4Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        qo2 qo2Var = this.a;
        iw3 iw3Var = iw3.a;
        if (!(qo2Var instanceof f72)) {
            qo2Var.d(new g1(ik3Var));
            return;
        }
        try {
            Object obj = ((f72) qo2Var).get();
            at2 at2Var = obj != null ? (at2) iw3Var.a(obj) : null;
            if (at2Var != null) {
                ((wj0) at2Var).i(new wu4(ik3Var));
            } else {
                ik3Var.c(m16.INSTANCE);
                ik3Var.a();
            }
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
