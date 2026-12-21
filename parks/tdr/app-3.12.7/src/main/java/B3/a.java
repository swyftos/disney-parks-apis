package B3;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f709b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f710c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f711a;

    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ThreadFactory f715d = new c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private e f716e = e.f730d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f718g;

        b(boolean z10) {
            this.f712a = z10;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f717f)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f717f);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f713b, this.f714c, this.f718g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f715d, this.f717f, this.f716e, this.f712a));
            if (this.f718g != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public b b(String str) {
            this.f717f = str;
            return this;
        }

        public b c(int i10) {
            this.f713b = i10;
            this.f714c = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: B3.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0011a extends Thread {
            C0011a(Runnable runnable) {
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
            return new C0011a(runnable);
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class d implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e f722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f723d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final AtomicInteger f724e = new AtomicInteger();

        /* JADX INFO: renamed from: B3.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class RunnableC0012a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f725a;

            RunnableC0012a(Runnable runnable) {
                this.f725a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f723d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f725a.run();
                } catch (Throwable th) {
                    d.this.f722c.a(th);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f720a = threadFactory;
            this.f721b = str;
            this.f722c = eVar;
            this.f723d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.f720a.newThread(new RunnableC0012a(runnable));
            threadNewThread.setName("glide-" + this.f721b + "-thread-" + this.f724e.getAndIncrement());
            return threadNewThread;
        }
    }

    a(ExecutorService executorService) {
        this.f711a = executorService;
    }

    public static b D() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a H() {
        return D().a();
    }

    public static b I() {
        return new b(false).c(c()).b("source");
    }

    public static a K() {
        return I().a();
    }

    public static a R() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f709b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f730d, false)));
    }

    static int a() {
        return c() >= 4 ? 2 : 1;
    }

    public static int c() {
        if (f710c == 0) {
            f710c = Math.min(4, B3.b.a());
        }
        return f710c;
    }

    public static b h() {
        return new b(true).c(a()).b("animation");
    }

    public static a k() {
        return h().a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f711a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f711a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f711a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f711a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f711a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f711a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f711a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f711a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f711a.submit(runnable);
    }

    public String toString() {
        return this.f711a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        return this.f711a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f711a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f711a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f711a.submit(callable);
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f727a = new C0013a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final e f730d;

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements e {
            b() {
            }

            @Override // B3.a.e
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

            @Override // B3.a.e
            public void a(Throwable th) {
                if (th != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            }
        }

        static {
            b bVar = new b();
            f728b = bVar;
            f729c = new c();
            f730d = bVar;
        }

        void a(Throwable th);

        /* JADX INFO: renamed from: B3.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0013a implements e {
            C0013a() {
            }

            @Override // B3.a.e
            public void a(Throwable th) {
            }
        }
    }
}
