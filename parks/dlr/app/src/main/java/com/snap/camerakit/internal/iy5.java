package com.snap.camerakit.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iy5 implements ct {
    public final ec2 a;
    public final an b;
    public final a5 c;
    public final gs5 d;
    public final i5 e;
    public final r8 f;
    public final dk3 g;

    /* JADX WARN: Multi-variable type inference failed */
    public iy5(hi4 hi4Var, hc hcVar, a5 a5Var, gs5 gs5Var, i5 i5Var, r8 r8Var) {
        vc0.j(gs5Var, "responseTransformer");
        vc0.j(r8Var, "wallClock");
        this.a = (ec2) hi4Var;
        this.b = (an) hcVar;
        this.c = a5Var;
        this.d = gs5Var;
        this.e = i5Var;
        this.f = r8Var;
        this.g = wj3.k(new Callable() { // from class: com.snap.camerakit.internal.hy5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return iy5.b(this.a);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.snap.camerakit.internal.an, com.snap.camerakit.internal.hc] */
    public static final bx4 b(iy5 iy5Var) {
        vc0.j(iy5Var, "this$0");
        bx4 bx4Var = new bx4((m53) iy5Var.b.a(), v41.j.b(w14.c, g63.BLOCKING), 0);
        i5 i5Var = iy5Var.e;
        if (i5Var == null) {
            return bx4Var;
        }
        m53 m53Var = bx4Var.a;
        v41 v41Var = bx4Var.b;
        v41Var.getClass();
        nk0 nk0VarA = v41.a(v41Var);
        nk0VarA.c = i5Var;
        return new bx4(m53Var, new v41(nk0VarA));
    }

    @Override // com.snap.camerakit.internal.ct
    public final wj3 a(Iterable iterable) {
        vc0.j(iterable, "events");
        return this.g.f(new do5(this, iterable)).j(this.d.b(new pb6(3))).w(iterable).t(this.c.j);
    }

    public /* synthetic */ iy5(hi4 hi4Var, hc hcVar, a5 a5Var, gs5 gs5Var, i5 i5Var, int i) {
        this(hi4Var, hcVar, a5Var, gs5Var, (i & 16) != 0 ? null : i5Var, ec6.a);
    }
}
