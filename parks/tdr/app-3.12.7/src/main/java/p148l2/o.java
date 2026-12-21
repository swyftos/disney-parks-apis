package p148l2;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p030c2.l;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47412f = l.f("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f47413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f47414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<String, c> f47415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<String, b> f47416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f47417e;

    /* JADX INFO: compiled from: WorkTimer.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47418a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f47418a);
            this.f47418a = this.f47418a + 1;
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: compiled from: WorkTimer.java */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f47420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f47421b;

        c(o oVar, String str) {
            this.f47420a = oVar;
            this.f47421b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f47420a.f47417e) {
                try {
                    if (this.f47420a.f47415c.remove(this.f47421b) != null) {
                        b bVarRemove = this.f47420a.f47416d.remove(this.f47421b);
                        if (bVarRemove != null) {
                            bVarRemove.a(this.f47421b);
                        }
                    } else {
                        l.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f47421b), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public o() {
        a aVar = new a();
        this.f47413a = aVar;
        this.f47415c = new HashMap();
        this.f47416d = new HashMap();
        this.f47417e = new Object();
        this.f47414b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (this.f47414b.isShutdown()) {
            return;
        }
        this.f47414b.shutdownNow();
    }

    public void b(String str, long j10, b bVar) {
        synchronized (this.f47417e) {
            l.c().a(f47412f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.f47415c.put(str, cVar);
            this.f47416d.put(str, bVar);
            this.f47414b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f47417e) {
            try {
                if (this.f47415c.remove(str) != null) {
                    l.c().a(f47412f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f47416d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
