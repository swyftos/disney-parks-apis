package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fx implements d03 {
    public final pm0 a;
    public final fc b;
    public final yd1 c;
    public final yd1 d;

    public fx(md5 md5Var, fk1 fk1Var, bd4 bd4Var) {
        pm0 pm0VarA = pm0.a(fk1Var);
        this.a = pm0VarA;
        fc fcVar = new fc(md5Var);
        this.b = fcVar;
        z02 z02Var = new z02(new go(fcVar, pm0.a(bd4Var)));
        this.c = z02Var;
        this.d = new z02(new a4(pm0VarA, z02Var, new z02(new zd(new qm(md5Var)))));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        si0 si0Var = (si0) this.d.get();
        si0Var.getClass();
        return rf2.a(si0Var);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
