package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z46 implements yd {
    public final z04 a;
    public final ik3 b;
    public final hx c;
    public final fv3 d;

    public z46(z04 z04Var, ik3 ik3Var, hx hxVar, fv3 fv3Var) {
        this.a = z04Var;
        this.b = ik3Var;
        this.c = hxVar;
        this.d = fv3Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        bd4 bd4Var = (bd4) obj;
        vc0.j(bd4Var, "resourceRequests");
        w73 w73VarL0 = bd4Var.e(ch4.a).f0().l0(new dv5(this));
        ik3 ik3Var = this.b;
        if (ik3Var == null) {
            return w73VarL0.i(oi4.d, oi4.e, oi4.c);
        }
        ei1 ei1Var = new ei1(ik3Var);
        w73VarL0.d(ei1Var);
        return ei1Var;
    }
}
