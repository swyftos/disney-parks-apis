package p119j0;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class h {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f37569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37570b;

        /* JADX INFO: renamed from: j0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0349a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f37571a;

            C0349a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f37571a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f37571a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f37569a = str;
            this.f37570b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0349a(runnable, this.f37569a, this.f37570b);
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f37572a;

        b(Handler handler) {
            this.f37572a = (Handler) p146l0.h.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f37572a.post((Runnable) p146l0.h.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f37572a + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f37573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p146l0.a<T> f37574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f37575c;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ p146l0.a f37576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f37577b;

            a(p146l0.a aVar, Object obj) {
                this.f37576a = aVar;
                this.f37577b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f37576a.accept(this.f37577b);
            }
        }

        c(Handler handler, Callable<T> callable, p146l0.a<T> aVar) {
            this.f37573a = callable;
            this.f37574b = aVar;
            this.f37575c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f37573a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f37575c.post(new a(this.f37574b, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static <T> void c(Executor executor, Callable<T> callable, p146l0.a<T> aVar) {
        executor.execute(new c(p119j0.b.a(), callable, aVar));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
