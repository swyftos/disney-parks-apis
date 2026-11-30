package hk0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lh extends AtomicInteger implements Runnable, p4 {
    public final Runnable a;
    public final f8 b;
    public volatile Thread c;

    public lh(Runnable runnable, j2 j2Var) {
        this.a = runnable;
        this.b = j2Var;
    }

    @Override // hk0.p4
    public final void b() {
        f8 f8Var;
        while (true) {
            int i = get();
            if (i >= 2) {
                return;
            }
            if (i == 0) {
                if (compareAndSet(0, 4)) {
                    f8Var = this.b;
                    if (f8Var == null) {
                        return;
                    }
                    f8Var.c(this);
                    return;
                }
            } else if (compareAndSet(1, 3)) {
                Thread thread = this.c;
                if (thread != null) {
                    thread.interrupt();
                    this.c = null;
                }
                set(4);
                f8Var = this.b;
                if (f8Var == null) {
                    return;
                }
                f8Var.c(this);
                return;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == 0) {
            this.c = Thread.currentThread();
            if (!compareAndSet(0, 1)) {
                this.c = null;
                return;
            }
            try {
                this.a.run();
                this.c = null;
                if (!compareAndSet(1, 2)) {
                    while (get() == 3) {
                        Thread.yield();
                    }
                    Thread.interrupted();
                } else {
                    f8 f8Var = this.b;
                    if (f8Var != null) {
                        f8Var.c(this);
                    }
                }
            } catch (Throwable th) {
                try {
                    w.f(th);
                    throw th;
                } catch (Throwable th2) {
                    this.c = null;
                    if (compareAndSet(1, 2)) {
                        f8 f8Var2 = this.b;
                        if (f8Var2 != null) {
                            f8Var2.c(this);
                        }
                    } else {
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    }
                    throw th2;
                }
            }
        }
    }
}
