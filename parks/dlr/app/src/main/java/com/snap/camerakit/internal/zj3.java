package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zj3 extends ec2 implements hc {
    public final /* synthetic */ st3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(st3 st3Var) {
        super(0);
        this.b = st3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        w83 w83Var = new w83(this.b.a);
        fu0.a.a("DefaultLensCore", "Created: " + w83Var, new Object[0]);
        return w83Var;
    }
}
