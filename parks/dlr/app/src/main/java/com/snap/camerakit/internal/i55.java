package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class i55 extends rd3 {
    public final ab3 k;
    public final x42 l = x42.c();
    public final d24[] m;
    public final /* synthetic */ cp5 n;

    public i55(cp5 cp5Var, ab3 ab3Var, d24[] d24VarArr) {
        this.n = cp5Var;
        this.k = ab3Var;
        this.m = d24VarArr;
    }

    @Override // com.snap.camerakit.internal.rd3, com.snap.camerakit.internal.n63
    public final void d(lg2 lg2Var) {
        super.d(lg2Var);
        synchronized (this.n.b) {
            try {
                cp5 cp5Var = this.n;
                if (cp5Var.g != null) {
                    boolean zRemove = cp5Var.i.remove(this);
                    if (!this.n.g() && zRemove) {
                        cp5 cp5Var2 = this.n;
                        cp5Var2.d.b(cp5Var2.f);
                        if (this.n.j.b != null) {
                            cp5 cp5Var3 = this.n;
                            cp5Var3.d.b(cp5Var3.g);
                            this.n.g = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.n.d.a();
    }

    @Override // com.snap.camerakit.internal.rd3, com.snap.camerakit.internal.n63
    public final void h(hc0 hc0Var) {
        if (Boolean.TRUE.equals(this.k.a.g)) {
            hc0Var.a.add("wait_for_ready");
        }
        super.h(hc0Var);
    }

    @Override // com.snap.camerakit.internal.rd3
    public final void n() {
        for (d24 d24Var : this.m) {
            d24Var.getClass();
        }
    }
}
