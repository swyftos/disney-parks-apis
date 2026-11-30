package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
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
