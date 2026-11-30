package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dk3 extends wj3 {
    public final Callable a;

    public dk3(Callable callable) {
        this.a = callable;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        ti tiVarD = gc0.d();
        p1Var.c(tiVarD);
        if (tiVarD.o()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            Objects.requireNonNull(objCall, "The callable returned a null value");
            if (tiVarD.o()) {
                return;
            }
            p1Var.b(objCall);
        } catch (Throwable th) {
            lc4.a(th);
            if (tiVarD.o()) {
                ud0.g(th);
            } else {
                p1Var.a(th);
            }
        }
    }
}
