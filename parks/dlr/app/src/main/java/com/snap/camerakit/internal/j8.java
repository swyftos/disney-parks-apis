package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j8 implements jz4 {
    public final /* synthetic */ zs a;
    public final /* synthetic */ mi b;

    public j8(zs zsVar, mi miVar) {
        this.a = zsVar;
        this.b = miVar;
    }

    @Override // com.snap.camerakit.internal.jz4
    public final void run() {
        this.a.b.removeCallbacks(this.b);
    }
}
