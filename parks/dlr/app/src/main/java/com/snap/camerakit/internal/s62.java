package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s62 extends ec2 implements hc {
    public final /* synthetic */ ng2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s62(ng2 ng2Var) {
        super(0);
        this.b = ng2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ow1 ow1Var = new ow1(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + ow1Var, new Object[0]);
        return ow1Var;
    }
}
