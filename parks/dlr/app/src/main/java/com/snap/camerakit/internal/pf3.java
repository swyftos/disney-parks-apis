package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pf3 implements Runnable {
    public final /* synthetic */ eq3 a;

    public pf3(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x20 x20Var = this.a.b;
        b45 b45Var = x20Var.s;
        x20Var.r = null;
        x20Var.s = null;
        b45Var.d(lg2.o.e("InternalSubchannel closed transport due to address change"));
    }
}
