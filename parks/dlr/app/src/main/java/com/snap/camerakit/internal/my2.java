package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensUriDataHandler;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class my2 implements pq2 {
    public final /* synthetic */ wb0 a;
    public final /* synthetic */ at3 b;

    public my2(at3 at3Var, wb0 wb0Var) {
        this.a = wb0Var;
        this.b = at3Var;
    }

    public static final void b(final wb0 wb0Var, at3 at3Var, LensesComponent.Lens lens, final mt3 mt3Var) {
        vc0.j(wb0Var, "$request");
        vc0.j(at3Var, "this$0");
        vc0.j(lens, "$lens");
        vc0.j(mt3Var, "emitter");
        ((hq4) mt3Var).b(ki1.b(at3Var.b.process(q43.c(wb0Var), lens, new Consumer() { // from class: com.snap.camerakit.internal.fy2
            public final void accept(Object obj) {
                my2.c(mt3Var, wb0Var, (LensUriDataHandler.Response) obj);
            }
        })));
    }

    public static final void c(mt3 mt3Var, wb0 wb0Var, LensUriDataHandler.Response response) {
        vc0.j(mt3Var, "$emitter");
        vc0.j(wb0Var, "$request");
        vc0.i(response, "result");
        mt3Var.a(q43.a(response, wb0Var));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final pa a(gp0 gp0Var) {
        vc0.j(gp0Var, "internalLens");
        final s43 s43VarD = t54.d(gp0Var);
        final wb0 wb0Var = this.a;
        final at3 at3Var = this.b;
        return ae2.c(new u01() { // from class: com.snap.camerakit.internal.ey2
            @Override // com.snap.camerakit.internal.u01
            public final void a(mt3 mt3Var) {
                my2.b(wb0Var, at3Var, s43VarD, mt3Var);
            }
        }, sv3.LATEST);
    }
}
