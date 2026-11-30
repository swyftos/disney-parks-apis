package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k20 implements pq2 {
    public final /* synthetic */ wk2 a;
    public final /* synthetic */ fk1 b;

    public k20(wk2 wk2Var, fk1 fk1Var) {
        this.a = wk2Var;
        this.b = fk1Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        gp0 gp0Var = (gp0) obj;
        vc0.j(gp0Var, "lens");
        return ((bd4) this.a.c.a(gp0Var)).q0(f7.a).f0().q0(new fh(this.a)).g(this.b).q0(new pq2() { // from class: com.snap.camerakit.internal.tr
            @Override // com.snap.camerakit.internal.pq2
            public final Object a(Object obj2) {
                Iterable iterable = (Iterable) obj2;
                vc0.j(iterable, "p0");
                return Long.valueOf(w85.a(iterable));
            }
        });
    }
}
