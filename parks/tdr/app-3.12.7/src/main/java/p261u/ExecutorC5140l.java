package p261u;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p146l0.h;
import p300x.InterfaceC5675x;

/* JADX INFO: renamed from: u.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ExecutorC5140l implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f54708c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54709a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f54710b = b();

    /* JADX INFO: renamed from: u.l$a */
    /* JADX INFO: compiled from: CameraExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f54711a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f54711a.getAndIncrement())));
            return thread;
        }
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f54708c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: u.k
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                O.c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    void c(InterfaceC5675x interfaceC5675x) {
        ThreadPoolExecutor threadPoolExecutor;
        h.g(interfaceC5675x);
        synchronized (this.f54709a) {
            try {
                if (this.f54710b.isShutdown()) {
                    this.f54710b = b();
                }
                threadPoolExecutor = this.f54710b;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, interfaceC5675x.b().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h.g(runnable);
        synchronized (this.f54709a) {
            this.f54710b.execute(runnable);
        }
    }
}
