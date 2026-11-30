package com.snap.camerakit.internal;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class on1 extends ax {
    public final r20 a;
    public final rt4 b;
    public final Executor c;
    public final rp3 d;
    public final x42 e;
    public v41 f;
    public nd0 g;

    public on1(r20 r20Var, rt4 rt4Var, Executor executor, rp3 rp3Var, v41 v41Var) {
        this.a = r20Var;
        this.b = rt4Var;
        this.d = rp3Var;
        Executor executor2 = v41Var.b;
        executor = executor2 != null ? executor2 : executor;
        this.c = executor;
        nk0 nk0VarA = v41.a(v41Var);
        nk0VarA.b = executor;
        this.f = new v41(nk0VarA);
        this.e = x42.c();
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        rp3 rp3Var = this.d;
        v41 v41Var = this.f;
        eo eoVar = wn1.j0;
        zr zrVarA = this.a.a();
        lg2 lg2Var = zrVarA.a;
        if (!lg2Var.f()) {
            this.c.execute(new id1(this, p30Var, hi2.b(lg2Var)));
            this.g = wn1.k0;
            return;
        }
        dk4 dk4Var = (dk4) zrVarA.b;
        rp3 rp3Var2 = this.d;
        dx3 dx3Var = (dx3) dk4Var.b.get(rp3Var2.b);
        if (dx3Var == null) {
            dx3Var = (dx3) dk4Var.c.get(rp3Var2.c);
        }
        if (dx3Var == null) {
            dx3Var = dk4Var.a;
        }
        if (dx3Var != null) {
            this.f = this.f.b(dx3.g, dx3Var);
        }
        nd0 nd0VarE = this.b.e(this.d, this.f);
        this.g = nd0VarE;
        nd0VarE.c(p30Var, jg1Var);
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void e(String str, Throwable th) {
        nd0 nd0Var = this.g;
        if (nd0Var != null) {
            nd0Var.e(str, th);
        }
    }

    @Override // com.snap.camerakit.internal.ax
    public final nd0 f() {
        return this.g;
    }
}
