package p122z;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f21754b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f21755a = Executors.newSingleThreadExecutor(new a());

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
        if (f21754b != null) {
            return f21754b;
        }
        synchronized (d.class) {
            try {
                if (f21754b == null) {
                    f21754b = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f21754b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f21755a.execute(runnable);
    }
}
