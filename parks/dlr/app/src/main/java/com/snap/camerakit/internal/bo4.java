package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bo4 implements Runnable {
    public final /* synthetic */ fq1 a;
    public final /* synthetic */ z75 b;

    public bo4(z75 z75Var, fq1 fq1Var) {
        this.b = z75Var;
        this.a = fq1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.u.c(this.a);
    }
}
