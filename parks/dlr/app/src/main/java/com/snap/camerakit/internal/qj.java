package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qj extends ep4 {
    public final h34 a;

    public qj(h34 h34Var) {
        this.a = h34Var;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        gc0 gc0Var;
        m9 m9Var = new m9(j73Var);
        j73Var.c(m9Var);
        try {
            this.a.a(m9Var);
        } catch (Throwable th) {
            lc4.a(th);
            Object obj = m9Var.get();
            d04 d04Var = d04.DISPOSED;
            if (obj == d04Var || (gc0Var = (gc0) m9Var.getAndSet(d04Var)) == d04Var) {
                ud0.g(th);
                return;
            }
            try {
                m9Var.a.a(th);
            } finally {
                if (gc0Var != null) {
                    gc0Var.c();
                }
            }
        }
    }
}
