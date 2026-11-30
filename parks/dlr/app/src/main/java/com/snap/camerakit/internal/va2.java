package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class va2 implements pq2 {
    public final /* synthetic */ wk2 a;

    public va2(wk2 wk2Var) {
        this.a = wk2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        bd4 bd4VarV0;
        v10 v10Var = (v10) obj;
        vc0.j(v10Var, "activationAction");
        this.a.getClass();
        long jA = ec6.a.a(TimeUnit.MILLISECONDS);
        tb0 tb0Var = v10Var.a;
        s44 s44Var = new s44(yl.a(this.a.b, tb0Var));
        wk2 wk2Var = this.a;
        fk1 fk1VarB0 = new rq0(wk2Var.a.v0(new t06(wk2Var, tb0Var, jA))).r0().B0();
        fk1 fk1VarB1 = this.a.a.v0(new sq1(tb0Var)).r0().B0();
        fk1 fk1VarB2 = new rq0(s44Var.z(new k20(this.a, fk1VarB0))).r0().B0();
        fk1 fk1VarB3 = new rq0(s44Var.z(new ja6(this.a))).r0().B0();
        wk2 wk2Var2 = this.a;
        cs1 cs1Var = wk2Var2.g;
        if (cs1Var != null) {
            xh0 xh0Var = new xh0(new xm4(cs1Var, tb0Var, wk2Var2));
            int i = ae2.a;
            s81.a(i, "bufferSize");
            bd4VarV0 = new w01(new qo2[]{fk1VarB0, fk1VarB1, fk1VarB2, fk1VarB3}, xh0Var, i).v0(ep2.a);
        } else {
            bd4VarV0 = lt5.a;
        }
        return bd4.x(bd4.C(fk1VarB0, fk1VarB2, s44Var.B(), wu1.a).O(new u02(this.a, tb0Var)).v0(ep2.a), bd4VarV0);
    }
}
