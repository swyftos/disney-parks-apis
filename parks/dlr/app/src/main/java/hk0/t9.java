package hk0;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t9 extends s9 {
    public static final y1 b;
    public static final ScheduledExecutorService c;
    public final AtomicReference a;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        c = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        b = new y1("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public t9(y1 y1Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        atomicReference.lazySet(e(y1Var));
    }

    public static ScheduledThreadPoolExecutor e(y1 y1Var) {
        return pb.a(y1Var);
    }

    @Override // hk0.s9
    public final p4 b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        c5 c5Var = new c5(w.c(runnable), true);
        try {
            Future futureSubmit = j <= 0 ? ((ScheduledExecutorService) this.a.get()).submit(c5Var) : ((ScheduledExecutorService) this.a.get()).schedule(c5Var, j, timeUnit);
            do {
                future = (Future) c5Var.get();
                if (future == k.d) {
                    break;
                }
                if (future == k.e) {
                    if (c5Var.c == Thread.currentThread()) {
                        futureSubmit.cancel(false);
                        return c5Var;
                    }
                    futureSubmit.cancel(c5Var.b);
                    return c5Var;
                }
            } while (!a0.d1.a(c5Var, future, futureSubmit));
            return c5Var;
        } catch (RejectedExecutionException e) {
            w.f(e);
            return ek.INSTANCE;
        }
    }

    @Override // hk0.s9
    public final s8 c() {
        return new t8((ScheduledExecutorService) this.a.get());
    }

    @Override // hk0.s9
    public final void d() {
        AtomicReference atomicReference = this.a;
        ScheduledExecutorService scheduledExecutorService = c;
        ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) atomicReference.getAndSet(scheduledExecutorService);
        if (scheduledExecutorService2 != scheduledExecutorService) {
            scheduledExecutorService2.shutdownNow();
        }
    }
}
