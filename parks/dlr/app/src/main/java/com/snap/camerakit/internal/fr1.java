package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fr1 extends ec2 implements hx {
    public final /* synthetic */ t3 b;
    public final /* synthetic */ lk c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr1(t3 t3Var, lk lkVar) {
        super(1);
        this.b = t3Var;
        this.c = lkVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "it");
        return new l76(gb2Var, this.b, this.c);
    }
}
