package bn0;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class c extends qm0.k {
    static final f d;
    static final f e;
    static final C0009c h;
    static final a i;
    final ThreadFactory b;
    final AtomicReference<a> c;
    private static final TimeUnit g = TimeUnit.SECONDS;
    private static final long f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    static final class a implements Runnable {
        private final long a;
        private final ConcurrentLinkedQueue<C0009c> b;
        final tm0.a c;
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
            this.c = new tm0.a();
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
            for (C0009c c0009c : this.b) {
                if (c0009c.f() > jC) {
                    return;
                }
                if (this.b.remove(c0009c)) {
                    this.c.b(c0009c);
                }
            }
        }

        C0009c b() {
            if (this.c.e()) {
                return c.h;
            }
            while (!this.b.isEmpty()) {
                C0009c c0009cPoll = this.b.poll();
                if (c0009cPoll != null) {
                    return c0009cPoll;
                }
            }
            C0009c c0009c = new C0009c(this.f);
            this.c.a(c0009c);
            return c0009c;
        }

        long c() {
            return System.nanoTime();
        }

        void d(C0009c c0009c) {
            c0009c.g(c() + this.a);
            this.b.offer(c0009c);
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

    static final class b extends qm0.k.b {
        private final a b;
        private final C0009c c;
        final AtomicBoolean d = new AtomicBoolean();
        private final tm0.a a = new tm0.a();

        b(a aVar) {
            this.b = aVar;
            this.c = aVar.b();
        }

        @Override // qm0.k.b
        public tm0.b b(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.e() ? wm0.c.INSTANCE : this.c.c(runnable, j, timeUnit, this.a);
        }

        @Override // tm0.b
        public void dispose() {
            if (this.d.compareAndSet(false, true)) {
                this.a.dispose();
                this.b.d(this.c);
            }
        }
    }

    /* JADX INFO: renamed from: bn0.c$c, reason: collision with other inner class name */
    static final class C0009c extends e {
        private long c;

        C0009c(ThreadFactory threadFactory) {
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
        C0009c c0009c = new C0009c(new f("RxCachedThreadSchedulerShutdown"));
        h = c0009c;
        c0009c.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        f fVar = new f("RxCachedThreadScheduler", iMax);
        d = fVar;
        e = new f("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, fVar);
        i = aVar;
        aVar.e();
    }

    public c() {
        this(d);
    }

    @Override // qm0.k
    public qm0.k.b a() {
        return new b(this.c.get());
    }

    public void d() {
        a aVar = new a(f, g, this.b);
        if (androidx.camera.view.i.a(this.c, i, aVar)) {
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
