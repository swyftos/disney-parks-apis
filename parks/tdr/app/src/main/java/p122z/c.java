package p122z;

import A.n;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.common.util.concurrent.f;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f21742b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f21743a;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return p122z.a.d();
            }
            if (Looper.myLooper() != null) {
                return new c(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f21744a;

        b(Runnable runnable) {
            this.f21744a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f21744a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: z.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    private static class RunnableScheduledFutureC0234c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<androidx.concurrent.futures.c.a<V>> f21746a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callable<V> f21748c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f<V> f21749d;

        /* JADX INFO: renamed from: z.c$c$a */
        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        class a implements androidx.concurrent.futures.c.InterfaceC0083c<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Handler f21750a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable f21751b;

            /* JADX INFO: renamed from: z.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            class RunnableC0235a implements Runnable {
                RunnableC0235a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableScheduledFutureC0234c.this.f21746a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f21750a.removeCallbacks(RunnableScheduledFutureC0234c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f21750a = handler;
                this.f21751b = callable;
            }

            @Override // androidx.concurrent.futures.c.InterfaceC0083c
            public Object a(androidx.concurrent.futures.c.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new RunnableC0235a(), p122z.a.a());
                RunnableScheduledFutureC0234c.this.f21746a.set(aVar);
                return "HandlerScheduledFuture-" + this.f21751b.toString();
            }
        }

        RunnableScheduledFutureC0234c(Handler handler, long j5, Callable<V> callable) {
            this.f21747b = j5;
            this.f21748c = callable;
            this.f21749d = androidx.concurrent.futures.c.a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z4) {
            return this.f21749d.cancel(z4);
        }

        @Override // java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return (V) this.f21749d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f21747b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f21749d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f21749d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            androidx.concurrent.futures.c.a andSet = this.f21746a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.c(this.f21748c.call());
                } catch (Exception e5) {
                    andSet.f(e5);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j5, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) this.f21749d.get(j5, timeUnit);
        }
    }

    c(Handler handler) {
        this.f21743a = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f21743a + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j5, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f21743a.post(runnable)) {
            throw a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j5, TimeUnit timeUnit) {
        return schedule(new b(runnable), j5, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j5, long j6, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j5, long j6, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j5, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j5, timeUnit);
        RunnableScheduledFutureC0234c runnableScheduledFutureC0234c = new RunnableScheduledFutureC0234c(this.f21743a, jUptimeMillis, callable);
        return this.f21743a.postAtTime(runnableScheduledFutureC0234c, jUptimeMillis) ? runnableScheduledFutureC0234c : n.o(a());
    }
}
