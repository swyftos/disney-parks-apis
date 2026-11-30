package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x41 implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ee b;

    public x41(ee eeVar, Object obj) {
        this.b = eeVar;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.d(this.a);
    }
}
