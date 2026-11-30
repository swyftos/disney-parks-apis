package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pr4 extends ec2 implements hx {
    public final /* synthetic */ q15 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr4(q15 q15Var) {
        super(1);
        this.b = q15Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        o00 o00Var = (o00) obj;
        vc0.j(o00Var, "rectangle");
        ik3 ik3Var = (ik3) this.b.c.get();
        if (ik3Var != null) {
            ik3Var.a(o00Var);
        }
        return u92.a;
    }
}
