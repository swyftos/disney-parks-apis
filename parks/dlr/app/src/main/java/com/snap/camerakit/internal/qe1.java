package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qe1 extends ec2 implements hc {
    public final /* synthetic */ gy3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe1(gy3 gy3Var) {
        super(0);
        this.b = gy3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        q41 q41Var = new q41(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + q41Var, new Object[0]);
        return q41Var;
    }
}
