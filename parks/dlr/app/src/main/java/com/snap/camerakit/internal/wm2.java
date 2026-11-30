package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wm2 extends ec2 implements hx {
    public final /* synthetic */ b56 b;
    public final /* synthetic */ e34 c;
    public final /* synthetic */ u00 d;
    public final /* synthetic */ at3 e;
    public final /* synthetic */ cs1 f;
    public final /* synthetic */ gn4 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm2(b56 b56Var, e34 e34Var, u00 u00Var, at3 at3Var, cs1 cs1Var, gn4 gn4Var) {
        super(1);
        this.b = b56Var;
        this.c = e34Var;
        this.d = u00Var;
        this.e = at3Var;
        this.f = cs1Var;
        this.g = gn4Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        qy2 qy2Var = (qy2) obj;
        vc0.j(qy2Var, "lensCore");
        return new wd3(qy2Var, this.b, this.c.q0(new qc2(this.f, this.g)), this.d, h51.b, this.e);
    }
}
