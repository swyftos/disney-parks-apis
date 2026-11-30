package com.snap.camerakit.internal;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wa1 extends y22 {
    public static final hy0 d;
    public final AtomicReference c;

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        d = new hy0("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), 0);
    }

    public wa1() {
        hy0 hy0Var = d;
        AtomicReference atomicReference = new AtomicReference();
        this.c = atomicReference;
        atomicReference.lazySet(nc2.a(hy0Var));
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 a(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future future;
        Runnable runnableC = ud0.c(runnable);
        boolean z = true;
        if (j2 > 0) {
            e40 e40Var = new e40(runnableC, true);
            try {
                e40Var.a(((ScheduledExecutorService) this.c.get()).scheduleAtFixedRate(e40Var, j, j2, timeUnit));
                return e40Var;
            } catch (RejectedExecutionException e) {
                ud0.g(e);
                return m16.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.c.get();
        xw0 xw0Var = new xw0(runnableC, scheduledExecutorService);
        try {
            Future futureSubmit = j <= 0 ? scheduledExecutorService.submit(xw0Var) : scheduledExecutorService.schedule(xw0Var, j, timeUnit);
            do {
                future = (Future) xw0Var.c.get();
                if (future == xw0.f) {
                    if (xw0Var.e == Thread.currentThread()) {
                        z = false;
                    }
                    futureSubmit.cancel(z);
                    return xw0Var;
                }
            } while (!a0.d1.a(xw0Var.c, future, futureSubmit));
            return xw0Var;
        } catch (RejectedExecutionException e2) {
            ud0.g(e2);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final gc0 b(Runnable runnable, long j, TimeUnit timeUnit) {
        be0 be0Var = new be0(ud0.c(runnable), true);
        try {
            be0Var.a(j <= 0 ? ((ScheduledExecutorService) this.c.get()).submit(be0Var) : ((ScheduledExecutorService) this.c.get()).schedule(be0Var, j, timeUnit));
            return be0Var;
        } catch (RejectedExecutionException e) {
            ud0.g(e);
            return m16.INSTANCE;
        }
    }

    @Override // com.snap.camerakit.internal.y22
    public final ms1 k() {
        return new x01((ScheduledExecutorService) this.c.get());
    }
}
