package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ee1 extends wj0 {
    public final py1 a;

    public ee1(py1 py1Var) {
        this.a = py1Var;
    }

    @Override // com.snap.camerakit.internal.wj0
    public final void l(k41 k41Var) {
        gc0 gc0Var;
        d41 d41Var = new d41(k41Var);
        k41Var.c(d41Var);
        try {
            this.a.a(d41Var);
        } catch (Throwable th) {
            lc4.a(th);
            Object obj = d41Var.get();
            d04 d04Var = d04.DISPOSED;
            if (obj == d04Var || (gc0Var = (gc0) d41Var.getAndSet(d04Var)) == d04Var) {
                ud0.g(th);
                return;
            }
            try {
                d41Var.a.a(th);
            } finally {
                if (gc0Var != null) {
                    gc0Var.c();
                }
            }
        }
    }
}
