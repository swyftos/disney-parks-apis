package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ni1 implements b31 {
    public final /* synthetic */ qe2 a;

    public ni1(qe2 qe2Var) {
        this.a = qe2Var;
    }

    @Override // com.snap.camerakit.internal.b31
    public final boolean b(Object obj) {
        List list = (List) obj;
        vc0.j(list, "applied");
        qe2 qe2Var = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (vc0.f(((st1) it.next()).a, qe2Var.a())) {
                return false;
            }
        }
        return true;
    }
}
