package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class al3 {
    public static final d03 a(l45 l45Var) {
        vc0.j(l45Var, "$it");
        return (d03) l45Var.build();
    }

    public static final bd4 b(Set set) {
        vc0.j(set, "<this>");
        ArrayList arrayList = new ArrayList(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            final l45 l45Var = (l45) it.next();
            arrayList.add(bd4.s(new Callable() { // from class: com.snap.camerakit.internal.tk3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return al3.a(l45Var);
                }
            }).v0(ba3.a));
        }
        return bd4.H(arrayList).c0(oi4.a);
    }
}
