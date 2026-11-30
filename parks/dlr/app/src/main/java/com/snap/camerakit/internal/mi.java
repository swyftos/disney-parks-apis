package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mi implements Runnable {
    public final /* synthetic */ zs a;
    public final /* synthetic */ hx b;

    public mi(zs zsVar, hx hxVar) {
        this.a = zsVar;
        this.b = hxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a(this.a.a);
    }
}
