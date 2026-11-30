package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w62 implements Runnable {
    public final /* synthetic */ rg2 a;

    public w62(rg2 rg2Var) {
        this.a = rg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o31 o31Var = this.a.a;
        o31Var.j.o.c();
        gt0.f("not started", o31Var.g);
        x20 x20Var = o31Var.f;
        if (x20Var.w != null) {
            return;
        }
        hj4 hj4Var = x20Var.l;
        hj4Var.b.add((Runnable) gt0.a(new i53(x20Var), "runnable is null"));
        hj4Var.a();
    }
}
