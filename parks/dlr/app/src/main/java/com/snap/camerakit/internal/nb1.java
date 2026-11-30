package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nb1 implements d03 {
    public final pm0 a;
    public final qr0 b;
    public final yd1 c;
    public final pm0 d;
    public final yd1 e;

    public nb1(ni0 ni0Var, bd4 bd4Var, p05 p05Var, bd4 bd4Var2) {
        pm0 pm0VarA = pm0.a(bd4Var2);
        this.a = pm0VarA;
        qr0 qr0Var = new qr0(ni0Var);
        this.b = qr0Var;
        z02 z02Var = new z02(new t21(pm0VarA, qr0Var, pm0.a(p05Var)));
        this.c = z02Var;
        pm0 pm0VarA2 = pm0.a(bd4Var);
        this.d = pm0VarA2;
        this.e = new z02(new ys0(pm0VarA2, new z02(new vc1(new o11(ni0Var))), z02Var));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return ((d03) this.e.get()).a();
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
