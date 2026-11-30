package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q9 implements Runnable {
    public final Throwable a;
    public final /* synthetic */ ku b;

    public q9(ku kuVar, Throwable th) {
        this.b = kuVar;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.a.a(this.a);
        } finally {
            this.b.d.c();
        }
    }
}
