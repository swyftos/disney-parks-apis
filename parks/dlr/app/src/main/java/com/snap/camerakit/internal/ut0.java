package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ut0 implements Runnable {
    public final /* synthetic */ o31 a;

    public ut0(o31 o31Var) {
        this.a = o31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x20 x20Var = this.a.f;
        lg2 lg2Var = wn1.g0;
        hj4 hj4Var = x20Var.l;
        hj4Var.b.add((Runnable) gt0.a(new x04(x20Var, lg2Var), "runnable is null"));
        hj4Var.a();
    }
}
