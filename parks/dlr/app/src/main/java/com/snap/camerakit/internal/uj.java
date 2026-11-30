package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uj implements Runnable {
    public final Object a;
    public final /* synthetic */ ku b;

    public uj(ku kuVar, Object obj) {
        this.b = kuVar;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.a(this.a);
    }
}
