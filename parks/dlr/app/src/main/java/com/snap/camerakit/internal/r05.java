package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r05 extends wj3 {
    public final hw a;

    public r05(hw hwVar) {
        this.a = hwVar;
    }

    @Override // com.snap.camerakit.internal.wj3
    public final void v(p1 p1Var) {
        rq4 rq4Var = new rq4(p1Var);
        p1Var.c(rq4Var);
        try {
            this.a.a(rq4Var);
        } catch (Throwable th) {
            lc4.a(th);
            if (rq4Var.b(th)) {
                return;
            }
            ud0.g(th);
        }
    }
}
