package hk0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fk extends s9 {
    public static final s9 d = tk.a;
    public final boolean a = false;
    public final boolean b = false;
    public final Executor c;

    public fk(ScheduledExecutorService scheduledExecutorService) {
        this.c = scheduledExecutorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [hk0.p4, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.concurrent.Executor] */
    @Override // hk0.s9
    public final p4 a(Runnable runnable) {
        Future future;
        Runnable runnableC = w.c(runnable);
        try {
            if (!(this.c instanceof ExecutorService)) {
                ?? lhVar = this.a ? new lh(runnableC, null) : new ng(runnableC);
                this.c.execute(lhVar);
                return lhVar;
            }
            c5 c5Var = new c5(runnableC, this.a);
            Future futureSubmit = ((ExecutorService) this.c).submit(c5Var);
            do {
                future = (Future) c5Var.get();
                if (future == k.d) {
                    break;
                }
                if (future == k.e) {
                    if (c5Var.c == Thread.currentThread()) {
                        futureSubmit.cancel(false);
                        return c5Var;
                    }
                    futureSubmit.cancel(c5Var.b);
                    return c5Var;
                }
            } while (!a0.d1.a(c5Var, future, futureSubmit));
            return c5Var;
        } catch (RejectedExecutionException e) {
            w.f(e);
            return ek.INSTANCE;
        }
    }

    @Override // hk0.s9
    public final p4 b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future future;
        Runnable runnableC = w.c(runnable);
        if (!(this.c instanceof ScheduledExecutorService)) {
            bf bfVar = new bf(runnableC);
            p4 p4VarB = d.b(new fe(this, bfVar), j, timeUnit);
            tl tlVar = bfVar.a;
            tlVar.getClass();
            d9.a((AtomicReference) tlVar, p4VarB);
            return bfVar;
        }
        try {
            c5 c5Var = new c5(runnableC, this.a);
            ScheduledFuture scheduledFutureSchedule = ((ScheduledExecutorService) this.c).schedule(c5Var, j, timeUnit);
            do {
                future = (Future) c5Var.get();
                if (future == k.d) {
                    break;
                }
                if (future == k.e) {
                    if (c5Var.c == Thread.currentThread()) {
                        scheduledFutureSchedule.cancel(false);
                        return c5Var;
                    }
                    scheduledFutureSchedule.cancel(c5Var.b);
                    return c5Var;
                }
            } while (!a0.d1.a(c5Var, future, scheduledFutureSchedule));
            return c5Var;
        } catch (RejectedExecutionException e) {
            w.f(e);
            return ek.INSTANCE;
        }
    }

    @Override // hk0.s9
    public final s8 c() {
        return new gj(this.c, this.a, this.b);
    }
}
