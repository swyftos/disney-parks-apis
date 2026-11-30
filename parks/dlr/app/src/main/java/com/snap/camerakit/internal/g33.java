package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g33 implements Runnable {
    public final jt2 a;
    public final /* synthetic */ hd3 b;

    public g33(hd3 hd3Var, jt2 jt2Var) {
        this.b = hd3Var;
        this.a = jt2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d = true;
        this.b.a.remove(this.a);
    }
}
