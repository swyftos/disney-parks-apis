package p122z;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IoExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class e implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f21757b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f21758a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: IoExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f21759a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f21759a.getAndIncrement())));
            return thread;
        }
    }

    e() {
    }

    static Executor a() {
        if (f21757b != null) {
            return f21757b;
        }
        synchronized (e.class) {
            try {
                if (f21757b == null) {
                    f21757b = new e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f21757b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f21758a.execute(runnable);
    }
}
