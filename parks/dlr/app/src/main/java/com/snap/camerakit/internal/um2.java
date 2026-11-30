package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class um2 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ ug3 b;
    public final /* synthetic */ jg1 c;
    public final /* synthetic */ ax2 d;

    public um2(ax2 ax2Var, lg2 lg2Var, ug3 ug3Var, jg1 jg1Var) {
        this.d = ax2Var;
        this.a = lg2Var;
        this.b = ug3Var;
        this.c = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.d.c(this.a, this.b, this.c);
    }
}
