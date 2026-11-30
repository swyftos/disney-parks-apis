package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ip5 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip5(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        lf5 lf5Var = new lf5(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + lf5Var, new Object[0]);
        return lf5Var;
    }
}
