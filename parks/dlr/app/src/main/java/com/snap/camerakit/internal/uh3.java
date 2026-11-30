package com.snap.camerakit.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uh3 implements pq2 {
    public final /* synthetic */ st1 a;

    public uh3(st1 st1Var) {
        this.a = st1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        boolean z;
        List list = (List) obj;
        vc0.j(list, "result");
        st1 st1Var = this.a;
        if (list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (vc0.f(((st1) it.next()).a, st1Var.a)) {
                    z = true;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
