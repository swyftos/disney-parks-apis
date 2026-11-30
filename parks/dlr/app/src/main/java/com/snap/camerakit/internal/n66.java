package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n66 implements Runnable {
    public final /* synthetic */ rs0 a;

    public n66(rs0 rs0Var) {
        this.a = rs0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rs0 rs0Var = this.a;
        rs0Var.k = null;
        if (rs0Var.h.b()) {
            this.a.b();
        }
    }
}
