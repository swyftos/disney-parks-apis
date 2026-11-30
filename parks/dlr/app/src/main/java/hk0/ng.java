package hk0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ng extends AtomicBoolean implements Runnable, p4 {
    public final Runnable a;

    public ng(Runnable runnable) {
        this.a = runnable;
    }

    @Override // hk0.p4
    public final void b() {
        lazySet(true);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get()) {
            return;
        }
        try {
            this.a.run();
            lazySet(true);
        } catch (Throwable th) {
            try {
                w.f(th);
                throw th;
            } catch (Throwable th2) {
                lazySet(true);
                throw th2;
            }
        }
    }
}
