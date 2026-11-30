package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uo5 implements Runnable {
    public final /* synthetic */ sv0 a;
    public final /* synthetic */ tb0 b;

    public uo5(sv0 sv0Var, tb0 tb0Var) {
        this.a = sv0Var;
        this.b = tb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e.a(new xe5(this.b));
    }
}
