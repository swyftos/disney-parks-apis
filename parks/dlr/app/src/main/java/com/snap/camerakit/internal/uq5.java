package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uq5 {
    public final ScheduledExecutorService a;
    public final hj4 b;
    public final xr2 c;
    public final si4 d;
    public long e;
    public boolean f;
    public ScheduledFuture g;

    public uq5(xr2 xr2Var, hj4 hj4Var, ScheduledExecutorService scheduledExecutorService, si4 si4Var) {
        this.c = xr2Var;
        this.b = hj4Var;
        this.a = scheduledExecutorService;
        this.d = si4Var;
        si4Var.b();
    }
}
