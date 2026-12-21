package p326z;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IoExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class e implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f61213b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f61214a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: IoExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f61215a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f61215a.getAndIncrement())));
            return thread;
        }
    }

    e() {
    }

    static Executor a() {
        if (f61213b != null) {
            return f61213b;
        }
        synchronized (e.class) {
            try {
                if (f61213b == null) {
                    f61213b = new e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f61213b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f61214a.execute(runnable);
    }
}
