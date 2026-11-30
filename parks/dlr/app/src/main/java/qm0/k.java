package qm0;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class k extends hm0.e {
    static final g d;
    static final ScheduledExecutorService e;
    final ThreadFactory b;
    final AtomicReference<ScheduledExecutorService> c;

    static final class a extends hm0.e.b {
        final ScheduledExecutorService a;
        final im0.a b = new im0.a();
        volatile boolean c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // hm0.e.b
        public im0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.c) {
                return lm0.c.INSTANCE;
            }
            i iVar = new i(sm0.a.n(runnable), this.b);
            this.b.c(iVar);
            try {
                iVar.a(j <= 0 ? this.a.submit((Callable) iVar) : this.a.schedule((Callable) iVar, j, timeUnit));
                return iVar;
            } catch (RejectedExecutionException e) {
                dispose();
                sm0.a.l(e);
                return lm0.c.INSTANCE;
            }
        }

        @Override // im0.b
        public void dispose() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.b.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        d = new g("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public k() {
        this(d);
    }

    static ScheduledExecutorService d(ThreadFactory threadFactory) {
        return j.a(threadFactory);
    }

    @Override // hm0.e
    public hm0.e.b a() {
        return new a(this.c.get());
    }

    @Override // hm0.e
    public im0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        h hVar = new h(sm0.a.n(runnable));
        try {
            hVar.a(j <= 0 ? this.c.get().submit(hVar) : this.c.get().schedule(hVar, j, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e2) {
            sm0.a.l(e2);
            return lm0.c.INSTANCE;
        }
    }

    public k(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.c = atomicReference;
        this.b = threadFactory;
        atomicReference.lazySet(d(threadFactory));
    }
}
