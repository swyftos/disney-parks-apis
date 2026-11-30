package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ib4 extends y22 {
    public static final hy0 d;
    public static final hy0 e;
    public static final f14 h;
    public static final boolean i;
    public static final xf3 j;
    public final AtomicReference c;
    public static final TimeUnit g = TimeUnit.SECONDS;
    public static final long f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    static {
        f14 f14Var = new f14(new hy0("RxCachedThreadSchedulerShutdown"));
        h = f14Var;
        f14Var.c();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        hy0 hy0Var = new hy0("RxCachedThreadScheduler", iMax);
        d = hy0Var;
        e = new hy0("RxCachedWorkerPoolEvictor", iMax);
        i = Boolean.getBoolean("rx3.io-scheduled-release");
        xf3 xf3Var = new xf3(0L, null, hy0Var);
        j = xf3Var;
        xf3Var.c.c();
        ScheduledFuture scheduledFuture = xf3Var.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = xf3Var.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public ib4() {
        hy0 hy0Var = d;
        xf3 xf3Var = j;
        AtomicReference atomicReference = new AtomicReference(xf3Var);
        this.c = atomicReference;
        xf3 xf3Var2 = new xf3(f, g, hy0Var);
        if (a0.d1.a(atomicReference, xf3Var, xf3Var2)) {
            return;
        }
        xf3Var2.c.c();
        ScheduledFuture scheduledFuture = xf3Var2.e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = xf3Var2.d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new lq3((xf3) this.c.get());
    }
}
