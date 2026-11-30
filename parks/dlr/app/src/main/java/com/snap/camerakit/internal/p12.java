package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p12 implements pq2 {
    public final /* synthetic */ qb4 a;

    public p12(qb4 qb4Var) {
        this.a = qb4Var;
    }

    public static final void b(qb4 qb4Var, oj5 oj5Var) {
        vc0.j(qb4Var, "this$0");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(qb4Var.a.a(qb4Var)));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(mm2 mm2Var) {
        vc0.j(mm2Var, "request");
        Set set = ux4.a;
        if (!(mm2Var instanceof j22) || !(((j22) mm2Var).b instanceof q8)) {
            return lt5.a;
        }
        final qb4 qb4Var = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.o12
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                p12.b(qb4Var, oj5Var);
            }
        });
    }
}
