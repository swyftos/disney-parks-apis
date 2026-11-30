package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f52 extends ec2 implements hc {
    public final /* synthetic */ gb2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f52(gb2 gb2Var) {
        super(0);
        this.b = gb2Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        tu1 tu1Var = new tu1(this.b);
        fu0.a.a("DefaultLensCore", "Created: " + tu1Var, new Object[0]);
        return tu1Var;
    }
}
