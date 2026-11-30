package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o3 implements md {
    public static final o3 a = new o3();

    @Override // com.snap.camerakit.internal.md
    public final boolean a(Object obj, Object obj2) {
        gp0 gp0Var = (gp0) obj;
        gp0 gp0Var2 = (gp0) obj2;
        vc0.j(gp0Var, "prev");
        vc0.j(gp0Var2, "curr");
        return vc0.f(gp0Var.a, gp0Var2.a) && gp0Var.a().equals(gp0Var2.a());
    }
}
