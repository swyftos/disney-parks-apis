package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ra {
    public static boolean a(qo2 qo2Var, ik3 ik3Var, pq2 pq2Var) {
        if (!(qo2Var instanceof f72)) {
            return false;
        }
        try {
            Object obj = ((f72) qo2Var).get();
            if (obj == null) {
                ik3Var.c(m16.INSTANCE);
                ik3Var.a();
                return true;
            }
            try {
                Object objA = pq2Var.a(obj);
                Objects.requireNonNull(objA, "The mapper returned a null ObservableSource");
                qo2 qo2Var2 = (qo2) objA;
                if (qo2Var2 instanceof f72) {
                    try {
                        Object obj2 = ((f72) qo2Var2).get();
                        if (obj2 == null) {
                            ik3Var.c(m16.INSTANCE);
                            ik3Var.a();
                            return true;
                        }
                        f46 f46Var = new f46(ik3Var, obj2);
                        ik3Var.c(f46Var);
                        f46Var.run();
                    } catch (Throwable th) {
                        lc4.a(th);
                        ik3Var.c(m16.INSTANCE);
                        ik3Var.a(th);
                        return true;
                    }
                } else {
                    qo2Var2.d(ik3Var);
                }
                return true;
            } catch (Throwable th2) {
                lc4.a(th2);
                ik3Var.c(m16.INSTANCE);
                ik3Var.a(th2);
                return true;
            }
        } catch (Throwable th3) {
            lc4.a(th3);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th3);
            return true;
        }
    }
}
