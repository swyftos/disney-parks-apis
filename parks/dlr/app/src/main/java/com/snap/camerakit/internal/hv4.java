package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hv4 implements Runnable {
    public final /* synthetic */ lg2 a;
    public final /* synthetic */ cp5 b;

    public hv4(cp5 cp5Var, lg2 lg2Var) {
        this.b = cp5Var;
        this.a = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.h.d(this.a);
    }
}
