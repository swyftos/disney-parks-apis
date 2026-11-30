package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d80 {
    public final tm3 a;
    public y25 b;
    public vc5 c;
    public final /* synthetic */ pm1 d;

    public d80(pm1 pm1Var, tm3 tm3Var) {
        vc5 vc5Var;
        this.d = pm1Var;
        this.a = tm3Var;
        zw5 zw5Var = pm1Var.a;
        String str = pm1Var.b;
        synchronized (zw5Var) {
            vc5Var = (vc5) zw5Var.b.get(gt0.a(str, "policy"));
        }
        this.c = vc5Var;
        if (vc5Var == null) {
            throw new IllegalStateException(ej1.a(new StringBuilder("Could not find policy '"), pm1Var.b, "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files."));
        }
        this.b = vc5Var.b(tm3Var);
    }
}
