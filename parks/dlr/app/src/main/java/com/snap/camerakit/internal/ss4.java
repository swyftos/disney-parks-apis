package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ss4 extends ec2 implements hc {
    public final /* synthetic */ w25 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss4(w25 w25Var) {
        super(0);
        this.b = w25Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        af1 af1Var = new af1();
        af1Var.a = new zx4();
        af1 af1Var2 = new af1();
        af1Var2.a = new byte[0];
        sk0 sk0Var = new sk0();
        w25 w25Var = this.b;
        ui4 ui4Var = new ui4(w25Var.a, sk0Var, w25Var, af1Var, af1Var2);
        fu0.a.a("DefaultLensCore", "Created: " + ui4Var, new Object[0]);
        return ui4Var;
    }
}
