package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dd0 extends ec2 implements hx {
    public final /* synthetic */ hx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd0(hx hxVar) {
        super(1);
        this.b = hxVar;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        gb2 gb2Var = (gb2) obj;
        vc0.j(gb2Var, "lensCore");
        return this.b.a(gb2Var);
    }
}
