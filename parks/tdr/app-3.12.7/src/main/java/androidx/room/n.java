package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TransactionExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f22032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<Runnable> f22033b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f22034c;

    /* JADX INFO: compiled from: TransactionExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f22035a;

        a(Runnable runnable) {
            this.f22035a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f22035a.run();
            } finally {
                n.this.a();
            }
        }
    }

    n(Executor executor) {
        this.f22032a = executor;
    }

    synchronized void a() {
        Runnable runnablePoll = this.f22033b.poll();
        this.f22034c = runnablePoll;
        if (runnablePoll != null) {
            this.f22032a.execute(runnablePoll);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f22033b.offer(new a(runnable));
        if (this.f22034c == null) {
            a();
        }
    }
}
