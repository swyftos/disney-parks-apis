package com.snap.camerakit.internal;

import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zl implements Runnable {
    public final /* synthetic */ oz2 a;

    public zl(oz2 oz2Var) {
        this.a = oz2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oz2 oz2Var = this.a;
        long j = oz2Var.a;
        long jMax = Math.max(2 * j, j);
        boolean zCompareAndSet = oz2Var.b.b.compareAndSet(oz2Var.a, jMax);
        if (!oz2.c && oz2Var.b.b.get() < jMax) {
            throw new AssertionError();
        }
        if (zCompareAndSet) {
            m93.c.log(Level.WARNING, "Increased {0} to {1}", new Object[]{oz2Var.b.a, Long.valueOf(jMax)});
        }
    }
}
