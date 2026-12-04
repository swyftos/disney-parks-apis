package L5;

import X4.AbstractC0766j;
import X4.C0769m;
import X4.InterfaceC0759c;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: L5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0224h {
    private final Executor a;
    private AbstractC0766j<Void> b = C0769m.f(null);
    private final Object c = new Object();
    private final ThreadLocal<Boolean> d = new ThreadLocal<>();

    /* JADX INFO: renamed from: L5.h$a */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0224h.this.d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: L5.h$b */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class b implements Callable<Void> {
        final /* synthetic */ Runnable a;

        b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            this.a.run();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: L5.h$c */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class c<T> implements InterfaceC0759c<Void, T> {
        final /* synthetic */ Callable a;

        c(Callable callable) {
            this.a = callable;
        }

        @Override // X4.InterfaceC0759c
        public T a(AbstractC0766j<Void> abstractC0766j) throws Exception {
            return (T) this.a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: L5.h$d */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class d<T> implements InterfaceC0759c<T, Void> {
        d() {
        }

        @Override // X4.InterfaceC0759c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(AbstractC0766j<T> abstractC0766j) throws Exception {
            return null;
        }
    }

    public C0224h(Executor executor) {
        this.a = executor;
        executor.execute(new a());
    }

    private <T> AbstractC0766j<Void> d(AbstractC0766j<T> abstractC0766j) {
        return abstractC0766j.k(this.a, new d());
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.d.get());
    }

    private <T> InterfaceC0759c<Void, T> f(Callable<T> callable) {
        return new c(callable);
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.a;
    }

    AbstractC0766j<Void> g(Runnable runnable) {
        return h(new b(runnable));
    }

    public <T> AbstractC0766j<T> h(Callable<T> callable) {
        AbstractC0766j<T> abstractC0766jK;
        synchronized (this.c) {
            abstractC0766jK = this.b.k(this.a, f(callable));
            this.b = d(abstractC0766jK);
        }
        return abstractC0766jK;
    }

    public <T> AbstractC0766j<T> i(Callable<AbstractC0766j<T>> callable) {
        AbstractC0766j<T> abstractC0766jL;
        synchronized (this.c) {
            abstractC0766jL = this.b.l(this.a, f(callable));
            this.b = d(abstractC0766jL);
        }
        return abstractC0766jL;
    }
}
