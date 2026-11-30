package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oq0 extends ec2 implements hx {
    public final /* synthetic */ d83 b;
    public final /* synthetic */ la1 c;
    public final /* synthetic */ bd4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq0(d83 d83Var, la1 la1Var, bd4 bd4Var) {
        super(1);
        this.b = d83Var;
        this.c = la1Var;
        this.d = bd4Var;
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        sp5 vf5Var;
        fl0 fl0Var = (fl0) obj;
        vc0.j(fl0Var, "action");
        List listB = fl0Var.b();
        ArrayList arrayList = new ArrayList(t26.e(listB, 10));
        int i = 0;
        for (Object obj2 : listB) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new nf1(new tb0(String.valueOf(i)), (gr) obj2, i));
            i = i2;
        }
        d83 d83VarQ0 = this.b.q0(bg0.a);
        if (fl0Var instanceof j96) {
            vf5Var = new ce3(d83VarQ0);
        } else if (fl0Var instanceof rq) {
            vf5Var = new y55(d83VarQ0);
        } else if (fl0Var instanceof b6) {
            vf5Var = new yo3(d83VarQ0);
        } else if (fl0Var instanceof cg) {
            vf5Var = new v94(d83VarQ0);
        } else if (fl0Var instanceof a10) {
            vf5Var = new ez3(d83VarQ0);
        } else {
            if (!(fl0Var instanceof hb0)) {
                throw new vh3();
            }
            vf5Var = new vf5(d83VarQ0);
        }
        return bd4.E(bd4.j0(new sj2(fl0Var.a(), (ArrayList) null, false, 14)), bd4.u(new ft(d60.b), this.d, this.c.a.b(vf5Var).q0(new uv(fl0Var, arrayList)))).f0();
    }
}
