package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class iz1 implements Runnable {
    public final /* synthetic */ fq1 a;
    public final /* synthetic */ q33 b;

    public iz1(q33 q33Var, fq1 fq1Var) {
        this.b = q33Var;
        this.a = fq1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.c(this.a);
    }
}
