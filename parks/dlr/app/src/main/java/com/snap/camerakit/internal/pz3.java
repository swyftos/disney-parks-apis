package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pz3 extends ec2 implements hc {
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ ga4 c;
    public final /* synthetic */ hi4 d;
    public final /* synthetic */ nu3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz3(gb2 gb2Var, ga4 ga4Var, hi4 hi4Var, nu3 nu3Var) {
        super(0);
        this.b = gb2Var;
        this.c = ga4Var;
        this.d = hi4Var;
        this.e = nu3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        ip3 ip3Var = new ip3(this.b, this.c, this.d, this.e);
        fu0.a.a("DefaultLensCore", "Created: " + ip3Var, new Object[0]);
        return ip3Var;
    }
}
