package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dq0 extends dz0 {
    public final pq2 b;

    public dq0(bd4 bd4Var, pq2 pq2Var) {
        super(bd4Var);
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        in3 in3Var = new in3();
        try {
            Object objA = this.b.a(in3Var);
            Objects.requireNonNull(objA, "The selector returned a null ObservableSource");
            qo2 qo2Var = (qo2) objA;
            qf0 qf0Var = new qf0(ik3Var);
            qo2Var.d(qf0Var);
            this.a.d(new t50(in3Var, qf0Var));
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
        }
    }
}
