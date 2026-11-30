package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class je extends ec2 implements hc {
    public final /* synthetic */ ro b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(ro roVar) {
        super(0);
        this.b = roVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ro roVar = this.b;
        lj1 lj1Var = roVar.c;
        s32 s32VarF0 = bd4.E(bd4.j0(Boolean.FALSE), roVar.b).f0();
        vc0.k(lj1Var, "source1");
        return bd4.u(va1.a, s32VarF0, lj1Var).v0(new k4(this.b)).t0();
    }
}
