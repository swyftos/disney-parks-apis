package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rf2 {
    public static e34 a(final d03 d03Var) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.kf2
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                rf2.b(d03Var, oj5Var);
            }
        });
    }

    public static void b(d03 d03Var, oj5 oj5Var) {
        vc0.j(d03Var, "this$0");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        d04.b(bs3Var, d03Var.b());
        bs3Var.a(u92.a);
    }
}
