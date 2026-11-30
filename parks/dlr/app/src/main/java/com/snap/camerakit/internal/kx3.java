package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kx3 implements pq2 {
    public final /* synthetic */ fe5 a;

    public kx3(fe5 fe5Var) {
        this.a = fe5Var;
    }

    public static final void b(fe5 fe5Var, y93 y93Var, mt3 mt3Var) {
        vc0.j(fe5Var, "this$0");
        vc0.j(y93Var, "$stub");
        vc0.j(mt3Var, "emitter");
        r90 r90Var = fu0.a;
        r90Var.a("GrpcLensRepository", vd5.a(new StringBuilder("Requesting lenses group with ID ["), fe5Var.a, ']'), new Object[0]);
        try {
            r8 r8Var = fe5Var.e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit);
            lm3 lm3VarW = ow3.w();
            String str = fe5Var.a;
            lm3VarW.c();
            ow3.t((ow3) lm3VarW.b, str);
            it4 it4Var = (it4) w14.c(y93Var.a, xk3.b(), y93Var.b, (ow3) lm3VarW.a());
            r90Var.a("GrpcLensRepository", "Got lenses group with ID [" + fe5Var.a + "] of size [" + it4Var.u().size() + "] in [" + (fe5Var.e.a(timeUnit) - jA) + "ms]", new Object[0]);
            b75<ue0> b75VarU = it4Var.u();
            vc0.i(b75VarU, "remoteLenses");
            ArrayList arrayList = new ArrayList();
            for (ue0 ue0Var : b75VarU) {
                vc0.i(ue0Var, "protoLens");
                gp0 gp0VarA = t54.a(ue0Var, fe5Var.a);
                if (gp0VarA != null) {
                    arrayList.add(gp0VarA);
                }
            }
            mt3Var.a(arrayList);
        } catch (rv3 e) {
            fu0.a.d("GrpcLensRepository", e, vd5.a(new StringBuilder("Failure while getting lenses group with ID ["), fe5Var.a, ']'), new Object[0]);
            mt3Var.a(y7.a);
            ((hq4) mt3Var).f(e);
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final mx3 a(final y93 y93Var) {
        vc0.j(y93Var, "stub");
        final fe5 fe5Var = this.a;
        return ae2.c(new u01() { // from class: com.snap.camerakit.internal.jx3
            @Override // com.snap.camerakit.internal.u01
            public final void a(mt3 mt3Var) {
                kx3.b(fe5Var, y93Var, mt3Var);
            }
        }, sv3.LATEST);
    }
}
