package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk4 implements pq2 {
    public final /* synthetic */ fe5 a;
    public final /* synthetic */ tb0 b;

    public kk4(fe5 fe5Var, tb0 tb0Var) {
        this.a = fe5Var;
        this.b = tb0Var;
    }

    public static final void b(tb0 tb0Var, fe5 fe5Var, y93 y93Var, mt3 mt3Var) {
        vc0.j(tb0Var, "$id");
        vc0.j(fe5Var, "this$0");
        vc0.j(y93Var, "$stub");
        vc0.j(mt3Var, "emitter");
        r90 r90Var = fu0.a;
        StringBuilder sb = new StringBuilder("Requesting lens with ID [");
        sb.append(tb0Var.a);
        sb.append("] from group with ID [");
        r90Var.a("GrpcLensRepository", vd5.a(sb, fe5Var.a, ']'), new Object[0]);
        try {
            r8 r8Var = fe5Var.e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long jA = r8Var.a(timeUnit);
            ex1 ex1VarW = j72.w();
            String str = fe5Var.a;
            ex1VarW.c();
            j72.t((j72) ex1VarW.b, str);
            String str2 = tb0Var.a;
            ex1VarW.c();
            j72.s((j72) ex1VarW.b, str2);
            ue0 ue0VarU = ((o13) w14.c(y93Var.a, xk3.a(), y93Var.b, (j72) ex1VarW.a())).u();
            r90Var.a("GrpcLensRepository", "Got lens with ID [" + tb0Var.a + "] from group with ID [" + fe5Var.a + "] in [" + (fe5Var.e.a(timeUnit) - jA) + "ms]", new Object[0]);
            gp0 gp0VarA = ue0VarU != null ? t54.a(ue0VarU, fe5Var.a) : null;
            if (gp0VarA == null) {
                mt3Var.a(y7.a);
                return;
            }
            List listSingletonList = Collections.singletonList(gp0VarA);
            vc0.i(listSingletonList, "singletonList(element)");
            mt3Var.a(listSingletonList);
        } catch (rv3 e) {
            r90 r90Var2 = fu0.a;
            StringBuilder sb2 = new StringBuilder("Failure while getting lens with ID [");
            sb2.append(tb0Var.a);
            sb2.append("] from group with ID [");
            r90Var2.d("GrpcLensRepository", e, vd5.a(sb2, fe5Var.a, ']'), new Object[0]);
            mt3Var.a(y7.a);
            ((hq4) mt3Var).f(e);
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final mx3 a(final y93 y93Var) {
        vc0.j(y93Var, "stub");
        final tb0 tb0Var = this.b;
        final fe5 fe5Var = this.a;
        ae2 ae2VarN = ae2.c(new u01() { // from class: com.snap.camerakit.internal.jk4
            @Override // com.snap.camerakit.internal.u01
            public final void a(mt3 mt3Var) {
                kk4.b(tb0Var, fe5Var, y93Var, mt3Var);
            }
        }, sv3.LATEST).n(this.a.d.a());
        vc0.i(ae2VarN, "create<List<Lens>>(\n    …le(RetryPolicy.Infinite))");
        String str = this.a.a;
        gu1 gu1VarJ = ae2VarN.j(new f84("lensBy:" + this.a.a), oi4.c);
        String str2 = this.a.a;
        return gu1VarJ.H(y7.a).s(this.a.c.j);
    }
}
