package p326z;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f61210b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f61211a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: compiled from: HighPriorityExecutor.java */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    d() {
    }

    static Executor a() {
        if (f61210b != null) {
            return f61210b;
        }
        synchronized (d.class) {
            try {
                if (f61210b == null) {
                    f61210b = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f61210b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f61211a.execute(runnable);
    }
}
