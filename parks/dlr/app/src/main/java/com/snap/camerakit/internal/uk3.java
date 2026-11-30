package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uk3 implements d03 {
    public final pm0 a;
    public final pp2 b;
    public final xz2 c;
    public final yd1 d;
    public final yd1 e;
    public final yd1 f;

    public uk3(gt2 gt2Var, bd4 bd4Var) {
        pm0 pm0VarA = pm0.a(bd4Var);
        this.a = pm0VarA;
        pp2 pp2Var = new pp2(gt2Var);
        this.b = pp2Var;
        xz2 xz2Var = new xz2(gt2Var);
        this.c = xz2Var;
        z02 z02Var = new z02(new hy3(new v93(gt2Var)));
        this.d = z02Var;
        z02 z02Var2 = new z02(new co3(pp2Var, xz2Var, z02Var));
        this.e = z02Var2;
        this.f = new z02(new ed3(pm0VarA, z02Var2, z02Var, new z02(new d33(new lf2(gt2Var)))));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        pp5 pp5Var = (pp5) this.f.get();
        pp5Var.getClass();
        return rf2.a(pp5Var);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
