package go0;

import a0.d1;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class c extends xn0.e {
    static final g d;
    static final g e;
    static final C0017c h;
    static final a i;
    final ThreadFactory b;
    final AtomicReference<a> c;
    private static final TimeUnit g = TimeUnit.SECONDS;
    private static final long f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static final class a implements Runnable {
        private final long a;
        private final ConcurrentLinkedQueue<C0017c> b;
        final yn0.a c;
        private final ScheduledExecutorService d;
        private final Future<?> e;
        private final ThreadFactory f;

        a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            a aVar;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.a = nanos;
            this.b = new ConcurrentLinkedQueue<>();
            this.c = new yn0.a();
            this.f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.e);
                aVar = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(aVar, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                aVar = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            aVar.d = scheduledExecutorServiceNewScheduledThreadPool;
            aVar.e = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.b.isEmpty()) {
                return;
            }
            long jC = c();
            for (C0017c c0017c : this.b) {
                if (c0017c.f() > jC) {
                    return;
                }
                if (this.b.remove(c0017c)) {
                    this.c.b(c0017c);
                }
            }
        }

        C0017c b() {
            if (this.c.e()) {
                return c.h;
            }
            while (!this.b.isEmpty()) {
                C0017c c0017cPoll = this.b.poll();
                if (c0017cPoll != null) {
                    return c0017cPoll;
                }
            }
            C0017c c0017c = new C0017c(this.f);
            this.c.a(c0017c);
            return c0017c;
        }

        long c() {
            return System.nanoTime();
        }

        void d(C0017c c0017c) {
            c0017c.g(c() + this.a);
            this.b.offer(c0017c);
        }

        void e() {
            this.c.dispose();
            Future<?> future = this.e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            a();
        }
    }

    static final class b extends xn0.e.b {
        private final a b;
        private final C0017c c;
        final AtomicBoolean d = new AtomicBoolean();
        private final yn0.a a = new yn0.a();

        b(a aVar) {
            this.b = aVar;
            this.c = aVar.b();
        }

        @Override // xn0.e.b
        public yn0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.e() ? bo0.c.INSTANCE : this.c.c(runnable, j, timeUnit, this.a);
        }

        @Override // yn0.b
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                this.b.d(this.c);
            }
        }
    }

    /* JADX INFO: renamed from: go0.c$c, reason: collision with other inner class name */
    static final class C0017c extends e {
        private long c;

        C0017c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.c = 0L;
        }

        public long f() {
            return this.c;
        }

        public void g(long j) {
            this.c = j;
        }
    }

    static {
        C0017c c0017c = new C0017c(new g("RxCachedThreadSchedulerShutdown"));
        h = c0017c;
        c0017c.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        g gVar = new g("RxCachedThreadScheduler", iMax);
        d = gVar;
        e = new g("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, gVar);
        i = aVar;
        aVar.e();
    }

    public c() {
        this(d);
    }

    @Override // xn0.e
    public xn0.e.b a() {
        return new b(this.c.get());
    }

    public void d() {
        a aVar = new a(f, g, this.b);
        if (d1.a(this.c, i, aVar)) {
            return;
        }
        aVar.e();
    }

    public c(ThreadFactory threadFactory) {
        this.b = threadFactory;
        this.c = new AtomicReference<>(i);
        d();
    }
}
