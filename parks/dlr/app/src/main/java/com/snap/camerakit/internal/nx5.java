package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nx5 implements Runnable {
    public final /* synthetic */ wn1 a;

    public nx5(wn1 wn1Var) {
        this.a = wn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uq5 uq5Var = this.a.d0;
        uq5Var.f = false;
        ScheduledFuture scheduledFuture = uq5Var.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            uq5Var.g = null;
        }
    }
}
