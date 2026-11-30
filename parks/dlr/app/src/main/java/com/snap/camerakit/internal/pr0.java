package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pr0 extends ec2 implements hx {
    public final /* synthetic */ qy2 b;
    public final /* synthetic */ y52 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr0(qy2 qy2Var, y52 y52Var) {
        super(1);
        this.b = qy2Var;
        this.c = y52Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        r36 r36Var = (r36) obj;
        vc0.j(r36Var, "filterInfo");
        return this.b.n().a().e(ch0.a).v0(new xw(r36Var)).q0(new h70(this.c, r36Var));
    }
}
