package p064m2;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p019d2.l;

/* JADX INFO: compiled from: WorkTimer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f18290f = l.f("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f18291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f18292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<String, c> f18293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<String, b> f18294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f18295e;

    /* JADX INFO: compiled from: WorkTimer.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f18296a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f18296a);
            this.f18296a = this.f18296a + 1;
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
        private final o f18298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f18299b;

        c(o oVar, String str) {
            this.f18298a = oVar;
            this.f18299b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f18298a.f18295e) {
                try {
                    if (this.f18298a.f18293c.remove(this.f18299b) != null) {
                        b bVarRemove = this.f18298a.f18294d.remove(this.f18299b);
                        if (bVarRemove != null) {
                            bVarRemove.a(this.f18299b);
                        }
                    } else {
                        l.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f18299b), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public o() {
        a aVar = new a();
        this.f18291a = aVar;
        this.f18293c = new HashMap();
        this.f18294d = new HashMap();
        this.f18295e = new Object();
        this.f18292b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (this.f18292b.isShutdown()) {
            return;
        }
        this.f18292b.shutdownNow();
    }

    public void b(String str, long j5, b bVar) {
        synchronized (this.f18295e) {
            l.c().a(f18290f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.f18293c.put(str, cVar);
            this.f18294d.put(str, bVar);
            this.f18292b.schedule(cVar, j5, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f18295e) {
            try {
                if (this.f18293c.remove(str) != null) {
                    l.c().a(f18290f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f18294d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
