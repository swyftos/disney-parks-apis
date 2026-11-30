package qm0;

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

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c extends hm0.e {
    static final g d;
    static final g e;
    static final C0048c h;
    static final a i;
    final ThreadFactory b;
    final AtomicReference<a> c;
    private static final TimeUnit g = TimeUnit.SECONDS;
    private static final long f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static final class a implements Runnable {
        private final long a;
        private final ConcurrentLinkedQueue<C0048c> b;
        final im0.a c;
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
            this.c = new im0.a();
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
            for (C0048c c0048c : this.b) {
                if (c0048c.f() > jC) {
                    return;
                }
                if (this.b.remove(c0048c)) {
                    this.c.a(c0048c);
                }
            }
        }

        C0048c b() {
            if (this.c.e()) {
                return c.h;
            }
            while (!this.b.isEmpty()) {
                C0048c c0048cPoll = this.b.poll();
                if (c0048cPoll != null) {
                    return c0048cPoll;
                }
            }
            C0048c c0048c = new C0048c(this.f);
            this.c.c(c0048c);
            return c0048c;
        }

        long c() {
            return System.nanoTime();
        }

        void d(C0048c c0048c) {
            c0048c.g(c() + this.a);
            this.b.offer(c0048c);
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

    static final class b extends hm0.e.b {
        private final a b;
        private final C0048c c;
        final AtomicBoolean d = new AtomicBoolean();
        private final im0.a a = new im0.a();

        b(a aVar) {
            this.b = aVar;
            this.c = aVar.b();
        }

        @Override // hm0.e.b
        public im0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.e() ? lm0.c.INSTANCE : this.c.c(runnable, j, timeUnit, this.a);
        }

        @Override // im0.b
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                this.b.d(this.c);
            }
        }
    }

    /* JADX INFO: renamed from: qm0.c$c, reason: collision with other inner class name */
    static final class C0048c extends e {
        private long c;

        C0048c(ThreadFactory threadFactory) {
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
        C0048c c0048c = new C0048c(new g("RxCachedThreadSchedulerShutdown"));
        h = c0048c;
        c0048c.dispose();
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

    @Override // hm0.e
    public hm0.e.b a() {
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
