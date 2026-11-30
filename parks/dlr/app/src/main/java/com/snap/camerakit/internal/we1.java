package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class we1 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we1(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        sv0 sv0Var = this.b;
        gb2 gb2Var = sv0Var.a;
        oa0 oa0Var = new oa0(gb2Var, sv0Var);
        fu0.a.a("DefaultLensCore", "Created: " + oa0Var, new Object[0]);
        return new w41(oa0Var, gb2Var, sv0Var);
    }
}
