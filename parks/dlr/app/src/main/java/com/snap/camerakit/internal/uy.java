package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledFuture;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uy implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ wn1 a;

    public uy(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        wn1.e0.log(Level.SEVERE, "[" + this.a.a + "] Uncaught exception in the SynchronizationContext. Panic!", th);
        wn1 wn1Var = this.a;
        if (wn1Var.B) {
            return;
        }
        wn1Var.B = true;
        uq5 uq5Var = wn1Var.d0;
        uq5Var.f = false;
        ScheduledFuture scheduledFuture = uq5Var.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            uq5Var.g = null;
        }
        wn1Var.j(false);
        wn1Var.G.f(new y3(th));
        wn1Var.R.g(null);
        wn1Var.P.a(uf3.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
        wn1Var.t.a(bt3.TRANSIENT_FAILURE);
    }
}
