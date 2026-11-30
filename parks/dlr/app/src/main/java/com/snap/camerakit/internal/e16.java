package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e16 extends ec2 implements hx {
    public final /* synthetic */ rk3 b;
    public final /* synthetic */ af1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e16(rk3 rk3Var, af1 af1Var) {
        super(1);
        this.b = rk3Var;
        this.c = af1Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new od1(gb2Var, this.b, (mo2) this.c.a);
    }
}
