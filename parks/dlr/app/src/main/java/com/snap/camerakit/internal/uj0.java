package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uj0 extends ec2 implements hc {
    public final /* synthetic */ gy3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj0(gy3 gy3Var) {
        super(0);
        this.b = gy3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        u90 u90Var = new u90(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + u90Var, new Object[0]);
        return u90Var;
    }
}
