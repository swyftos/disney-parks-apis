package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f02 extends ec2 implements fv3 {
    public final /* synthetic */ fk1 b;
    public final /* synthetic */ qy2 c;
    public final /* synthetic */ fk1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f02(fk1 fk1Var, qy2 qy2Var, fk1 fk1Var2) {
        super(2);
        this.b = fk1Var;
        this.c = qy2Var;
        this.d = fk1Var2;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        vc0.j(str, "logPrefix");
        return this.b.e(new ul0(zBooleanValue)).k0(new gq1(this.c, str, this.d, this.b, zBooleanValue));
    }
}
