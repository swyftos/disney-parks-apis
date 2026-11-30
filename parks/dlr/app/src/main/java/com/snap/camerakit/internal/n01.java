package com.snap.camerakit.internal;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n01 extends ae2 implements f72 {
    public final Callable b;

    public n01(Callable callable) {
        this.b = callable;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        bz5 bz5Var = new bz5(ku3Var);
        ku3Var.d(bz5Var);
        try {
            Object objCall = this.b.call();
            Objects.requireNonNull(objCall, "The callable returned a null value");
            bz5Var.e(objCall);
        } catch (Throwable th) {
            lc4.a(th);
            if (bz5Var.get() == 4) {
                ud0.g(th);
            } else {
                ku3Var.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() throws Exception {
        Object objCall = this.b.call();
        Objects.requireNonNull(objCall, "The callable returned a null value");
        return objCall;
    }
}
