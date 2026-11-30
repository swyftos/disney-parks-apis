package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z implements Runnable {
    public final /* synthetic */ ku a;

    public z(ku kuVar) {
        this.a = kuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.a.a();
        } finally {
            this.a.d.c();
        }
    }
}
