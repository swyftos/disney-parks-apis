package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class oo4 {
    public static boolean a(Object obj, pq2 pq2Var, j73 j73Var) {
        kz4 kz4Var;
        if (!(obj instanceof f72)) {
            return false;
        }
        try {
            Object obj2 = ((f72) obj).get();
            if (obj2 != null) {
                Object objA = pq2Var.a(obj2);
                Objects.requireNonNull(objA, "The mapper returned a null CompletableSource");
                kz4Var = (kz4) objA;
            } else {
                kz4Var = null;
            }
            if (kz4Var == null) {
                j73Var.c(m16.INSTANCE);
                j73Var.a();
            } else {
                ((ep4) kz4Var).m(j73Var);
            }
            return true;
        } catch (Throwable th) {
            lc4.a(th);
            j73Var.c(m16.INSTANCE);
            j73Var.a(th);
            return true;
        }
    }

    public static boolean b(Object obj, pq2 pq2Var, ik3 ik3Var) {
        dl1 dl1Var;
        if (!(obj instanceof f72)) {
            return false;
        }
        try {
            Object obj2 = ((f72) obj).get();
            if (obj2 != null) {
                Object objA = pq2Var.a(obj2);
                Objects.requireNonNull(objA, "The mapper returned a null SingleSource");
                dl1Var = (dl1) objA;
            } else {
                dl1Var = null;
            }
            if (dl1Var == null) {
                ik3Var.c(m16.INSTANCE);
                ik3Var.a();
            } else {
                dl1Var.d(new fl5(ik3Var));
            }
            return true;
        } catch (Throwable th) {
            lc4.a(th);
            ik3Var.c(m16.INSTANCE);
            ik3Var.a(th);
            return true;
        }
    }
}
