package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fx4 extends ec2 implements hx {
    public final /* synthetic */ g53 b;
    public final /* synthetic */ vl5 c;
    public final /* synthetic */ bd4 d;
    public final /* synthetic */ sc3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx4(g53 g53Var, vl5 vl5Var, bd4 bd4Var, sc3 sc3Var) {
        super(1);
        this.b = g53Var;
        this.c = vl5Var;
        this.d = bd4Var;
        this.e = sc3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new gy3(gb2Var, this.b, this.c, this.d, this.e);
    }
}
