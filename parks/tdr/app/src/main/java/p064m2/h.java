package p064m2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f18253b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Runnable f18255d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f18252a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f18254c = new Object();

    /* JADX INFO: compiled from: SerialExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f18256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f18257b;

        a(h hVar, Runnable runnable) {
            this.f18256a = hVar;
            this.f18257b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f18257b.run();
            } finally {
                this.f18256a.b();
            }
        }
    }

    public h(Executor executor) {
        this.f18253b = executor;
    }

    public boolean a() {
        boolean z4;
        synchronized (this.f18254c) {
            z4 = !this.f18252a.isEmpty();
        }
        return z4;
    }

    void b() {
        synchronized (this.f18254c) {
            try {
                a aVarPoll = this.f18252a.poll();
                this.f18255d = aVarPoll;
                if (aVarPoll != null) {
                    this.f18253b.execute(this.f18255d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f18254c) {
            try {
                this.f18252a.add(new a(this, runnable));
                if (this.f18255d == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
