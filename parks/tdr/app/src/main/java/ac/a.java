package ac;

import Tb.h;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CachedThreadScheduler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class a extends Tb.f implements g {
    private static final TimeUnit d = TimeUnit.SECONDS;
    static final c e;
    static final C0065a f;
    final ThreadFactory b;
    final AtomicReference<C0065a> c = new AtomicReference<>(f);

    /* JADX INFO: renamed from: ac.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class C0065a {
        private final ThreadFactory a;
        private final long b;
        private final ConcurrentLinkedQueue<c> c;
        private final ic.b d;
        private final ScheduledExecutorService e;
        private final Future<?> f;

        /* JADX INFO: renamed from: ac.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedThreadScheduler.java */
        class ThreadFactoryC0066a implements ThreadFactory {
            final /* synthetic */ ThreadFactory a;

            ThreadFactoryC0066a(ThreadFactory threadFactory) {
                this.a = threadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = this.a.newThread(runnable);
                threadNewThread.setName(threadNewThread.getName() + " (Evictor)");
                return threadNewThread;
            }
        }

        /* JADX INFO: renamed from: ac.a$a$b */
        /* JADX INFO: compiled from: CachedThreadScheduler.java */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C0065a.this.a();
            }
        }

        C0065a(ThreadFactory threadFactory, long j, TimeUnit timeUnit) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            this.a = threadFactory;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.b = nanos;
            this.c = new ConcurrentLinkedQueue<>();
            this.d = new ic.b();
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC0066a(threadFactory));
                e.n(scheduledExecutorServiceNewScheduledThreadPool);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new b(), nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.c.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : this.c) {
                if (cVar.o() > jC) {
                    return;
                }
                if (this.c.remove(cVar)) {
                    this.d.e(cVar);
                }
            }
        }

        c b() {
            if (this.d.b()) {
                return a.e;
            }
            while (!this.c.isEmpty()) {
                c cVarPoll = this.c.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.a);
            this.d.a(cVar);
            return cVar;
        }

        long c() {
            return System.nanoTime();
        }

        void d(c cVar) {
            cVar.p(c() + this.b);
            this.c.offer(cVar);
        }

        void e() {
            try {
                Future<?> future = this.f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
            } finally {
                this.d.d();
            }
        }
    }

    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class b extends Tb.f.a {
        private final C0065a b;
        private final c c;
        private final ic.b a = new ic.b();
        final AtomicBoolean d = new AtomicBoolean();

        /* JADX INFO: renamed from: ac.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedThreadScheduler.java */
        class C0067a implements Xb.a {
            final /* synthetic */ Xb.a a;

            C0067a(Xb.a aVar) {
                this.a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (b.this.b()) {
                    return;
                }
                this.a.call();
            }
        }

        b(C0065a c0065a) {
            this.b = c0065a;
            this.c = c0065a.b();
        }

        @Override // Tb.h
        public boolean b() {
            return this.a.b();
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return e(aVar, 0L, null);
        }

        @Override // Tb.h
        public void d() {
            if (this.d.compareAndSet(false, true)) {
                this.b.d(this.c);
            }
            this.a.d();
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j, TimeUnit timeUnit) {
            if (this.a.b()) {
                return ic.e.c();
            }
            f fVarK = this.c.k(new C0067a(aVar), j, timeUnit);
            this.a.a(fVarK);
            fVarK.c(this.a);
            return fVarK;
        }
    }

    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class c extends e {
        private long j;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.j = 0L;
        }

        public long o() {
            return this.j;
        }

        public void p(long j) {
            this.j = j;
        }
    }

    static {
        c cVar = new c(bc.h.b);
        e = cVar;
        cVar.d();
        C0065a c0065a = new C0065a(null, 0L, null);
        f = c0065a;
        c0065a.e();
    }

    public a(ThreadFactory threadFactory) {
        this.b = threadFactory;
        b();
    }

    @Override // Tb.f
    public Tb.f.a a() {
        return new b(this.c.get());
    }

    public void b() {
        C0065a c0065a = new C0065a(this.b, 60L, d);
        if (O.d.a(this.c, f, c0065a)) {
            return;
        }
        c0065a.e();
    }

    @Override // ac.g
    public void shutdown() {
        C0065a c0065a;
        C0065a c0065a2;
        do {
            c0065a = this.c.get();
            c0065a2 = f;
            if (c0065a == c0065a2) {
                return;
            }
        } while (!O.d.a(this.c, c0065a, c0065a2));
        c0065a.e();
    }
}
