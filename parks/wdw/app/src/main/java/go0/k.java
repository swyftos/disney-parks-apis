package go0;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class k extends xn0.e {
    static final g d;
    static final ScheduledExecutorService e;
    final ThreadFactory b;
    final AtomicReference<ScheduledExecutorService> c;

    static final class a extends xn0.e.b {
        final ScheduledExecutorService a;
        final yn0.a b = new yn0.a();
        volatile boolean c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.a = scheduledExecutorService;
        }

        @Override // xn0.e.b
        public yn0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.c) {
                return bo0.c.INSTANCE;
            }
            i iVar = new i(io0.a.n(runnable), this.b);
            this.b.a(iVar);
            try {
                iVar.a(j <= 0 ? this.a.submit((Callable) iVar) : this.a.schedule((Callable) iVar, j, timeUnit));
                return iVar;
            } catch (RejectedExecutionException e) {
                dispose();
                io0.a.l(e);
                return bo0.c.INSTANCE;
            }
        }

        @Override // yn0.b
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

    @Override // xn0.e
    public xn0.e.b a() {
        return new a(this.c.get());
    }

    @Override // xn0.e
    public yn0.b c(Runnable runnable, long j, TimeUnit timeUnit) {
        h hVar = new h(io0.a.n(runnable));
        try {
            hVar.a(j <= 0 ? this.c.get().submit(hVar) : this.c.get().schedule(hVar, j, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e2) {
            io0.a.l(e2);
            return bo0.c.INSTANCE;
        }
    }

    public k(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.c = atomicReference;
        this.b = threadFactory;
        atomicReference.lazySet(d(threadFactory));
    }
}
