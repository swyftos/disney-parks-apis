package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q7 extends ec2 implements hx {
    public final /* synthetic */ rk3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(rk3 rk3Var) {
        super(1);
        this.b = rk3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new ga4(gb2Var, this.b);
    }
}
