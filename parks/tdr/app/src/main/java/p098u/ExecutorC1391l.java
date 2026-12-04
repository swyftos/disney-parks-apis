package p098u;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p062m0.h;
import p112x.InterfaceC1462x;

/* JADX INFO: renamed from: u.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ExecutorC1391l implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f20027c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20028a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f20029b = b();

    /* JADX INFO: renamed from: u.l$a */
    /* JADX INFO: compiled from: CameraExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f20030a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f20030a.getAndIncrement())));
            return thread;
        }
    }

    private static ThreadPoolExecutor b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f20027c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: u.k
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                O.c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    void c(InterfaceC1462x interfaceC1462x) {
        ThreadPoolExecutor threadPoolExecutor;
        h.g(interfaceC1462x);
        synchronized (this.f20028a) {
            try {
                if (this.f20029b.isShutdown()) {
                    this.f20029b = b();
                }
                threadPoolExecutor = this.f20029b;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, interfaceC1462x.b().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h.g(runnable);
        synchronized (this.f20028a) {
            this.f20029b.execute(runnable);
        }
    }
}
