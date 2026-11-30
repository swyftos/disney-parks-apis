package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bo3 extends ec2 implements hc {
    public final /* synthetic */ gy3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo3(gy3 gy3Var) {
        super(0);
        this.b = gy3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        dd3 dd3Var = new dd3(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + dd3Var, new Object[0]);
        return dd3Var;
    }
}
