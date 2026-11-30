package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d51 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d51(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        sv0 sv0Var = this.b;
        gb2 gb2Var = sv0Var.a;
        q00 q00Var = new q00(gb2Var, sv0Var);
        fu0.a.a("DefaultLensCore", "Created: " + q00Var, new Object[0]);
        return new jv0(q00Var, gb2Var, sv0Var);
    }
}
