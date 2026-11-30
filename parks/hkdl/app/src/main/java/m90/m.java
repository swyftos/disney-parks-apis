package m90;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
class m implements Executor {
    private final Executor a;

    static class a implements Runnable {
        private final Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Exception e) {
                q90.a.c("Executor", "Background execution failure.", e);
            }
        }
    }

    m(Executor executor) {
        this.a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.a.execute(new a(runnable));
    }
}
