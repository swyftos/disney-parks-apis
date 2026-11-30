package hk0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jh extends g {
    public final cp[] a;

    public jh(cp[] cpVarArr) {
        this.a = cpVarArr;
    }

    @Override // hk0.g
    public final void n(ck ckVar) {
        j2 j2Var = new j2();
        AtomicInteger atomicInteger = new AtomicInteger(this.a.length + 1);
        xm xmVar = new xm();
        j2Var.a(new lg(xmVar));
        ckVar.a(j2Var);
        for (cp cpVar : this.a) {
            if (j2Var.b) {
                return;
            }
            if (cpVar == null) {
                xmVar.d(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                ((g) cpVar).l(new ze(ckVar, j2Var, xmVar, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            xmVar.b(ckVar);
        }
    }
}
