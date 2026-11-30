package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f1 implements z04 {
    public static final f1 a = new f1();

    @Override // com.snap.camerakit.internal.z04
    public final bd4 a(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        return b(xm0Var) instanceof gg5 ? bd4.j0(t7.a) : bd4.j0(j16.a);
    }

    @Override // com.snap.camerakit.internal.z04
    public final gr b(xm0 xm0Var) {
        vc0.j(xm0Var, "payload");
        return xm0Var instanceof ar5 ? ((ar5) xm0Var).b : ea4.a;
    }

    @Override // com.snap.camerakit.internal.z04
    public final wj0 c(fl2 fl2Var) {
        vc0.j(fl2Var, "request");
        gr grVarB = b(fl2Var.a);
        return grVarB instanceof gg5 ? wj0.j(new jx4(grVarB, fl2Var.a)) : q23.a;
    }
}
