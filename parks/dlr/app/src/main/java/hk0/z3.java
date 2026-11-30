package hk0;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class z3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(qo qoVar, k3 k3Var, ck ckVar) {
        cp cpVar;
        if (!(qoVar instanceof y)) {
            return false;
        }
        try {
            Object obj = ((y) qoVar).get();
            if (obj != null) {
                Object objApply = k3Var.apply(obj);
                Objects.requireNonNull(objApply, "The mapper returned a null CompletableSource");
                cpVar = (cp) objApply;
            } else {
                cpVar = null;
            }
            if (cpVar == null) {
                ckVar.a(ek.INSTANCE);
                ckVar.onComplete();
            } else {
                ((g) cpVar).l(ckVar);
            }
            return true;
        } catch (Throwable th) {
            gd.a(th);
            ckVar.a(ek.INSTANCE);
            ckVar.onError(th);
            return true;
        }
    }
}
