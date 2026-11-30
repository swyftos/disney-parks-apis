package com.snap.camerakit.internal;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i76 implements yd1 {
    public final pm0 a;
    public final pm0 b;
    public final le c;
    public final pm0 d;
    public final pm0 e;
    public final xu3 f;
    public final pm0 g;
    public final pm0 h;

    public i76(pm0 pm0Var, pm0 pm0Var2, le leVar, pm0 pm0Var3, pm0 pm0Var4, xu3 xu3Var, pm0 pm0Var5, pm0 pm0Var6) {
        this.a = pm0Var;
        this.b = pm0Var2;
        this.c = leVar;
        this.d = pm0Var3;
        this.e = pm0Var4;
        this.f = xu3Var;
        this.g = pm0Var5;
        this.h = pm0Var6;
    }

    @Override // com.snap.camerakit.internal.yd1
    public final Object get() {
        bd4 bd4VarC;
        b56 b56Var = (b56) this.a.a;
        j83 j83Var = (j83) this.b.a;
        Map map = (Map) this.c.get();
        long jLongValue = ((Long) this.d.a).longValue();
        long jLongValue2 = ((Long) this.e.a).longValue();
        yq5 yq5Var = (yq5) this.f.get();
        qa4 qa4Var = (qa4) this.g.a;
        boolean zBooleanValue = ((Boolean) this.h.a).booleanValue();
        vc0.j(b56Var, "lensRepository");
        vc0.j(j83Var, "lensCoreAssetsRepository");
        vc0.j(map, "resourceRequestTransformers");
        vc0.j(qa4Var, "requestCombinationStrategy");
        y22 y22Var = new a5(new l2("PrefetchComponent.PrefetchModule#resourceRequests"), yq5Var.a).g;
        ae2 ae2VarA = b56Var.a(eb5.a);
        ae2VarA.getClass();
        fk1 fk1VarB0 = new vj5(ae2VarA).f0().r0().B0();
        bd4 bd4VarA = j74.a(fk1VarB0, map, jLongValue2, y22Var, zBooleanValue, ag0.ICON);
        bd4 bd4VarA2 = j74.a(fk1VarB0, map, jLongValue2, y22Var, zBooleanValue, ag0.CONTENT);
        bd4 bd4VarA3 = j74.a(fk1VarB0, map, jLongValue2, y22Var, zBooleanValue, ag0.ASSET);
        r44 r44VarA0 = lt5.a.q0(nm3.a).a0(y7.a);
        int i = fh2.a[qa4Var.ordinal()];
        if (i == 1) {
            bd4VarC = k93.c(ss5.c(r44VarA0, bd4VarA, bd4VarA2, bd4VarA3));
        } else {
            if (i != 2) {
                throw new vh3();
            }
            bd4VarC = bd4.F(new qo2[]{r44VarA0, bd4VarA, bd4VarA2, bd4VarA3}, new xh0(sr2.a), ae2.a);
        }
        if (jLongValue > 0) {
            bd4VarC = bd4VarC.g(bd4VarC.J(jLongValue, TimeUnit.MILLISECONDS, y22Var)).q0(q13.a);
        }
        return bd4VarC.e(ob3.a);
    }
}
