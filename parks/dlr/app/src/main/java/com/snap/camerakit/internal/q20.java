package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q20 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ nc0 b;

    public q20(nc0 nc0Var, boolean z) {
        this.b = nc0Var;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            cx0 cx0Var = this.b.b;
            cx0Var.l = true;
            if (cx0Var.i > 0) {
                si4 si4Var = cx0Var.k;
                si4Var.getClass();
                si4Var.a = false;
                si4Var.b();
            }
        }
        this.b.b.q = false;
    }
}
