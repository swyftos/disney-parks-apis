package zg;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class a {
    private final boolean a;
    private final Executor b;
    final Map<xg.f, c> c;
    private final ReferenceQueue<p<?>> d;
    private p.a e;
    private volatile boolean f;

    /* JADX INFO: renamed from: zg.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0339a implements ThreadFactory {

        /* JADX INFO: renamed from: zg.a$a$a, reason: collision with other inner class name */
        class RunnableC0340a implements Runnable {
            final /* synthetic */ Runnable a;

            RunnableC0340a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0339a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0340a(runnable), "glide-active-resources");
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    static final class c extends WeakReference<p<?>> {
        final xg.f a;
        final boolean b;
        v<?> c;

        c(xg.f fVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.a = (xg.f) sh.k.d(fVar);
            this.c = (pVar.e() && z) ? (v) sh.k.d(pVar.d()) : null;
            this.b = pVar.e();
        }

        void a() {
            this.c = null;
            clear();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0339a()));
    }

    synchronized void a(xg.f fVar, p<?> pVar) {
        c cVarPut = this.c.put(fVar, new c(fVar, pVar, this.d, this.a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f) {
            try {
                c((c) this.d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        v<?> vVar;
        synchronized (this) {
            this.c.remove(cVar.a);
            if (cVar.b && (vVar = cVar.c) != null) {
                this.e.d(cVar.a, new p<>(vVar, true, false, cVar.a, this.e));
            }
        }
    }

    synchronized void d(xg.f fVar) {
        c cVarRemove = this.c.remove(fVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized p<?> e(xg.f fVar) {
        c cVar = this.c.get(fVar);
        if (cVar == null) {
            return null;
        }
        p<?> pVar = cVar.get();
        if (pVar == null) {
            c(cVar);
        }
        return pVar;
    }

    void f(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    a(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
