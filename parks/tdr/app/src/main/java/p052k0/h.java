package p052k0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class h {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f17977b;

        /* JADX INFO: renamed from: k0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0187a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f17978a;

            C0187a(Runnable runnable, String str, int i5) {
                super(runnable, str);
                this.f17978a = i5;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f17978a);
                super.run();
            }
        }

        a(String str, int i5) {
            this.f17976a = str;
            this.f17977b = i5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0187a(runnable, this.f17976a, this.f17977b);
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f17979a;

        b(Handler handler) {
            this.f17979a = (Handler) p062m0.h.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f17979a.post((Runnable) p062m0.h.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f17979a + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f17980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p062m0.a<T> f17981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f17982c;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p062m0.a f17983a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f17984b;

            a(p062m0.a aVar, Object obj) {
                this.f17983a = aVar;
                this.f17984b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f17983a.accept(this.f17984b);
            }
        }

        c(Handler handler, Callable<T> callable, p062m0.a<T> aVar) {
            this.f17980a = callable;
            this.f17981b = aVar;
            this.f17982c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f17980a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f17982c.post(new a(this.f17981b, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i5, int i6) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i6, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i5));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static <T> void c(Executor executor, Callable<T> callable, p062m0.a<T> aVar) {
        executor.execute(new c(p052k0.b.a(), callable, aVar));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, int i5) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i5, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e5) {
            throw e5;
        } catch (ExecutionException e6) {
            throw new RuntimeException(e6);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
