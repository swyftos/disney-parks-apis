package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h16 implements Runnable {
    public final /* synthetic */ vh a;

    public h16(vh vhVar) {
        this.a = vhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh vhVar = this.a;
        x20 x20Var = vhVar.c;
        x20Var.o = null;
        if (x20Var.y != null) {
            gt0.f("Unexpected non-null activeTransport", x20Var.w == null);
            vh vhVar2 = this.a;
            vhVar2.a.e().d(vhVar2.c.y);
            return;
        }
        hh5 hh5Var = x20Var.v;
        hh5 hh5Var2 = vhVar.a;
        if (hh5Var == hh5Var2) {
            x20Var.w = hh5Var2;
            x20 x20Var2 = this.a.c;
            x20Var2.v = null;
            bt3 bt3Var = bt3.READY;
            x20Var2.l.c();
            x20Var2.g(e44.a(bt3Var));
        }
    }
}
