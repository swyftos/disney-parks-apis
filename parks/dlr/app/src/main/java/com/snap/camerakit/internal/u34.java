package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u34 extends bd4 implements f72 {
    public final Callable a;

    public u34(Callable callable) {
        this.a = callable;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        vo5 vo5Var = new vo5(ik3Var);
        ik3Var.c(vo5Var);
        if (vo5Var.o()) {
            return;
        }
        try {
            Object objCall = this.a.call();
            if (objCall == null) {
                throw z14.a("Callable returned a null value.");
            }
            er3 er3Var = z14.a;
            vo5Var.d(objCall);
        } catch (Throwable th) {
            lc4.a(th);
            if (vo5Var.o()) {
                ud0.g(th);
            } else {
                ik3Var.a(th);
            }
        }
    }

    @Override // com.snap.camerakit.internal.f72
    public final Object get() throws Exception {
        Object objCall = this.a.call();
        if (objCall == null) {
            throw z14.a("The Callable returned a null value.");
        }
        er3 er3Var = z14.a;
        return objCall;
    }
}
