package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xf3 implements Runnable {
    public final long a;
    public final ConcurrentLinkedQueue b;
    public final nj1 c;
    public final ScheduledExecutorService d;
    public final ScheduledFuture e;
    public final hy0 f;

    public xf3(long j, TimeUnit timeUnit, hy0 hy0Var) {
        xf3 xf3Var;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.a = nanos;
        this.b = new ConcurrentLinkedQueue();
        this.c = new nj1();
        this.f = hy0Var;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, ib4.e);
            xf3Var = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(xf3Var, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            xf3Var = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        xf3Var.d = scheduledExecutorServiceNewScheduledThreadPool;
        xf3Var.e = scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<f14> concurrentLinkedQueue = this.b;
        nj1 nj1Var = this.c;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (f14 f14Var : concurrentLinkedQueue) {
            if (f14Var.c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(f14Var) && nj1Var.b(f14Var)) {
                f14Var.c();
            }
        }
    }
}
