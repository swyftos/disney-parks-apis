package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ez0 extends ep4 {
    public final Runnable a;

    public ez0(Runnable runnable) {
        this.a = runnable;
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
