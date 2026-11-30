package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ij2 implements Runnable {
    public final /* synthetic */ jg1 a;
    public final /* synthetic */ q33 b;

    public ij2(q33 q33Var, jg1 jg1Var) {
        this.b = q33Var;
        this.a = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.b(this.a);
    }
}
