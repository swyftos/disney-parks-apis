package com.snap.camerakit.internal;

import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class g9 {
    public static final iz0 a(final xz3 xz3Var, bd4 bd4Var, a5 a5Var) {
        return bd4.K(new f72() { // from class: com.snap.camerakit.internal.f9
            @Override // com.snap.camerakit.internal.f72
            public final Object get() {
                return g9.b(xz3Var);
            }
        }).R(a5Var.g).M(new rq0(bd4Var.e(p.a)));
    }

    public static final qo2 b(Set set) {
        vc0.j(set, "$this_delayUntilSteaming");
        return al3.b(set);
    }
}
