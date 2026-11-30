package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a20 implements pq2 {
    public final /* synthetic */ l61 a;
    public final /* synthetic */ qy2 b;
    public final /* synthetic */ in3 c;

    public a20(l61 l61Var, qy2 qy2Var, in3 in3Var) {
        this.a = l61Var;
        this.b = qy2Var;
        this.c = in3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        k50 k50Var = (k50) obj;
        vc0.j(k50Var, "turnedOn");
        long jA = this.a.i.a(TimeUnit.MILLISECONDS);
        tb0 tb0Var = k50Var.a;
        s44 s44Var = new s44(yl.a(this.a.b, tb0Var));
        fk1 fk1VarB0 = this.b.h().c().P(wu.class).e(new ea6(tb0Var)).p(Object.class).w(this.c).r0().B0();
        bd4 bd4Var = this.a.g;
        vc0.j(bd4Var, "<this>");
        d83 d83VarQ0 = bd4Var.v0(i52.a).q0(new n65(this.a));
        ar4 ar4VarM = wj3.m(new y56(Boolean.TRUE, Long.valueOf(jA)));
        d83VarQ0.getClass();
        fk1 fk1VarB1 = bd4.E(ar4VarM.B(), d83VarQ0).g(fk1VarB0).q0(new ng5(this.a)).r0().B0();
        l61 l61Var = this.a;
        rq0 rq0Var = new rq0(l61Var.c.h(l61Var.g, z6.a).f0().r0().B0().q0(new yg(this.a)).g(fk1VarB0).q0(new pq2() { // from class: com.snap.camerakit.internal.nr
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj2) {
                Iterable iterable = (Iterable) obj2;
                vc0.j(iterable, "p0");
                return Long.valueOf(w85.a(iterable));
            }
        }));
        a51 a51Var = new a51();
        b03 b03VarA = this.b.q().a();
        l61 l61Var2 = this.a;
        ru0 ru0VarM = new co2(b03VarA.a(l61Var2.l, l61Var2.m).q(new hq5(a51Var, this.a)).e0(fk1VarB0)).m(new n06(a51Var, this.a));
        bd4 bd4VarA = ru0VarM instanceof q25 ? ((q25) ru0VarM).a() : new w45(ru0VarM);
        g0 g0VarE = this.a.d.e(new rm4(tb0Var));
        bd4 bd4VarB = s44Var.B();
        hs0 hs0Var = new hs0(new mw4(tb0Var));
        int i = ae2.a;
        qo2[] qo2VarArr = {fk1VarB1, rq0Var, bd4VarA, g0VarE, bd4VarB};
        s81.a(i, "bufferSize");
        return new rq0(new w01(qo2VarArr, hs0Var, i));
    }
}
