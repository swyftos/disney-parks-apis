package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pk0 implements Runnable {
    public final /* synthetic */ p30 a;
    public final /* synthetic */ jg1 b;
    public final /* synthetic */ ee c;

    public pk0(ee eeVar, p30 p30Var, jg1 jg1Var) {
        this.c = eeVar;
        this.a = p30Var;
        this.b = jg1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.f.c(this.a, this.b);
    }
}
