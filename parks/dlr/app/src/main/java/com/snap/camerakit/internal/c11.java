package com.snap.camerakit.internal;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class c11 {
    public static boolean a(mx3 mx3Var, ku3 ku3Var, pq2 pq2Var) {
        if (!(mx3Var instanceof f72)) {
            return false;
        }
        try {
            Object obj = ((f72) mx3Var).get();
            if (obj == null) {
                ku3Var.d(bd0.INSTANCE);
                ku3Var.a();
                return true;
            }
            try {
                Object objA = pq2Var.a(obj);
                Objects.requireNonNull(objA, "The mapper returned a null Publisher");
                mx3 mx3Var2 = (mx3) objA;
                if (mx3Var2 instanceof f72) {
                    try {
                        Object obj2 = ((f72) mx3Var2).get();
                        if (obj2 == null) {
                            ku3Var.d(bd0.INSTANCE);
                            ku3Var.a();
                            return true;
                        }
                        ku3Var.d(new c24(ku3Var, obj2));
                    } catch (Throwable th) {
                        lc4.a(th);
                        ku3Var.d(bd0.INSTANCE);
                        ku3Var.a(th);
                        return true;
                    }
                } else {
                    mx3Var2.b(ku3Var);
                }
                return true;
            } catch (Throwable th2) {
                lc4.a(th2);
                ku3Var.d(bd0.INSTANCE);
                ku3Var.a(th2);
                return true;
            }
        } catch (Throwable th3) {
            lc4.a(th3);
            ku3Var.d(bd0.INSTANCE);
            ku3Var.a(th3);
            return true;
        }
    }
}
