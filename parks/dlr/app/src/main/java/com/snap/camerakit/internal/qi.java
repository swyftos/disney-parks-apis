package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qi implements v35 {
    public final fk1 a;

    public qi(final gb2 gb2Var) {
        vc0.j(gb2Var, "lensCore");
        this.a = bd4.r(new u0() { // from class: com.snap.camerakit.internal.oi
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                qi.c(gb2Var, oj5Var);
            }
        }).r0().B0();
    }

    public static final void b(gb2 gb2Var) {
        vc0.j(gb2Var, "$lensCore");
        fu0.a.a("EventListenerProfiler", "reset MetricsListener", new Object[0]);
        gb2Var.d.a(gb2Var.b(a26.b));
    }

    public static final void c(final gb2 gb2Var, oj5 oj5Var) {
        vc0.j(gb2Var, "$lensCore");
        vc0.j(oj5Var, "emitter");
        bs3 bs3Var = (bs3) oj5Var;
        if (d04.a((gc0) bs3Var.get())) {
            return;
        }
        d04.b(bs3Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.pi
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                qi.b(gb2Var);
            }
        }));
        gb2Var.d.a(gb2Var.b(new m8(oj5Var)));
    }

    @Override // com.snap.camerakit.internal.v35
    public final bd4 a() {
        return this.a;
    }
}
