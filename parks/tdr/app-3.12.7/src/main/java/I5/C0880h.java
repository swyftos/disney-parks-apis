package I5;

import W4.AbstractC2002j;
import W4.C2005m;
import W4.InterfaceC1995c;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: I5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0880h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC2002j<Void> f2844b = C2005m.f(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f2845c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Boolean> f2846d = new ThreadLocal<>();

    /* JADX INFO: renamed from: I5.h$a */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0880h.this.f2846d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: I5.h$b */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f2848a;

        b(Runnable runnable) {
            this.f2848a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            this.f2848a.run();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: I5.h$c */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class c<T> implements InterfaceC1995c<Void, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f2850a;

        c(Callable callable) {
            this.f2850a = callable;
        }

        @Override // W4.InterfaceC1995c
        public T a(AbstractC2002j<Void> abstractC2002j) throws Exception {
            return (T) this.f2850a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: I5.h$d */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class d<T> implements InterfaceC1995c<T, Void> {
        d() {
        }

        @Override // W4.InterfaceC1995c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(AbstractC2002j<T> abstractC2002j) throws Exception {
            return null;
        }
    }

    public C0880h(Executor executor) {
        this.f2843a = executor;
        executor.execute(new a());
    }

    private <T> AbstractC2002j<Void> d(AbstractC2002j<T> abstractC2002j) {
        return abstractC2002j.k(this.f2843a, new d());
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.f2846d.get());
    }

    private <T> InterfaceC1995c<Void, T> f(Callable<T> callable) {
        return new c(callable);
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.f2843a;
    }

    AbstractC2002j<Void> g(Runnable runnable) {
        return h(new b(runnable));
    }

    public <T> AbstractC2002j<T> h(Callable<T> callable) {
        AbstractC2002j<T> abstractC2002jK;
        synchronized (this.f2845c) {
            abstractC2002jK = this.f2844b.k(this.f2843a, f(callable));
            this.f2844b = d(abstractC2002jK);
        }
        return abstractC2002jK;
    }

    public <T> AbstractC2002j<T> i(Callable<AbstractC2002j<T>> callable) {
        AbstractC2002j<T> abstractC2002jL;
        synchronized (this.f2845c) {
            abstractC2002jL = this.f2844b.l(this.f2843a, f(callable));
            this.f2844b = d(abstractC2002jL);
        }
        return abstractC2002jL;
    }
}
