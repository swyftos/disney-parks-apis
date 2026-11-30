package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mn4 implements Runnable {
    public final /* synthetic */ hh5 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ x20 c;

    public mn4(x20 x20Var, hh5 hh5Var, boolean z) {
        this.c = x20Var;
        this.a = hh5Var;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.u.b(this.a, this.b);
    }
}
