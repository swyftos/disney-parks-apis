package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x7 implements pq2 {
    public final /* synthetic */ m71 a;

    public x7(m71 m71Var) {
        this.a = m71Var;
    }

    public static final void b(m71 m71Var, oj5 oj5Var) {
        vc0.j(m71Var, "this$0");
        vc0.j(oj5Var, "emitter");
        d04.b((bs3) oj5Var, ki1.b(m71Var.a.a(m71Var)));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final bd4 a(a13 a13Var) {
        vc0.j(a13Var, "request");
        if (!(a13Var instanceof pg2)) {
            return lt5.a;
        }
        final m71 m71Var = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.w7
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                x7.b(m71Var, oj5Var);
            }
        });
    }
}
