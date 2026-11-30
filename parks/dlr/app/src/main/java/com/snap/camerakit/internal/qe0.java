package com.snap.camerakit.internal;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qe0 extends AbstractCollection {
    public final /* synthetic */ tq3 a;

    public qe0(tq3 tq3Var) {
        this.a = tq3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        tq3 tq3Var = this.a;
        Iterator it = tq3Var.d.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        tq3Var.d.clear();
        tq3Var.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        tq3 tq3Var = this.a;
        b73 b73VarB = tq3Var.c;
        if (b73VarB == null) {
            b73VarB = tq3Var.b();
            tq3Var.c = b73VarB;
        }
        Iterator it = ((lk4) b73VarB.values()).iterator();
        while (it.hasNext()) {
            if (((Collection) it.next()).contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new vc2(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.a.e;
    }
}
