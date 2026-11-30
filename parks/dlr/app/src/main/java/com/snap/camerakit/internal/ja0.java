package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ja0 extends ec2 implements hc {
    public final /* synthetic */ sv0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja0(sv0 sv0Var) {
        super(0);
        this.b = sv0Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        d00 d00Var = new d00(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + d00Var, new Object[0]);
        return d00Var;
    }
}
