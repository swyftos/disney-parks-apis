package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dp0 extends ep4 {
    public final Callable a;

    public dp0(Callable callable) {
        this.a = callable;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        ti tiVarD = gc0.d();
        j73Var.c(tiVarD);
        try {
            this.a.call();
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
