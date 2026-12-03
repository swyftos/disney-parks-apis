package i4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f17802a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f17803a;

        a(Runnable runnable) {
            this.f17803a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f17803a.run();
            } catch (Exception e5) {
                m4.a.c("Executor", "Background execution failure.", e5);
            }
        }
    }

    m(Executor executor) {
        this.f17802a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f17802a.execute(new a(runnable));
    }
}
