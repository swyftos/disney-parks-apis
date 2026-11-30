package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m76 extends ec2 implements hc {
    public final /* synthetic */ gb2 b;
    public final /* synthetic */ od1 c;
    public final /* synthetic */ mo2 d;
    public final /* synthetic */ nu3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m76(gb2 gb2Var, od1 od1Var, mo2 mo2Var, nu3 nu3Var) {
        super(0);
        this.b = gb2Var;
        this.c = od1Var;
        this.d = mo2Var;
        this.e = nu3Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        af1 af1Var = new af1();
        af1Var.a = new yr1();
        af1 af1Var2 = new af1();
        af1Var2.a = new vz2(0, 0);
        sx5 sx5Var = new sx5(this.b, this.c, af1Var, af1Var2, this.d, this.e);
        fu0.a.a("DefaultLensCore", "Created: " + sx5Var, new Object[0]);
        return sx5Var;
    }
}
