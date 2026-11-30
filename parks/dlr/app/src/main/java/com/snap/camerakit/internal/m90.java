package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m90 extends ec2 implements hc {
    public final /* synthetic */ ks2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m90(ks2 ks2Var) {
        super(0);
        this.b = ks2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ks2 ks2Var = this.b;
        gz gzVar = new gz(ks2Var.a, ks2Var);
        fu0.a.a("DefaultLensCore", "Created: " + gzVar, new Object[0]);
        return gzVar;
    }
}
