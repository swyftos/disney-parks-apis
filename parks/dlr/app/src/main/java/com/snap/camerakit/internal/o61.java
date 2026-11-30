package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o61 implements pq2 {
    public final /* synthetic */ gp0 a;
    public final /* synthetic */ ng1 b;

    public o61(gp0 gp0Var, ng1 ng1Var) {
        this.a = gp0Var;
        this.b = ng1Var;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.snap.camerakit.internal.ec2, com.snap.camerakit.internal.hc] */
    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ju juVar;
        hr5 hr5Var = (hr5) obj;
        vc0.j(hr5Var, "response");
        if (!(hr5Var instanceof jh5)) {
            fu0.a.f("DefaultLensContentInfoProvider", hr5Var + " is expected to be WithContentOpened.", new Object[0]);
            return lt5.a;
        }
        xm0 xm0VarA = hr5Var.a();
        d75 d75Var = xm0VarA instanceof d75 ? (d75) xm0VarA : null;
        if (d75Var == null || (juVar = d75Var.c) == null) {
            juVar = this.a.c;
        }
        jh5 jh5Var = (jh5) hr5Var;
        jh5Var.d.a();
        return r02.a(jh5Var.a).q0(new vw0(this.b, hr5Var, juVar));
    }
}
