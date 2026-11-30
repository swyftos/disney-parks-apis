package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zm0 {
    public static final rh a(int i, Class cls, boolean z, hx hxVar, y22 y22Var, boolean z2, boolean z3, boolean z4) {
        vc0.j(hxVar, "asyncLayoutInflaterFactory");
        return new rh(i, cls, z, hxVar, y22Var, z2, z3, z4);
    }

    public static final qo2 b(y22 y22Var, bd4 bd4Var) {
        vc0.j(y22Var, "$mainScheduler");
        vc0.j(bd4Var, "upstream");
        return bd4Var.r0().B0().I(new qz0(y22Var, u20.b));
    }

    public static final zq4 c(final o70 o70Var) {
        vc0.j(o70Var, "mainScheduler");
        return new zq4() { // from class: com.snap.camerakit.internal.ym0
            @Override // com.snap.camerakit.internal.zq4
            public final qo2 a(bd4 bd4Var) {
                return zm0.b(o70Var, bd4Var);
            }
        };
    }
}
