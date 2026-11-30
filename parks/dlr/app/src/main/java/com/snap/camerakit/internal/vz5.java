package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vz5 extends ec2 implements hx {
    public static final vz5 b = new vz5();

    public vz5() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        u86 u86Var = (u86) obj;
        vc0.j(u86Var, "result");
        if (!(u86Var instanceof wo5)) {
            return new m00(0);
        }
        wo5 wo5Var = (wo5) u86Var;
        return wo5Var.b.length() > 0 ? new nf(wo5Var.a, wo5Var.b, wo5Var.c) : new l5(wo5Var.a, wo5Var.c);
    }
}
