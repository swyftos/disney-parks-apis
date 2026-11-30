package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class w30 {
    public static final dl1 a(final hc hcVar, final y22 y22Var, final wj3 wj3Var) {
        vc0.j(hcVar, "$shouldSubscribe");
        vc0.j(y22Var, "$scheduler");
        vc0.j(wj3Var, "upstream");
        return new dl1() { // from class: com.snap.camerakit.internal.v30
            @Override // com.snap.camerakit.internal.dl1
            public final void d(p1 p1Var) {
                w30.c(hcVar, wj3Var, y22Var, p1Var);
            }
        };
    }

    public static final wj3 b(dk3 dk3Var, final y22 y22Var) {
        final ym2 ym2Var = ym2.b;
        vc0.j(y22Var, "scheduler");
        return dk3Var.j(new d56() { // from class: com.snap.camerakit.internal.u30
            @Override // com.snap.camerakit.internal.d56
            public final dl1 a(wj3 wj3Var) {
                return w30.a(ym2Var, y22Var, wj3Var);
            }
        });
    }

    public static final void c(hc hcVar, wj3 wj3Var, y22 y22Var, p1 p1Var) {
        vc0.j(hcVar, "$shouldSubscribe");
        vc0.j(wj3Var, "$upstream");
        vc0.j(y22Var, "$scheduler");
        vc0.j(p1Var, "observer");
        if (((Boolean) hcVar.a()).booleanValue()) {
            wj3Var.t(y22Var).d(p1Var);
        } else {
            wj3Var.d(p1Var);
        }
    }
}
