package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hm3 implements Runnable {
    public final /* synthetic */ gw3 a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ hj4 c;

    public hm3(hj4 hj4Var, gw3 gw3Var, Runnable runnable) {
        this.c = hj4Var;
        this.a = gw3Var;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hj4 hj4Var = this.c;
        hj4Var.b.add((Runnable) gt0.a(this.a, "runnable is null"));
        hj4Var.a();
    }

    public final String toString() {
        return this.b.toString() + "(scheduled in SynchronizationContext)";
    }
}
