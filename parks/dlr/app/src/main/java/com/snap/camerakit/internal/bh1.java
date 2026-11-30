package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bh1 extends ec2 implements hx {
    public final /* synthetic */ vl5 b;
    public final /* synthetic */ ab c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh1(vl5 vl5Var, ab abVar) {
        super(1);
        this.b = vl5Var;
        this.c = abVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return new c70(gb2Var, this.b, this.c);
    }
}
