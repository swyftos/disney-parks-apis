package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s52 implements pq2 {
    public final /* synthetic */ op2 a;
    public final /* synthetic */ qy2 b;

    public s52(op2 op2Var, qy2 qy2Var) {
        this.a = op2Var;
        this.b = qy2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        cn cnVar = (cn) obj;
        vc0.j(cnVar, "request");
        if (cnVar instanceof x2) {
            return ((lv) this.a.a).a(((x2) cnVar).a).u(new hv1(this.b, cnVar));
        }
        if (!(cnVar instanceof wc)) {
            throw new vh3();
        }
        op2 op2Var = this.a;
        wc wcVar = (wc) cnVar;
        return ((lv) op2Var.a).d(wcVar.a, wcVar.b, op2Var.f.a(TimeUnit.MILLISECONDS));
    }
}
