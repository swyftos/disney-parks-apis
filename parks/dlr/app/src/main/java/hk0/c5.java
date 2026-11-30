package hk0;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c5 extends k implements Callable {
    public c5(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.c = Thread.currentThread();
        try {
            try {
                this.a.run();
                return null;
            } finally {
                lazySet(k.d);
                this.c = null;
            }
        } catch (Throwable th) {
            w.f(th);
            throw th;
        }
    }
}
