package hk0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class de extends g {
    public final cp[] a;

    public de(cp[] cpVarArr) {
        this.a = cpVarArr;
    }

    @Override // hk0.g
    public final void n(ck ckVar) {
        j2 j2Var = new j2();
        ed edVar = new ed(ckVar, new AtomicBoolean(), j2Var, this.a.length + 1);
        ckVar.a(edVar);
        for (cp cpVar : this.a) {
            if (j2Var.b) {
                return;
            }
            if (cpVar == null) {
                j2Var.b();
                edVar.onError(new NullPointerException("A completable source is null"));
                return;
            }
            ((g) cpVar).l(edVar);
        }
        edVar.onComplete();
    }
}
