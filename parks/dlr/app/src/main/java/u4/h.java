package u4;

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
import x4.j;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class h {

    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f22273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22274b;

        /* JADX INFO: renamed from: u4.h$a$a, reason: collision with other inner class name */
        private static class C0274a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f22275a;

            C0274a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f22275a = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f22275a);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f22273a = str;
            this.f22274b = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0274a(runnable, this.f22273a, this.f22274b);
        }
    }

    private static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f22276a;

        b(Handler handler) {
            this.f22276a = (Handler) j.j(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f22276a.post((Runnable) j.j(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f22276a + " is shutting down");
        }
    }

    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f22277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x4.b<T> f22278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f22279c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x4.b f22280a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f22281b;

            a(x4.b bVar, Object obj) {
                this.f22280a = bVar;
                this.f22281b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f22280a.accept(this.f22281b);
            }
        }

        c(Handler handler, Callable<T> callable, x4.b<T> bVar) {
            this.f22277a = callable;
            this.f22278b = bVar;
            this.f22279c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f22277a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f22279c.post(new a(this.f22278b, tCall));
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

    static <T> void c(Executor executor, Callable<T> callable, x4.b<T> bVar) {
        executor.execute(new c(u4.b.a(), callable, bVar));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, int i6) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw e6;
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
