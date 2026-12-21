package p097h4;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f33965a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f33966a;

        a(Runnable runnable) {
            this.f33966a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f33966a.run();
            } catch (Exception e10) {
                p150l4.a.c("Executor", "Background execution failure.", e10);
            }
        }
    }

    m(Executor executor) {
        this.f33965a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f33965a.execute(new a(runnable));
    }
}
