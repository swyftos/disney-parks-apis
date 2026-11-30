package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yi2 implements Runnable {
    public final Runnable a;
    public final hd3 b;
    public final long c;

    public yi2(Runnable runnable, hd3 hd3Var, long j) {
        this.a = runnable;
        this.b = hd3Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.d) {
            return;
        }
        hd3 hd3Var = this.b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hd3Var.getClass();
        long jA = ms1.a(timeUnit);
        long j = this.c;
        if (j > jA) {
            try {
                Thread.sleep(j - jA);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                ud0.g(e);
                return;
            }
        }
        if (this.b.d) {
            return;
        }
        this.a.run();
    }
}
