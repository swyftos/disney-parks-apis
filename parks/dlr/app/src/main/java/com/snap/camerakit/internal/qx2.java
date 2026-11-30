package com.snap.camerakit.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qx2 extends ep4 {
    public final Collection a;

    public qx2(Collection collection) {
        this.a = collection;
    }

    @Override // com.snap.camerakit.internal.ep4
    public final void o(j73 j73Var) {
        nj1 nj1Var = new nj1();
        AtomicInteger atomicInteger = new AtomicInteger(1);
        kn2 kn2Var = new kn2(j73Var, nj1Var, atomicInteger);
        j73Var.c(kn2Var);
        try {
            Iterator it = this.a.iterator();
            Objects.requireNonNull(it, "The source iterator returned is null");
            Iterator it2 = it;
            while (!nj1Var.b) {
                try {
                    if (!it2.hasNext()) {
                        kn2Var.a();
                        return;
                    }
                    if (nj1Var.b) {
                        return;
                    }
                    try {
                        Object next = it2.next();
                        Objects.requireNonNull(next, "The iterator returned a null CompletableSource");
                        kz4 kz4Var = (kz4) next;
                        if (nj1Var.b) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        ((ep4) kz4Var).m(kn2Var);
                    } catch (Throwable th) {
                        lc4.a(th);
                        nj1Var.c();
                        kn2Var.a(th);
                        return;
                    }
                } catch (Throwable th2) {
                    lc4.a(th2);
                    nj1Var.c();
                    kn2Var.a(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            lc4.a(th3);
            j73Var.a(th3);
        }
    }
}
