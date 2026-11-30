package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class re0 extends ep4 {
    public final jz4 a;

    public re0(jz4 jz4Var) {
        this.a = jz4Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        ti tiVarD = gc0.d();
        j73Var.c(tiVarD);
        if (tiVarD.o()) {
            return;
        }
        try {
            this.a.run();
            if (tiVarD.o()) {
                return;
            }
            j73Var.a();
        } catch (Throwable th) {
            lc4.a(th);
            if (tiVarD.o()) {
                ud0.g(th);
            } else {
                j73Var.a(th);
            }
        }
    }
}
