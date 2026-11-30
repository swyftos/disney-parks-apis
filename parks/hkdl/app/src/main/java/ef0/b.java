package ef0;

import df0.g;
import df0.h;
import df0.k;
import df0.r;
import df0.s;
import df0.v;
import df0.w;
import ff0.e;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class b implements Closeable {
    private final g a;
    private final ef0.a b;
    private final Executor c;
    private final Executor d;
    private final boolean e;
    private final boolean f;
    private final Semaphore g;
    private final AtomicBoolean h = new AtomicBoolean();
    private final AtomicBoolean i = new AtomicBoolean();
    private final ff0.c j;

    class a implements Runnable {

        /* JADX INFO: renamed from: ef0.b$a$a, reason: collision with other inner class name */
        class RunnableC0061a implements Runnable {
            RunnableC0061a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.close();
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.j.a("BackgroundEventSource started");
            while (b.this.q()) {
            }
            new Thread(new RunnableC0061a()).start();
        }
    }

    /* JADX INFO: renamed from: ef0.b$b, reason: collision with other inner class name */
    class RunnableC0062b implements Runnable {
        final /* synthetic */ v a;

        RunnableC0062b(v vVar) {
            this.a = vVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    v vVar = this.a;
                    if (vVar instanceof k) {
                        k kVar = (k) vVar;
                        try {
                            b.this.b.b(kVar.c(), kVar);
                            kVar.a();
                        } catch (Throwable th) {
                            kVar.a();
                            throw th;
                        }
                    } else if (vVar instanceof df0.b) {
                        b.this.b.a(((df0.b) vVar).a());
                    } else if (vVar instanceof r) {
                        b.this.b.c();
                    } else if (vVar instanceof h) {
                        h hVar = (h) vVar;
                        if (!(hVar.a() instanceof s)) {
                            b.this.b.onError(hVar.a());
                        }
                        b.this.b.d();
                    }
                    if (b.this.g != null) {
                        b.this.g.release();
                    }
                } catch (Exception e) {
                    b.this.j.o("Caught unexpected error from EventHandler: {}", e.b(e));
                    b.this.j.a(e.c(e));
                    try {
                        b.this.b.onError(e);
                    } catch (Exception e2) {
                        b.this.j.o("Caught unexpected error from EventHandler.onError(): {}", e.b(e2));
                        b.this.j.a(e.c(e2));
                    }
                    if (b.this.g != null) {
                        b.this.g.release();
                    }
                }
            } catch (Throwable th2) {
                if (b.this.g != null) {
                    b.this.g.release();
                }
                throw th2;
            }
        }
    }

    class c implements ThreadFactory {
        final /* synthetic */ ThreadGroup a;
        final /* synthetic */ String b;
        final /* synthetic */ AtomicInteger c;
        final /* synthetic */ int d;

        c(ThreadGroup threadGroup, String str, AtomicInteger atomicInteger, int i) {
            this.a = threadGroup;
            this.b = str;
            this.c = atomicInteger;
            this.d = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.a, runnable, this.b + "-" + this.c.incrementAndGet());
            thread.setDaemon(true);
            int i = this.d;
            if (i > 0) {
                thread.setPriority(i);
            }
            return thread;
        }
    }

    public static class d {
        private final g.a a;
        private final ef0.a b;
        private Executor c;
        private int d;
        private Executor e;
        private String f;
        private int g;

        public d(ef0.a aVar, g.a aVar2) {
            if (aVar == null) {
                throw new IllegalArgumentException("handler cannot be null");
            }
            if (aVar2 == null) {
                throw new IllegalArgumentException("eventSourceBuilder cannot be null");
            }
            this.a = aVar2;
            this.b = aVar;
        }

        static /* synthetic */ ef0.c c(d dVar) {
            dVar.getClass();
            return null;
        }

        public b i() {
            return new b(this);
        }
    }

    b(d dVar) {
        g gVarK = dVar.a.k();
        this.a = gVarK;
        this.b = dVar.b;
        d.c(dVar);
        if (dVar.c == null) {
            this.d = Executors.newSingleThreadExecutor(l("okhttp-eventsource-events", dVar.f, dVar.g));
            this.f = true;
        } else {
            this.d = dVar.c;
            this.f = false;
        }
        if (dVar.e == null) {
            this.c = Executors.newSingleThreadExecutor(l("okhttp-eventsource-stream", dVar.f, dVar.g));
            this.e = true;
        } else {
            this.c = dVar.e;
            this.e = false;
        }
        if (dVar.d > 0) {
            this.g = new Semaphore(dVar.d);
        } else {
            this.g = null;
        }
        this.j = gVarK.i();
    }

    private void k(v vVar) {
        if (this.i.get()) {
            return;
        }
        Semaphore semaphore = this.g;
        if (semaphore != null) {
            try {
                semaphore.acquire();
            } catch (InterruptedException e) {
                throw new RejectedExecutionException("Thread interrupted while waiting for event thread semaphore", e);
            }
        }
        this.d.execute(new RunnableC0062b(vVar));
    }

    private ThreadFactory l(String str, String str2, int i) {
        String str3 = str + "[" + str2 + "]";
        ThreadGroup threadGroup = new ThreadGroup(str3);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        threadGroup.setDaemon(true);
        return new c(threadGroup, str3, atomicInteger, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q() {
        v hVar;
        try {
            hVar = this.a.k();
        } catch (w e) {
            hVar = new h(e);
        }
        if (!(hVar instanceof h)) {
            k(hVar);
            return true;
        }
        if (((h) hVar).a() instanceof s) {
            return false;
        }
        k(hVar);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.i.getAndSet(true)) {
                    return;
                }
                this.j.a("BackgroundEventSource stopping");
                this.a.close();
                if (this.e) {
                    Executor executor = this.c;
                    if (executor instanceof ExecutorService) {
                        ((ExecutorService) executor).shutdown();
                        try {
                            ((ExecutorService) this.c).awaitTermination(1L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
                if (this.f) {
                    Executor executor2 = this.d;
                    if (executor2 instanceof ExecutorService) {
                        ((ExecutorService) executor2).shutdown();
                        try {
                            ((ExecutorService) this.d).awaitTermination(1L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s() {
        synchronized (this) {
            try {
                if (!this.i.get() && !this.h.get()) {
                    this.h.set(true);
                    this.c.execute(new a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
