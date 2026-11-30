package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v11 implements d03 {
    public final pm0 a;
    public final lh0 b;
    public final yd1 c;
    public final yd1 d;

    public v11(vs2 vs2Var, bd4 bd4Var, g42 g42Var) {
        pm0 pm0VarA = pm0.a(bd4Var);
        this.a = pm0VarA;
        lh0 lh0Var = new lh0(vs2Var);
        this.b = lh0Var;
        z02 z02Var = new z02(new qn3(lh0Var, pm0.a(g42Var)));
        this.c = z02Var;
        this.d = new z02(new tc3(pm0VarA, z02Var, new z02(new s23(new xr0(vs2Var)))));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return ((d03) this.d.get()).a();
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
