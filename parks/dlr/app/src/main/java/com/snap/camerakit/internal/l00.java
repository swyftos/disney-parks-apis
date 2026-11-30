package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class l00 implements Runnable {
    public final /* synthetic */ StringBuilder a;
    public final /* synthetic */ ee b;

    public l00(ee eeVar, StringBuilder sb) {
        this.b = eeVar;
        this.a = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.f(lg2.h.e(this.a.toString()), true);
    }
}
