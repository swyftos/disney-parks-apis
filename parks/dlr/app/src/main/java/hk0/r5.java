package hk0;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r5 implements Runnable {
    public final long a;
    public final ConcurrentLinkedQueue b;
    public final j2 c;
    public final ScheduledExecutorService d;
    public final ScheduledFuture e;
    public final ThreadFactory f;

    public r5(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
        r5 r5Var;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
        this.a = nanos;
        this.b = new ConcurrentLinkedQueue();
        this.c = new j2();
        this.f = threadFactory;
        if (timeUnit != null) {
            scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, j9.d);
            r5Var = this;
            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(r5Var, nanos, nanos, TimeUnit.NANOSECONDS);
        } else {
            r5Var = this;
            scheduledExecutorServiceNewScheduledThreadPool = null;
            scheduledFutureScheduleWithFixedDelay = null;
        }
        r5Var.d = scheduledExecutorServiceNewScheduledThreadPool;
        r5Var.e = scheduledFutureScheduleWithFixedDelay;
    }

    public final j8 a() {
        if (this.c.b) {
            return j9.g;
        }
        while (!this.b.isEmpty()) {
            j8 j8Var = (j8) this.b.poll();
            if (j8Var != null) {
                return j8Var;
            }
        }
        j8 j8Var2 = new j8(this.f);
        this.c.a(j8Var2);
        return j8Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue<j8> concurrentLinkedQueue = this.b;
        j2 j2Var = this.c;
        if (concurrentLinkedQueue.isEmpty()) {
            return;
        }
        long jNanoTime = System.nanoTime();
        for (j8 j8Var : concurrentLinkedQueue) {
            if (j8Var.c > jNanoTime) {
                return;
            }
            if (concurrentLinkedQueue.remove(j8Var) && j2Var.c(j8Var)) {
                j8Var.b();
            }
        }
    }
}
