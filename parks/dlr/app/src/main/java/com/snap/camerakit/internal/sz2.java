package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sz2 implements Runnable {
    public final at0 a;
    public final long b;

    public sz2(at0 at0Var, long j) {
        this.a = at0Var;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
