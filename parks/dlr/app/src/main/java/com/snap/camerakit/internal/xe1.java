package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xe1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ee b;

    public xe1(ee eeVar, int i) {
        this.b = eeVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f.b(this.a);
    }
}
