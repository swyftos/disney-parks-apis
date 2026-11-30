package hk0;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ej extends g {
    public final Iterable a;

    public ej(List list) {
        this.a = list;
    }

    @Override // hk0.g
    public final void n(ck ckVar) {
        j2 j2Var = new j2();
        AtomicInteger atomicInteger = new AtomicInteger(1);
        gi giVar = new gi(ckVar, j2Var, atomicInteger);
        ckVar.a(giVar);
        try {
            Iterator it = this.a.iterator();
            Objects.requireNonNull(it, "The source iterator returned is null");
            Iterator it2 = it;
            while (!j2Var.b) {
                try {
                    if (!it2.hasNext()) {
                        giVar.onComplete();
                        return;
                    }
                    if (j2Var.b) {
                        return;
                    }
                    try {
                        Object next = it2.next();
                        Objects.requireNonNull(next, "The iterator returned a null CompletableSource");
                        cp cpVar = (cp) next;
                        if (j2Var.b) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        ((g) cpVar).l(giVar);
                    } catch (Throwable th) {
                        gd.a(th);
                        j2Var.b();
                        giVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    gd.a(th2);
                    j2Var.b();
                    giVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            gd.a(th3);
            ckVar.onError(th3);
        }
    }
}
