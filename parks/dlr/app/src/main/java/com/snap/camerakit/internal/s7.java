package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s7 implements Runnable {
    public final /* synthetic */ vh a;

    public s7(vh vhVar) {
        this.a = vhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vh vhVar = this.a;
        vhVar.c.t.remove(vhVar.a);
        if (this.a.c.x.a == bt3.SHUTDOWN && this.a.c.t.isEmpty()) {
            x20 x20Var = this.a.c;
            hj4 hj4Var = x20Var.l;
            hj4Var.b.add((Runnable) gt0.a(new bb4(x20Var), "runnable is null"));
            hj4Var.a();
        }
    }
}
