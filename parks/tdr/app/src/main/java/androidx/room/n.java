package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TransactionExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f12680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<Runnable> f12681b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f12682c;

    /* JADX INFO: compiled from: TransactionExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f12683a;

        a(Runnable runnable) {
            this.f12683a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f12683a.run();
            } finally {
                n.this.a();
            }
        }
    }

    n(Executor executor) {
        this.f12680a = executor;
    }

    synchronized void a() {
        Runnable runnablePoll = this.f12681b.poll();
        this.f12682c = runnablePoll;
        if (runnablePoll != null) {
            this.f12680a.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f12681b.offer(new a(runnable));
        if (this.f12682c == null) {
            a();
        }
    }
}
