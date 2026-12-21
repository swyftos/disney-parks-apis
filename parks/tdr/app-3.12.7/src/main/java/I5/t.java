package I5;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: ExecutorUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class t {

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicLong f2951b;

        /* JADX INFO: renamed from: I5.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExecutorUtils.java */
        class C0046a extends AbstractRunnableC0875c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f2952a;

            C0046a(Runnable runnable) {
                this.f2952a = runnable;
            }

            @Override // I5.AbstractRunnableC0875c
            public void a() {
                this.f2952a.run();
            }
        }

        a(String str, AtomicLong atomicLong) {
            this.f2950a = str;
            this.f2951b = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0046a(runnable));
            threadNewThread.setName(this.f2950a + this.f2951b.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: ExecutorUtils.java */
    class b extends AbstractRunnableC0875c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ExecutorService f2955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f2956c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TimeUnit f2957d;

        b(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
            this.f2954a = str;
            this.f2955b = executorService;
            this.f2956c = j10;
            this.f2957d = timeUnit;
        }

        @Override // I5.AbstractRunnableC0875c
        public void a() {
            try {
                F5.f.f().b("Executing shutdown hook for " + this.f2954a);
                this.f2955b.shutdown();
                if (this.f2955b.awaitTermination(this.f2956c, this.f2957d)) {
                    return;
                }
                F5.f.f().b(this.f2954a + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.f2955b.shutdownNow();
            } catch (InterruptedException unused) {
                F5.f.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.f2954a));
                this.f2955b.shutdownNow();
            }
        }
    }

    private static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    private static void b(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j10, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    private static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
