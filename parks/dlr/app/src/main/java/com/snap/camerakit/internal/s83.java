package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class s83 implements Runnable {
    public final yy2 a;
    public final /* synthetic */ vj3 b;

    public s83(vj3 vj3Var, yy2 yy2Var) {
        this.b = vj3Var;
        this.a = yy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.d(this.a);
    }
}
