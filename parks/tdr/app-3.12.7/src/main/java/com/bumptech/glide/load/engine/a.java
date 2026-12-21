package com.bumptech.glide.load.engine;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: ActiveResources.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f25154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<p291w3.e, c> f25155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<o<?>> f25156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f25157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f25158f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0276a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0277a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f25159a;

            RunnableC0277a(Runnable runnable) {
                this.f25159a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f25159a.run();
            }
        }

        ThreadFactoryC0276a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0277a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.b();
        }
    }

    /* JADX INFO: compiled from: ActiveResources.java */
    static final class c extends WeakReference<o<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p291w3.e f25162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f25163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p317y3.c<?> f25164c;

        c(p291w3.e eVar, o<?> oVar, ReferenceQueue<? super o<?>> referenceQueue, boolean z10) {
            super(oVar, referenceQueue);
            this.f25162a = (p291w3.e) Q3.k.d(eVar);
            this.f25164c = (oVar.f() && z10) ? (p317y3.c) Q3.k.d(oVar.e()) : null;
            this.f25163b = oVar.f();
        }

        void a() {
            this.f25164c = null;
            clear();
        }
    }

    a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new ThreadFactoryC0276a()));
    }

    synchronized void a(p291w3.e eVar, o<?> oVar) {
        c cVarPut = this.f25155c.put(eVar, new c(eVar, oVar, this.f25156d, this.f25153a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f25158f) {
            try {
                c((c) this.f25156d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        p317y3.c<?> cVar2;
        synchronized (this) {
            this.f25155c.remove(cVar.f25162a);
            if (cVar.f25163b && (cVar2 = cVar.f25164c) != null) {
                this.f25157e.b(cVar.f25162a, new o<>(cVar2, true, false, cVar.f25162a, this.f25157e));
            }
        }
    }

    synchronized void d(p291w3.e eVar) {
        c cVarRemove = this.f25155c.remove(eVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized o<?> e(p291w3.e eVar) {
        c cVar = this.f25155c.get(eVar);
        if (cVar == null) {
            return null;
        }
        o<?> oVar = cVar.get();
        if (oVar == null) {
            c(cVar);
        }
        return oVar;
    }

    void f(o.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f25157e = aVar;
            }
        }
    }

    a(boolean z10, Executor executor) {
        this.f25155c = new HashMap();
        this.f25156d = new ReferenceQueue<>();
        this.f25153a = z10;
        this.f25154b = executor;
        executor.execute(new b());
    }
}
