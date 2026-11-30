package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jl implements n3 {
    public static final jl a = new jl();

    @Override // com.snap.camerakit.internal.n3
    public final Object a(Object obj, Object obj2) {
        Set set = (Set) obj;
        qe2 qe2Var = (qe2) obj2;
        vc0.j(set, "set");
        vc0.j(qe2Var, "action");
        if (qe2Var instanceof ou1) {
            return bu5.e(set, qe2Var);
        }
        if (!(qe2Var instanceof a52)) {
            throw new vh3();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            qe2 qe2Var2 = (qe2) it.next();
            vc0.j(qe2Var2, "it");
            if (vc0.f(qe2Var2.a(), qe2Var.a())) {
                it.remove();
            }
        }
        return linkedHashSet;
    }
}
