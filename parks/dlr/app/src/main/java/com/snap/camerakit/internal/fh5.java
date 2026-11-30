package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fh5 extends ec2 implements hx {
    public final /* synthetic */ vl5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh5(vl5 vl5Var) {
        super(1);
        this.b = vl5Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new lh4(gb2Var, this.b, t1.b);
    }
}
