package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class de2 extends dz0 {
    public final pq2 b;

    public de2(bd4 bd4Var, pq2 pq2Var) {
        super(bd4Var);
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        lj1 lj1VarA = l15.a();
        try {
            Object objA = this.b.a(lj1VarA);
            Objects.requireNonNull(objA, "The handler returned a null ObservableSource");
            qo2 qo2Var = (qo2) objA;
            n42 n42Var = new n42(ik3Var, lj1VarA, this.a);
            ik3Var.c(n42Var);
            qo2Var.d(n42Var.e);
            if (n42Var.b.getAndIncrement() == 0) {
                while (!d04.a((gc0) n42Var.f.get())) {
                    if (!n42Var.h) {
                        n42Var.h = true;
                        n42Var.g.d(n42Var);
                    }
                    if (n42Var.b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
