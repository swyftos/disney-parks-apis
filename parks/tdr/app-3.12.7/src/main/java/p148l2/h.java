package p148l2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SerialExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f47375b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Runnable f47377d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f47374a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f47376c = new Object();

    /* JADX INFO: compiled from: SerialExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f47378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f47379b;

        a(h hVar, Runnable runnable) {
            this.f47378a = hVar;
            this.f47379b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f47379b.run();
            } finally {
                this.f47378a.b();
            }
        }
    }

    public h(Executor executor) {
        this.f47375b = executor;
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f47376c) {
            z10 = !this.f47374a.isEmpty();
        }
        return z10;
    }

    void b() {
        synchronized (this.f47376c) {
            try {
                a aVarPoll = this.f47374a.poll();
                this.f47377d = aVarPoll;
                if (aVarPoll != null) {
                    this.f47375b.execute(this.f47377d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f47376c) {
            try {
                this.f47374a.add(new a(this, runnable));
                if (this.f47377d == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
