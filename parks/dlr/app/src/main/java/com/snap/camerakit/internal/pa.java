package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pa extends ae2 {
    public final u01 b;
    public final sv3 c;

    public pa(u01 u01Var, sv3 sv3Var) {
        this.b = u01Var;
        this.c = sv3Var;
    }

    @Override // com.snap.camerakit.internal.ae2
    public final void B(ku3 ku3Var) {
        hq4 d46Var;
        int i = ig4.a[this.c.ordinal()];
        if (i == 1) {
            d46Var = new d46(ku3Var);
        } else if (i == 2) {
            d46Var = new ik5(ku3Var);
        } else if (i != 3) {
            d46Var = i != 4 ? new h05(ku3Var, ae2.a) : new eu5(ku3Var);
        } else {
            d46Var = new ha5(ku3Var);
        }
        ku3Var.d(d46Var);
        try {
            this.b.a(d46Var);
        } catch (Throwable th) {
            lc4.a(th);
            d46Var.d(th);
        }
    }
}
