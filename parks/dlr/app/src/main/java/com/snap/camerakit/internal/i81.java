package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i81 implements pq2 {
    public final /* synthetic */ fj a;
    public final /* synthetic */ qe2 b;

    public i81(fj fjVar, qe2 qe2Var) {
        this.a = fjVar;
        this.b = qe2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        List list = (List) obj;
        vc0.j(list, "lenses");
        if (!list.isEmpty()) {
            st1 st1VarC = t54.c((gp0) wy4.o(list), t95.ASYNC, null, 30);
            my0 my0Var = this.a.c;
            List listSingletonList = Collections.singletonList(new j40(st1VarC, ((ou1) this.b).b));
            vc0.i(listSingletonList, "singletonList(element)");
            return my0Var.b(listSingletonList, pf2.b, tp2.b);
        }
        fu0.a.a("LensLayerLensCoreTransformer", "Unable to apply layer " + this.b.a() + ". Lens is not present in lensRepository.", new Object[0]);
        return wj3.m(y7.a);
    }
}
