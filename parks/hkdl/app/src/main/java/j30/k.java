package j30;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
class k {
    private static k instance;
    private Handler handler;
    private HandlerThread thread;
    private int openCount = 0;
    private final Object LOCK = new Object();

    private k() {
    }

    private void a() {
        synchronized (this.LOCK) {
            try {
                if (this.handler == null) {
                    if (this.openCount <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.thread = handlerThread;
                    handlerThread.start();
                    this.handler = new Handler(this.thread.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static k d() {
        if (instance == null) {
            instance = new k();
        }
        return instance;
    }

    private void f() {
        synchronized (this.LOCK) {
            this.thread.quit();
            this.thread = null;
            this.handler = null;
        }
    }

    protected void b() {
        synchronized (this.LOCK) {
            try {
                int i = this.openCount - 1;
                this.openCount = i;
                if (i == 0) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void c(Runnable runnable) {
        synchronized (this.LOCK) {
            a();
            this.handler.post(runnable);
        }
    }

    protected void e(Runnable runnable) {
        synchronized (this.LOCK) {
            this.openCount++;
            c(runnable);
        }
    }
}
