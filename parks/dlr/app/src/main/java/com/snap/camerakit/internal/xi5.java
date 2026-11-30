package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xi5 extends ec2 implements hc {
    public final /* synthetic */ u26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi5(u26 u26Var) {
        super(0);
        this.b = u26Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        if (((nj1) ((wg0) this.b).j.get()).b) {
            return LensesComponent.Processor.Noop.INSTANCE;
        }
        nj1 nj1Var = (nj1) ((wg0) this.b).j.get();
        bd4 bd4Var = (bd4) ((wg0) this.b).o0.get();
        ei1 ei1Var = new ei1((gy) ((wg0) this.b).M.get());
        bd4Var.d(ei1Var);
        bd4 bd4Var2 = (bd4) ((wg0) this.b).r0.get();
        o62 o62Var = oi4.d;
        mv3 mv3Var = oi4.e;
        jw1 jw1Var = oi4.c;
        gc0 gc0VarI = bd4Var2.i(o62Var, mv3Var, jw1Var);
        gc0 gc0VarI2 = ((op3) ((wg0) this.b).D.get()).e().i(o62Var, mv3Var, jw1Var);
        wg0 wg0Var = (wg0) this.b;
        wg0Var.getClass();
        int i = xz3.c;
        qr3.a(25, "expectedSize");
        qp3 qp3VarB = new qp3(25).b((l45) wg0Var.u1.get()).b((l45) wg0Var.v1.get()).b((l45) wg0Var.w1.get()).b((l45) wg0Var.y1.get()).b((l45) wg0Var.z1.get()).b((l45) wg0Var.A1.get()).b((l45) wg0Var.B1.get()).b((l45) wg0Var.C1.get()).b((l45) wg0Var.D1.get()).b((l45) wg0Var.E1.get()).b((l45) wg0Var.G1.get()).b((l45) wg0Var.H1.get()).b((l45) wg0Var.I1.get()).b((l45) wg0Var.J1.get()).b((l45) wg0Var.K1.get()).b((l45) wg0Var.L1.get()).b((l45) wg0Var.M1.get()).b((l45) wg0Var.O1.get()).b((l45) wg0Var.P1.get()).b((l45) wg0Var.R1.get()).b((l45) wg0Var.S1.get());
        Iterable iterable = (Iterable) wg0Var.T1.get();
        iterable.getClass();
        if (qp3VarB.d != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                qp3VarB.b(it.next());
            }
        } else {
            qp3VarB.c(iterable);
        }
        qp3 qp3VarB2 = qp3VarB.b((l45) wg0Var.W1.get()).b((l45) wg0Var.X1.get());
        Iterable iterable2 = (Iterable) wg0Var.a2.get();
        iterable2.getClass();
        if (qp3VarB2.d != null) {
            Iterator it2 = iterable2.iterator();
            while (it2.hasNext()) {
                qp3VarB2.b(it2.next());
            }
        } else {
            qp3VarB2.c(iterable2);
        }
        gc0 gc0VarI3 = al3.b(qp3VarB2.f()).i(o62Var, mv3Var, jw1Var);
        wg0 wg0Var2 = (wg0) this.b;
        nj1 nj1VarA = ki1.a(nj1Var, ei1Var, gc0VarI, gc0VarI2, gc0VarI3, g9.a(xz3.g(5, (l45) wg0Var2.d2.get(), (l45) wg0Var2.e2.get(), (l45) wg0Var2.g2.get(), (l45) wg0Var2.h2.get(), (l45) wg0Var2.j2.get()), (bd4) ((wg0) this.b).R.get(), new a5(new l2("DelayUntilStreamingComponents"), ((wg0) this.b).w().a)).i(o62Var, mv3Var, jw1Var));
        bd4 bd4Var3 = (bd4) ((wg0) this.b).r0.get();
        bd4 bd4Var4 = (bd4) ((wg0) this.b).a1.get();
        bd4 bd4Var5 = (bd4) ((wg0) this.b).b1.get();
        bd4 bd4Var6 = (bd4) ((wg0) this.b).e1.get();
        bd4 bd4Var7 = (bd4) ((wg0) this.b).k1.get();
        bd4 bd4Var8 = (bd4) ((wg0) this.b).o1.get();
        hx hxVar = (hx) ((wg0) this.b).t.get();
        b56 b56Var = (b56) ((wg0) this.b).z.get();
        bd4 bd4Var9 = (bd4) ((wg0) this.b).o0.get();
        op3 op3Var = (op3) ((wg0) this.b).D.get();
        fr3 fr3Var = (fr3) ((wg0) this.b).p1.get();
        u26 u26Var = this.b;
        return new ao0(bd4Var3, bd4Var4, bd4Var5, bd4Var6, bd4Var7, bd4Var8, hxVar, b56Var, bd4Var9, op3Var, fr3Var, nj1VarA, new xy4(u26Var), new x85(u26Var));
    }
}
