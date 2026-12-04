package C3;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f549b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f550c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f551a;

    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f555d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f556e = e.f570d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f557f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f558g;

        b(boolean z4) {
            this.f552a = z4;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f557f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f557f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f553b, this.f554c, this.f558g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f555d, this.f557f, this.f556e, this.f552a));
            if (this.f558g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f557f = str;
            return this;
        }

        public b c(int i5) {
            this.f553b = i5;
            this.f554c = i5;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: C3.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0006a extends Thread {
            C0006a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0006a(runnable);
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f564e = new AtomicInteger();

        /* JADX INFO: renamed from: C3.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class RunnableC0007a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f565a;

            RunnableC0007a(Runnable runnable) {
                this.f565a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f563d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f565a.run();
                } catch (Throwable th) {
                    d.this.f562c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z4) {
            this.f560a = threadFactory;
            this.f561b = str;
            this.f562c = eVar;
            this.f563d = z4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f560a.newThread(new RunnableC0007a(runnable));
            threadNewThread.setName("glide-" + this.f561b + "-thread-" + this.f564e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f551a = executorService;
    }

    public static b E() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a G() {
        return E().a();
    }

    public static b O() {
        return new b(false).c(c()).b("source");
    }

    public static a P() {
        return O().a();
    }

    public static a R() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f549b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f570d, false)));
    }

    static int a() {
        return c() >= 4 ? 2 : 1;
    }

    public static int c() {
        if (f550c == 0) {
            f550c = Math.min(4, C3.b.a());
        }
        return f550c;
    }

    public static b h() {
        return new b(true).c(a()).b("animation");
    }

    public static a k() {
        return h().a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j5, TimeUnit timeUnit) throws InterruptedException {
        return this.f551a.awaitTermination(j5, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f551a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f551a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f551a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f551a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f551a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f551a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f551a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f551a.submit(runnable);
    }

    public String toString() {
        return this.f551a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j5, TimeUnit timeUnit) throws InterruptedException {
        return this.f551a.invokeAll(collection, j5, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j5, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f551a.invokeAny(collection, j5, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t5) {
        return this.f551a.submit(runnable, t5);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f551a.submit(callable);
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f567a = new C0008a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f570d;

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements e {
            b() {
            }

            @Override // C3.a.e
            public void a(Throwable th) {
                if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th);
            }
        }

        /* JADX INFO: compiled from: GlideExecutor.java */
        class c implements e {
            c() {
            }

            @Override // C3.a.e
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f568b = bVar;
            f569c = new c();
            f570d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: C3.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0008a implements e {
            C0008a() {
            }

            @Override // C3.a.e
            public void a(Throwable th) {
            }
        }
    }
}
