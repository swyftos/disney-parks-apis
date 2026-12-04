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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f15676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map<p116x3.e, c> f15677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<o<?>> f15678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private o.a f15679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f15680f;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActiveResources.java */
    class ThreadFactoryC0155a implements ThreadFactory {

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActiveResources.java */
        class RunnableC0156a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Runnable f15681a;

            RunnableC0156a(Runnable runnable) {
                this.f15681a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f15681a.run();
            }
        }

        ThreadFactoryC0155a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0156a(runnable), "glide-active-resources");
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
        final p116x3.e f15684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f15685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        p126z3.c<?> f15686c;

        c(p116x3.e eVar, o<?> oVar, ReferenceQueue<? super o<?>> referenceQueue, boolean z4) {
            super(oVar, referenceQueue);
            this.f15684a = (p116x3.e) R3.k.d(eVar);
            this.f15686c = (oVar.f() && z4) ? (p126z3.c) R3.k.d(oVar.e()) : null;
            this.f15685b = oVar.f();
        }

        void a() {
            this.f15686c = null;
            clear();
        }
    }

    a(boolean z4) {
        this(z4, Executors.newSingleThreadExecutor(new ThreadFactoryC0155a()));
    }

    synchronized void a(p116x3.e eVar, o<?> oVar) {
        c cVarPut = this.f15677c.put(eVar, new c(eVar, oVar, this.f15678d, this.f15675a));
        if (cVarPut != null) {
            cVarPut.a();
        }
    }

    void b() {
        while (!this.f15680f) {
            try {
                c((c) this.f15678d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        p126z3.c<?> cVar2;
        synchronized (this) {
            this.f15677c.remove(cVar.f15684a);
            if (cVar.f15685b && (cVar2 = cVar.f15686c) != null) {
                this.f15679e.b(cVar.f15684a, new o<>(cVar2, true, false, cVar.f15684a, this.f15679e));
            }
        }
    }

    synchronized void d(p116x3.e eVar) {
        c cVarRemove = this.f15677c.remove(eVar);
        if (cVarRemove != null) {
            cVarRemove.a();
        }
    }

    synchronized o<?> e(p116x3.e eVar) {
        c cVar = this.f15677c.get(eVar);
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
                this.f15679e = aVar;
            }
        }
    }

    a(boolean z4, Executor executor) {
        this.f15677c = new HashMap();
        this.f15678d = new ReferenceQueue<>();
        this.f15675a = z4;
        this.f15676b = executor;
        executor.execute(new b());
    }
}
