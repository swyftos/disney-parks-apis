package hk0;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class k extends AtomicReference implements p4 {
    public static final FutureTask d;
    public static final FutureTask e;
    public final Runnable a;
    public final boolean b;
    public Thread c;

    static {
        o6 o6Var = ec.a;
        d = new FutureTask(o6Var, null);
        e = new FutureTask(o6Var, null);
    }

    public k(Runnable runnable, boolean z) {
        this.a = runnable;
        this.b = z;
    }

    @Override // hk0.p4
    public final void b() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == d || future == (futureTask = e) || !a0.d1.a(this, future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.c == Thread.currentThread() ? false : this.b);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future future = (Future) get();
        if (future == d) {
            str = "Finished";
        } else if (future == e) {
            str = "Disposed";
        } else if (this.c != null) {
            str = "Running on " + this.c;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
