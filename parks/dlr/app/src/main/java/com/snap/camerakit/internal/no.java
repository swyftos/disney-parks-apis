package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class no extends pj4 {
    public final hi1 b;
    public final ik3 c;

    public no(hi1 hi1Var, ik3 ik3Var) {
        vc0.j(hi1Var, "view");
        vc0.j(ik3Var, "observer");
        this.b = hi1Var;
        this.c = ik3Var;
    }

    @Override // com.snap.camerakit.internal.pj4
    public final void a() {
        hi1 hi1Var = this.b;
        hi1Var.e = null;
        hi1Var.accept(rn5.a);
    }

    public final void b(td5 td5Var) {
        try {
            if (this.a.get()) {
                return;
            }
            this.c.a(td5Var);
        } catch (Exception e) {
            if (this.a.get()) {
                return;
            }
            this.c.a((Throwable) e);
            c();
        }
    }
}
