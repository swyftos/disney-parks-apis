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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class a extends Tb.f implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TimeUnit f14949d = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final c f14950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final C0178a f14951f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f14952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<C0178a> f14953c = new AtomicReference<>(f14951f);

    /* JADX INFO: renamed from: ac.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class C0178a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f14954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f14955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f14956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ic.b f14957d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f14958e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Future<?> f14959f;

        /* JADX INFO: renamed from: ac.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedThreadScheduler.java */
        class ThreadFactoryC0179a implements ThreadFactory {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ThreadFactory f14960a;

            ThreadFactoryC0179a(ThreadFactory threadFactory) {
                this.f14960a = threadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = this.f14960a.newThread(runnable);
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
                C0178a.this.a();
            }
        }

        C0178a(ThreadFactory threadFactory, long j10, TimeUnit timeUnit) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            this.f14954a = threadFactory;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f14955b = nanos;
            this.f14956c = new ConcurrentLinkedQueue<>();
            this.f14957d = new ic.b();
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC0179a(threadFactory));
                e.n(scheduledExecutorServiceNewScheduledThreadPool);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new b(), nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f14958e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f14959f = scheduledFutureScheduleWithFixedDelay;
        }

        void a() {
            if (this.f14956c.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : this.f14956c) {
                if (cVar.o() > jC) {
                    return;
                }
                if (this.f14956c.remove(cVar)) {
                    this.f14957d.e(cVar);
                }
            }
        }

        c b() {
            if (this.f14957d.b()) {
                return a.f14950e;
            }
            while (!this.f14956c.isEmpty()) {
                c cVarPoll = this.f14956c.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f14954a);
            this.f14957d.a(cVar);
            return cVar;
        }

        long c() {
            return System.nanoTime();
        }

        void d(c cVar) {
            cVar.p(c() + this.f14955b);
            this.f14956c.offer(cVar);
        }

        void e() {
            try {
                Future<?> future = this.f14959f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.f14958e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
            } finally {
                this.f14957d.d();
            }
        }
    }

    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class b extends Tb.f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C0178a f14964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f14965c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ic.b f14963a = new ic.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f14966d = new AtomicBoolean();

        /* JADX INFO: renamed from: ac.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CachedThreadScheduler.java */
        class C0180a implements Xb.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Xb.a f14967a;

            C0180a(Xb.a aVar) {
                this.f14967a = aVar;
            }

            @Override // Xb.a
            public void call() {
                if (b.this.b()) {
                    return;
                }
                this.f14967a.call();
            }
        }

        b(C0178a c0178a) {
            this.f14964b = c0178a;
            this.f14965c = c0178a.b();
        }

        @Override // Tb.h
        public boolean b() {
            return this.f14963a.b();
        }

        @Override // Tb.f.a
        public h c(Xb.a aVar) {
            return e(aVar, 0L, null);
        }

        @Override // Tb.h
        public void d() {
            if (this.f14966d.compareAndSet(false, true)) {
                this.f14964b.d(this.f14965c);
            }
            this.f14963a.d();
        }

        @Override // Tb.f.a
        public h e(Xb.a aVar, long j10, TimeUnit timeUnit) {
            if (this.f14963a.b()) {
                return ic.e.c();
            }
            f fVarK = this.f14965c.k(new C0180a(aVar), j10, timeUnit);
            this.f14963a.a(fVarK);
            fVarK.c(this.f14963a);
            return fVarK;
        }
    }

    /* JADX INFO: compiled from: CachedThreadScheduler.java */
    private static final class c extends e {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f14969j;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f14969j = 0L;
        }

        public long o() {
            return this.f14969j;
        }

        public void p(long j10) {
            this.f14969j = j10;
        }
    }

    static {
        c cVar = new c(bc.h.f22935b);
        f14950e = cVar;
        cVar.d();
        C0178a c0178a = new C0178a(null, 0L, null);
        f14951f = c0178a;
        c0178a.e();
    }

    public a(ThreadFactory threadFactory) {
        this.f14952b = threadFactory;
        b();
    }

    @Override // Tb.f
    public Tb.f.a a() {
        return new b(this.f14953c.get());
    }

    public void b() {
        C0178a c0178a = new C0178a(this.f14952b, 60L, f14949d);
        if (O.d.a(this.f14953c, f14951f, c0178a)) {
            return;
        }
        c0178a.e();
    }

    @Override // ac.g
    public void shutdown() {
        C0178a c0178a;
        C0178a c0178a2;
        do {
            c0178a = this.f14953c.get();
            c0178a2 = f14951f;
            if (c0178a == c0178a2) {
                return;
            }
        } while (!O.d.a(this.f14953c, c0178a, c0178a2));
        c0178a.e();
    }
}
