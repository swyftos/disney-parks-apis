package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u35 implements Runnable {
    public final /* synthetic */ lo a;

    public u35(lo loVar) {
        this.a = loVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lo loVar = this.a;
        if (loVar.d.D == null) {
            if (loVar.a.get() == wn1.i0) {
                this.a.a.set(null);
            }
            this.a.d.H.a(wn1.f0);
        }
    }
}
