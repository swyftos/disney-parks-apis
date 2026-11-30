package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ym5 implements pq2 {
    public final /* synthetic */ qy2 a;
    public final /* synthetic */ hr b;

    public ym5(qy2 qy2Var, hr hrVar) {
        this.a = qy2Var;
        this.b = hrVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            return wj3.m(u92.a);
        }
        b03 b03VarB = this.a.a().b();
        hr hrVar = this.b;
        return b03VarB.b(new yy5(hrVar.a, hrVar.b), pf2.b, tp2.b);
    }
}
