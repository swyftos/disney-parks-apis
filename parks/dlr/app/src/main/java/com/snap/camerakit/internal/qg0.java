package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qg0 implements pq2 {
    public final /* synthetic */ i06 a;
    public final /* synthetic */ lh4 b;

    public qg0(lh4 lh4Var, i06 i06Var) {
        this.a = i06Var;
        this.b = lh4Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Set set = (Set) obj;
        vc0.j(set, "old");
        if (!set.isEmpty()) {
            return wj3.m(set);
        }
        i06 i06Var = this.a;
        return i06Var instanceof bq5 ? this.b.b.b((bq5) i06Var).C(new pq2() { // from class: com.snap.camerakit.internal.t60
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj2) {
                k1 k1Var = (k1) obj2;
                vc0.j(k1Var, "p0");
                Set setSingleton = Collections.singleton(k1Var);
                vc0.i(setSingleton, "singleton(element)");
                return setSingleton;
            }
        }) : wj3.m(d30.a);
    }
}
