package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sf2 implements d03 {
    public final yd1 a;
    public final yd1 b;
    public final pm0 c;
    public final yd1 d;
    public final qv1 e;
    public final yd1 f;

    public sf2(ro3 ro3Var, d83 d83Var, qb4 qb4Var, Boolean bool, LensesComponent.MediaPicker.Configuration configuration) {
        z02 z02Var = new z02(new qv4(pm0.a(qb4Var)));
        this.a = z02Var;
        z02 z02Var2 = new z02(new ul4(new z52(ro3Var)));
        this.b = z02Var2;
        pm0 pm0VarA = pm0.a(d83Var);
        this.c = pm0VarA;
        this.d = new z02(new o94(z02Var2, new z02(new r55(pm0VarA, pm0.a(configuration), z02Var2)), z02Var));
        qv1 qv1Var = new qv1(ro3Var);
        this.e = qv1Var;
        this.f = new z02(new wy3(z02Var, qv1Var, pm0.a(bool)));
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        ma5 ma5Var = (ma5) this.d.get();
        ma5Var.getClass();
        e34 e34VarA = rf2.a(ma5Var);
        l45 l45Var = (l45) this.f.get();
        int i = xz3.c;
        return bd4.x(e34VarA, al3.b(new if2(l45Var)));
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        return a().i(oi4.d, oi4.e, oi4.c);
    }
}
