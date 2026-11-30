package e80;

/* JADX INFO: loaded from: classes26.dex */
public abstract class e implements Runnable {
    private static final byte STATUS_IN_HOOK = 1;
    private static final byte STATUS_PREPARE = 0;
    private static final byte STATUS_RESUMED = 2;
    private Runnable resumeAction;
    private byte status;

    public void a() {
        this.status = STATUS_PREPARE;
    }

    public void b() {
        Runnable runnable = this.resumeAction;
        if (runnable != null) {
            runnable.run();
        }
        this.status = (byte) 2;
    }

    public void c(Runnable runnable) {
        this.resumeAction = runnable;
    }

    public void d() {
        e(null);
    }

    public void e(Runnable runnable) {
        if (runnable != null) {
            this.resumeAction = runnable;
        }
        byte b = this.status;
        if (b == 0) {
            this.status = (byte) 1;
            run();
        } else {
            if (b != 2) {
                return;
            }
            b();
        }
    }
}
