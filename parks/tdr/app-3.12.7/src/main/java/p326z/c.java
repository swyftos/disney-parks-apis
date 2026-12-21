package p326z;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends AbstractExecutorService implements ScheduledExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<ScheduledExecutorService> f61198b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f61199a;

    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    class a extends ThreadLocal<ScheduledExecutorService> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return p326z.a.d();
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
        final /* synthetic */ Runnable f61200a;

        b(Runnable runnable) {
            this.f61200a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f61200a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: z.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
    private static class RunnableScheduledFutureC0593c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<androidx.concurrent.futures.c.a<V>> f61202a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f61203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Callable<V> f61204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final f<V> f61205d;

        /* JADX INFO: renamed from: z.c$c$a */
        /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
        class a implements androidx.concurrent.futures.c.InterfaceC0199c<V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Handler f61206a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Callable f61207b;

            /* JADX INFO: renamed from: z.c$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HandlerScheduledExecutorService.java */
            class RunnableC0594a implements Runnable {
                RunnableC0594a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableScheduledFutureC0593c.this.f61202a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f61206a.removeCallbacks(RunnableScheduledFutureC0593c.this);
                    }
                }
            }

            a(Handler handler, Callable callable) {
                this.f61206a = handler;
                this.f61207b = callable;
            }

            @Override // androidx.concurrent.futures.c.InterfaceC0199c
            public Object a(androidx.concurrent.futures.c.a<V> aVar) throws RejectedExecutionException {
                aVar.a(new RunnableC0594a(), p326z.a.a());
                RunnableScheduledFutureC0593c.this.f61202a.set(aVar);
                return "HandlerScheduledFuture-" + this.f61207b.toString();
            }
        }

        RunnableScheduledFutureC0593c(Handler handler, long j10, Callable<V> callable) {
            this.f61203b = j10;
            this.f61204c = callable;
            this.f61205d = androidx.concurrent.futures.c.a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f61205d.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return this.f61205d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f61203b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f61205d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f61205d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            androidx.concurrent.futures.c.a andSet = this.f61202a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.c(this.f61204c.call());
                } catch (Exception e10) {
                    andSet.f(e10);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f61205d.get(j10, timeUnit);
        }
    }

    c(Handler handler) {
        this.f61199a = handler;
    }

    private RejectedExecutionException a() {
        return new RejectedExecutionException(this.f61199a + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f61199a.post(runnable)) {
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
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(c.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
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
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        RunnableScheduledFutureC0593c runnableScheduledFutureC0593c = new RunnableScheduledFutureC0593c(this.f61199a, jUptimeMillis, callable);
        return this.f61199a.postAtTime(runnableScheduledFutureC0593c, jUptimeMillis) ? runnableScheduledFutureC0593c : n.o(a());
    }
}
