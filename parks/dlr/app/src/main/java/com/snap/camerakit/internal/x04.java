package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x04 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ x20 b;

    public x04(x20 x20Var, lg2 lg2Var) {
        this.b = x20Var;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bt3 bt3Var = this.b.x.a;
        bt3 bt3Var2 = bt3.SHUTDOWN;
        if (bt3Var == bt3Var2) {
            return;
        }
        x20 x20Var = this.b;
        x20Var.y = this.a;
        hh5 hh5Var = x20Var.w;
        x20 x20Var2 = this.b;
        hh5 hh5Var2 = x20Var2.v;
        x20Var2.w = null;
        x20 x20Var3 = this.b;
        x20Var3.v = null;
        x20Var3.l.c();
        x20Var3.g(e44.a(bt3Var2));
        x20 x20Var4 = this.b;
        fr5 fr5Var = x20Var4.m;
        fr5Var.b = 0;
        fr5Var.c = 0;
        if (x20Var4.t.isEmpty()) {
            x20 x20Var5 = this.b;
            hj4 hj4Var = x20Var5.l;
            hj4Var.b.add((Runnable) gt0.a(new bb4(x20Var5), "runnable is null"));
            hj4Var.a();
        }
        x20 x20Var6 = this.b;
        x20Var6.l.c();
        d74 d74Var = x20Var6.q;
        if (d74Var != null) {
            d74Var.a();
            x20Var6.q = null;
            x20Var6.o = null;
        }
        d74 d74Var2 = this.b.r;
        if (d74Var2 != null) {
            d74Var2.a();
            this.b.s.d(this.a);
            x20 x20Var7 = this.b;
            x20Var7.r = null;
            x20Var7.s = null;
        }
        if (hh5Var != null) {
            hh5Var.e().d(this.a);
        }
        if (hh5Var2 != null) {
            hh5Var2.e().d(this.a);
        }
    }
}
