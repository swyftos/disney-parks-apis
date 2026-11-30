package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wh2 extends ec2 implements hc {
    public final /* synthetic */ ks2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh2(ks2 ks2Var) {
        super(0);
        this.b = ks2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ks2 ks2Var = this.b;
        b82 b82Var = new b82(ks2Var.a, ks2Var);
        fu0.a.a("DefaultLensCore", "Created: " + b82Var, new Object[0]);
        return b82Var;
    }
}
