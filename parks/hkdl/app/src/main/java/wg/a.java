package wg;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class a {
    private final boolean a;
    private final Executor b;
    final Map<ug.f, c> c;
    private final ReferenceQueue<p<?>> d;
    private p.a e;
    private volatile boolean f;

    /* JADX INFO: renamed from: wg.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0297a implements ThreadFactory {

        /* JADX INFO: renamed from: wg.a$a$a, reason: collision with other inner class name */
        class RunnableC0298a implements Runnable {
            final /* synthetic */ Runnable a;

            RunnableC0298a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        ThreadFactoryC0297a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0298a(runnable), "glide-active-resources");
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
        final ug.f a;
        final boolean b;
        v<?> c;

        c(ug.f fVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.a = (ug.f) ph.k.e(fVar);
            this.c = (pVar.e() && z) ? (v) ph.k.e(pVar.d()) : null;
            this.b = pVar.e();
        }

        void a() {
            this.c = null;
            clear();
        }
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactoryC0297a()));
    }

    synchronized void a(ug.f fVar, p<?> pVar) {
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
                this.e.b(cVar.a, new p<>(vVar, true, false, cVar.a, this.e));
            }
        }
    }

    synchronized void d(ug.f fVar) {
        c cVarRemove = this.c.remove(fVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized p<?> e(ug.f fVar) {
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
