package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d74 {
    public final gw3 a;
    public final ScheduledFuture b;

    public d74(gw3 gw3Var, ScheduledFuture scheduledFuture) {
        this.a = gw3Var;
        this.b = (ScheduledFuture) gt0.a(scheduledFuture, "future");
    }

    public final void a() {
        this.a.b = true;
        this.b.cancel(false);
    }
}
