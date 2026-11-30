package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a1 extends bd4 {
    public final Object a;
    public final pq2 b;

    public a1(Object obj, pq2 pq2Var) {
        this.a = obj;
        this.b = pq2Var;
    }

    @Override // com.snap.camerakit.internal.bd4
    public final void d0(ik3 ik3Var) {
        try {
            Object objA = this.b.a(this.a);
            Objects.requireNonNull(objA, "The mapper returned a null ObservableSource");
            qo2 qo2Var = (qo2) objA;
            if (!(qo2Var instanceof f72)) {
                qo2Var.d(ik3Var);
                return;
            }
            try {
                Object obj = ((f72) qo2Var).get();
                if (obj == null) {
                    ik3Var.c(m16.INSTANCE);
                    ik3Var.a();
                } else {
                    f46 f46Var = new f46(ik3Var, obj);
                    ik3Var.c(f46Var);
                    f46Var.run();
                }
            } catch (Throwable th) {
                lc4.a(th);
                ik3Var.c(m16.INSTANCE);
                ik3Var.a(th);
            }
        } catch (Throwable th2) {
            lc4.a(th2);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th2);
        }
    }
}
