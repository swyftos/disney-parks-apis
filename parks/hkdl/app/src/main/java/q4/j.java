package q4;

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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class j {

    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f21161b;

        /* JADX INFO: renamed from: q4.j$a$a, reason: collision with other inner class name */
        private static class C0268a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f21162a;

            C0268a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f21162a = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f21162a);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f21160a = str;
            this.f21161b = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0268a(runnable, this.f21160a, this.f21161b);
        }
    }

    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f21163a;

        b(Handler handler) {
            this.f21163a = (Handler) t4.j.j(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f21163a.post((Runnable) t4.j.j(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f21163a + " is shutting down");
        }
    }

    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f21164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private t4.b<T> f21165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f21166c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t4.b f21167a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f21168b;

            a(t4.b bVar, Object obj) {
                this.f21167a = bVar;
                this.f21168b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f21167a.accept(this.f21168b);
            }
        }

        c(Handler handler, Callable<T> callable, t4.b<T> bVar) {
            this.f21164a = callable;
            this.f21165b = bVar;
            this.f21166c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f21164a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f21166c.post(new a(this.f21165b, tCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i6, int i7) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i7, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i6));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static <T> void c(Executor executor, Callable<T> callable, t4.b<T> bVar) {
        executor.execute(new c(q4.b.a(), callable, bVar));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, int i6) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e7) {
            throw e7;
        } catch (ExecutionException e8) {
            throw new RuntimeException(e8);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
