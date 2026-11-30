package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m94 extends ec2 implements hx {
    public final /* synthetic */ sl4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m94(sl4 sl4Var) {
        super(1);
        this.b = sl4Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        ao2 ao2Var = (ao2) obj;
        vc0.j(ao2Var, "filterApplicator");
        return new uy3(ao2Var, this.b);
    }
}
