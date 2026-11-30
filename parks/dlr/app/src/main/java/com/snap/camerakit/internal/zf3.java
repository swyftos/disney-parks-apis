package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zf3 implements Runnable {
    public final /* synthetic */ nq3 a;

    public zf3(nq3 nq3Var) {
        this.a = nq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mt0 mt0Var = this.a.f;
        mt0Var.z = true;
        ir3 ir3Var = mt0Var.u;
        tb2 tb2Var = mt0Var.s;
        ir3Var.a(tb2Var.a, tb2Var.b, tb2Var.c);
    }
}
