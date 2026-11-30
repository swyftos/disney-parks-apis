package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pr1 implements mo2 {
    public final /* synthetic */ qb4 a;

    public pr1(qb4 qb4Var) {
        this.a = qb4Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        mm2 mm2Var = (mm2) obj;
        vc0.j(mm2Var, "request");
        x53 x53Var = (x53) this.a.h.getValue();
        x53Var.getClass();
        er3 er3Var = z14.a;
        if (x53Var.h) {
            return;
        }
        if (x53Var.k != 0) {
            throw new IllegalStateException("offer() should not be called in fusion mode!");
        }
        if (x53Var.g.offer(mm2Var)) {
            x53Var.K();
        }
    }
}
