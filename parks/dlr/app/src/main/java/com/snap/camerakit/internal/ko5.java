package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ko5 extends wj0 implements f72 {
    public final Callable a;

    public ko5(Callable callable) {
        this.a = callable;
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() {
        return this.a.call();
    }

    @Override // com.snap.camerakit.internal.wj0
    public final void l(k41 k41Var) {
        ti tiVarD = gc0.d();
        k41Var.c(tiVarD);
        if (tiVarD.o()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            if (tiVarD.o()) {
                return;
            }
            if (objCall == null) {
                k41Var.a();
            } else {
                k41Var.b(objCall);
            }
        } catch (Throwable th) {
            lc4.a(th);
            if (tiVarD.o()) {
                ud0.g(th);
            } else {
                k41Var.a(th);
            }
        }
    }
}
