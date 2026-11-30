package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jx0 extends ec2 implements hx {
    public final /* synthetic */ vl5 b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ sc3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx0(vl5 vl5Var, Integer num, sc3 sc3Var) {
        super(1);
        this.b = vl5Var;
        this.c = num;
        this.d = sc3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new sv0(gb2Var, this.b, this.c, this.d);
    }
}
