package com.snap.camerakit.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fe5 implements b56 {
    public final String a;
    public final m53 b;
    public final a5 c;
    public final gs5 d;
    public final r8 e;
    public final dk3 f;
    public final bu3 g;

    public fe5(String str, m53 m53Var, a5 a5Var, gs5 gs5Var, r8 r8Var, long j, TimeUnit timeUnit) {
        vc0.j(str, "groupId");
        vc0.j(gs5Var, "responseTransformer");
        vc0.j(r8Var, "clock");
        vc0.j(timeUnit, "cacheTimeoutTimeUnit");
        this.a = str;
        this.b = m53Var;
        this.c = a5Var;
        this.d = gs5Var;
        this.e = r8Var;
        dk3 dk3VarK = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.ee5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return fe5.b(this.a);
            }
        });
        this.f = dk3VarK;
        ae2 ae2VarN = dk3VarK.A(new kx3(this)).n(gs5Var.a());
        vc0.i(ae2VarN, "blockingStub\n        .fl…le(RetryPolicy.Infinite))");
        this.g = ae2VarN.j(new h45("allLenses:".concat(str)), oi4.c).H(y7.a).s(a5Var.j).v().I(j, timeUnit, a5Var.g);
    }

    public static final y93 b(fe5 fe5Var) {
        vc0.j(fe5Var, "this$0");
        return new y93(fe5Var.b, v41.j.b(w14.c, g63.BLOCKING), 0);
    }

    @Override // com.snap.camerakit.internal.b56
    public final ae2 a(fv5 fv5Var) {
        vc0.j(fv5Var, "queryCriteria");
        if (fv5Var instanceof eb5) {
            return this.g;
        }
        if (!(fv5Var instanceof dl5)) {
            throw new vh3();
        }
        tb0 tb0Var = ((dl5) fv5Var).a;
        bu3 bu3Var = this.g;
        hu4 hu4Var = new hu4(this, tb0Var);
        int i = ae2.a;
        return bu3Var.o(hu4Var, i, i);
    }

    public /* synthetic */ fe5(String str, m53 m53Var, a5 a5Var, gs5 gs5Var) {
        this(str, m53Var, a5Var, gs5Var, ec6.a, 10L, TimeUnit.SECONDS);
    }
}
