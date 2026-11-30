package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mt2 implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ io3 b;

    public mt2(io3 io3Var, Object obj) {
        this.b = io3Var;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.d(this.a);
    }
}
